package com.msnake.cbd.dao.jooq.repository;

import com.msnake.cbd.dao.jooq.model.BaseDaoDto;
import org.jooq.Condition;
import org.jooq.DSLContext;
import org.jooq.Field;
import org.jooq.Table;
import org.jooq.UniqueKey;
import org.jooq.conf.ParamType;
import org.jooq.impl.DSL;
import org.springframework.r2dbc.core.DatabaseClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Instant;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Базовый репозиторий для реактивной работы с jOOQ.
 *
 * @param <R> тип jOOQ record (например UserAccountRecord)
 * @param <T> тип DTO/Entity
 */
public abstract class BaseRepository<R extends org.jooq.Record, T extends BaseDaoDto, ID> {

    protected final DSLContext dsl;
    protected final DatabaseClient client;
    protected final Table<R> table;

    public BaseRepository(DSLContext dsl, DatabaseClient client, Table<R> table) {
        this.dsl = dsl;
        this.client = client;
        this.table = table;
    }

    // Метод для маппинга строки БД -> DTO
    protected abstract T mapRowToDto(io.r2dbc.spi.Row row);

    // Метод для маппинга DTO -> Record
    protected abstract R toRecord(T entity);

    protected void fillBaseEntityFromRow(T entity, io.r2dbc.spi.Row row) {
        entity.setId(row.get("id", UUID.class));
        entity.setCreateUser(row.get("create_user", String.class));
        entity.setLastModifyUser(row.get("last_modify_user", String.class));
        Long createTimeLongValue = row.get("create_time", Long.class);
        if (Objects.nonNull(createTimeLongValue)) {
            entity.setCreateTime(Instant.ofEpochMilli(createTimeLongValue));
        }
        Long lastModifyTimeLongValue = row.get("last_modify_time", Long.class);
        if (Objects.nonNull(lastModifyTimeLongValue)) {
            entity.setLastModifyTime(Instant.ofEpochMilli(lastModifyTimeLongValue));
        }
    }

    // 🔹 CREATE
    public Mono<T> create(T entity) {
        entity.setId(UUID.randomUUID());
        entity.setCreateTime(Instant.now());
        entity.setLastModifyTime(Instant.now());
        R record = toRecord(entity);
        String sql = dsl.insertInto(table)
                .set(record)
                .returning()
                .getSQL(ParamType.NAMED);

        return client.sql(sql)
                .map((row, meta) -> mapRowToDto(row))
                .one();

//        return client.sql(sql)
//                .bind("id", record.get("id"))
//                .bind("name", record.get("name"))
//                .bind("description", record.get("description"))
//                .bind("active", record.get("active"))
//                .bind("start_time", record.get("start_time"))
//                .bind("end_time", record.get("end_time"))
//                .bind("create_time", record.get("create_time"))
//                .bind("create_user", record.get("create_user"))
//                .bind("last_modify_time", record.get("last_modify_time"))
//                .bind("last_modify_user", record.get("last_modify_user"))
//                .map((row, meta) -> mapRowToDto(row))
//                .one();
    }

    // 🔹 UPDATE
    public Mono<T> update(T entity) {
        R record = toRecord(entity);
        UniqueKey<R> pk = table.getPrimaryKey();

        if (pk == null) {
            return Mono.error(new IllegalStateException("No primary key defined for table " + table.getName()));
        }

        Condition condition = pk.getFields().stream()
                .map(f -> DSL.field(f.getName()).eq(record.get(f)))
                .reduce(DSL.noCondition(), Condition::and);

        String sql = dsl.update(table)
                .set(record)
                .where(condition)
                .returning()
                .getSQL();

        return client.sql(sql)
                .map((row, meta) -> mapRowToDto(row))
                .one();
    }

    // 🔹 PATCH
    public Mono<T> patch(ID id, Map<String, Object> updates) {
        R record = dsl.newRecord(table);
        UniqueKey<R> pk = table.getPrimaryKey();

        if (pk == null) {
            return Mono.error(new IllegalStateException("No primary key defined for table " + table.getName()));
        }

        // Устанавливаем значение PK в record для условия
        // Предполагается, что ID соответствует первичному ключу
        if (pk.getFields().size() != 1) {
            return Mono.error(new IllegalStateException("PATCH поддерживает только одну PK колонку"));
        }

        @SuppressWarnings("unchecked")
        Field<ID> pkField = (Field<ID>) pk.getFields().get(0); // safe cast, мы знаем что это PK
        record.set(pkField, id);

        // Условие по PK
        Condition condition = DSL.field(pkField).eq(id);

        // Конвертируем Map<String,Object> в Map<Field<?>,Object>
        Map<Field<?>, Object> jooqUpdates = updates.entrySet().stream()
                .collect(Collectors.toMap(e -> DSL.field(e.getKey()), Map.Entry::getValue));

        String sql = dsl.update(table)
                .set(jooqUpdates)
                .where(condition)
                .returning()
                .getSQL();

        return client.sql(sql)
                .map((row, meta) -> mapRowToDto(row))
                .one();
    }

    // 🔹 FIND BY ID
    public Mono<T> findById(ID id) {
        R record = dsl.newRecord(table);
        UniqueKey<R> pk = table.getPrimaryKey();

        if (pk == null || pk.getFields().size() != 1) {
            return Mono.error(new IllegalStateException("findById поддерживает только одну PK колонку"));
        }

        @SuppressWarnings("unchecked")
        Field<ID> pkField = (Field<ID>) pk.getFields().get(0); // safe cast, мы знаем что это PK

        String sql = dsl.selectFrom(table)
                .where(DSL.field(pkField).eq(id))
                .getSQL();

        return client.sql(sql)
                .map((row, meta) -> mapRowToDto(row))
                .one();
    }

    // 🔹 FIND ALL
    public Flux<T> findAll() {
        String sql = dsl.selectFrom(table).getSQL();
        return client.sql(sql)
                .map((row, meta) -> mapRowToDto(row))
                .all();
    }

    // 🔹 FIND BY JSON FIELD
    public Flux<T> findByJsonField(String jsonField, String path, Object value) {
        Condition condition = DSL.condition("{0} ->> {1} = {2}", DSL.field(jsonField), DSL.val(path), DSL.val(value));
        String sql = dsl.selectFrom(table)
                .where(condition)
                .getSQL();
        return client.sql(sql)
                .map((row, meta) -> mapRowToDto(row))
                .all();
    }

    // 🔹 FIND BY ARBITRARY CONDITION
    public Flux<T> findByCondition(Condition condition) {
        String sql = dsl.selectFrom(table)
                .where(condition)
                .getSQL();

        return client.sql(sql)
                .map((row, meta) -> mapRowToDto(row))
                .all();
    }
}