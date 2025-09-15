package com.msnake.cbd.dao.jooq.repository.dsl;

import com.msnake.cbd.dao.jooq.mapper.JooqEntityMapper;
import com.msnake.cbd.dao.jooq.model.BaseDaoDto;
import org.jooq.Condition;
import org.jooq.DSLContext;
import org.jooq.Field;
import org.jooq.Table;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Instant;
import java.util.UUID;

/**
 * Базовый репозиторий для реактивной работы с jOOQ.
 *
 * @param <R> тип jOOQ record (например UserAccountRecord)
 * @param <E> тип DTO/Entity
 */
public abstract class BaseDSLRepository<R extends org.jooq.Record, E extends BaseDaoDto, ID> {

    protected final DSLContext dsl;
    protected final Table<R> table;
    protected final Class<E> entityClass;
    protected final JooqEntityMapper<R, E> mapper;

    protected BaseDSLRepository(DSLContext dsl, Table<R> table, Class<E> entityClass, JooqEntityMapper<R, E> mapper) {
        this.dsl = dsl;
        this.table = table;
        this.entityClass = entityClass;
        this.mapper = mapper;
        System.out.println("BaseRepository DSLContext hash: " + dsl.hashCode());
    }

    // Абстрактные методы для условий
    protected abstract Condition getIdCondition(E entity);

    protected abstract Field<ID> getIdField();

    protected abstract R createNewRecord();

    // CREATE
    public Mono<E> create(E entity) {
        //R record = createNewRecord();
        System.out.println("=== CREATE В РЕПОЗИТОРИИ ===");
        System.out.println("DSLContext hash: " + this.dsl.hashCode());
        System.out.println("ConnectionProvider: " + this.dsl.configuration().connectionProvider());
        System.out.println("ConnectionProvider class: " + this.dsl.configuration().connectionProvider().getClass());
        entity.setId(UUID.randomUUID());
        entity.setCreateTime(Instant.now());
        entity.setLastModifyTime(Instant.now());
        R record = mapper.mapEntityToRecord(entity);
        return Flux.from(dsl.insertInto(table)
                        .set(record)
                        .returning())
//                .doOnNext(result -> {
//                    System.out.println("=== INSERT ВЫПОЛНЕН ===");
//                    System.out.println("Connection info: " + this.dsl.configuration().connectionProvider());
//                })
                .map(returning -> mapper.mapRecordToEntity((R) returning))
                .next();
    }

    // UPDATE
    public Mono<E> update(E entity) {
        R record = createNewRecord();
        mapper.updateEntityToRecord(entity, record);

        return Mono.from(dsl.update(table)
                        .set(record)
                        .where(getIdCondition(entity))
                        .returning())
                .map(returning -> mapper.mapRecordToEntity((R) returning));
    }

    // PATCH
    public Mono<E> patch(ID id, E entity) {
        R record = createNewRecord();
        mapper.updateEntityToRecord(entity, record);

        return Mono.from(dsl.update(table)
                        .set(record)
                        .where(getIdField().eq(id))
                        .returning())
                .map(returning -> mapper.mapRecordToEntity((R) returning));
    }

    // FIND BY ID
    public Mono<E> findById(ID id) {
        return Mono.from(dsl.selectFrom(table)
                        .where(getIdField().eq(id)))
                .map(record -> mapper.mapRecordToEntity((R) record))
                .onErrorResume(Exception.class, e -> Mono.empty());
    }

    // FIND ALL
    public Flux<E> findAll() {
        return Flux.from(dsl.selectFrom(table))
                .map(record -> mapper.mapRecordToEntity((R) record));
    }

    // FIND BY CONDITION
    public Flux<E> findByCondition(Condition condition) {
        return Flux.from(dsl.selectFrom(table)
                        .where(condition))
                .map(record -> mapper.mapRecordToEntity((R) record));
    }

    // DELETE
    public Mono<Integer> deleteById(ID id) {
        return Mono.from(dsl.deleteFrom(table)
                .where(getIdField().eq(id)));
    }


}