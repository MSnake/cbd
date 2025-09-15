package com.msnake.cbd.dao.jooq.repository;

import com.msnake.cbd.dao.jooq.model.SeasonsDaoDto;
import com.msnake.cbd.dao.jooq.generated.tables.records.SeasonsRecord;
import io.r2dbc.spi.Row;
import org.jooq.DSLContext;
import org.jooq.impl.DSL;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

import static com.msnake.cbd.dao.jooq.generated.tables.Seasons.SEASONS;


@Repository
public class SeasonRepository extends BaseRepository<SeasonsRecord, SeasonsDaoDto, UUID> {

    public SeasonRepository(DSLContext dsl, DatabaseClient client) {
        super(dsl, client, SEASONS);
    }

    @Override
    protected SeasonsDaoDto mapRowToDto(Row row) {
        SeasonsDaoDto result = SeasonsDaoDto.builder()
                .name(row.get("name", String.class))
                .description(row.get("description", String.class))
                .active(row.get("active", Boolean.class))
                .build();

        Long startTimeLongValue = row.get("start_time", Long.class);
        if (Objects.nonNull(startTimeLongValue)) {
            result.setStartTime(Instant.ofEpochMilli(startTimeLongValue));
        }
        Long endTimeLongValue = row.get("end_time", Long.class);
        if (Objects.nonNull(endTimeLongValue)) {
            result.setStartTime(Instant.ofEpochMilli(endTimeLongValue));
        }

        fillBaseEntityFromRow(result, row);
        return result;
    }

    @Override
    protected SeasonsRecord toRecord(SeasonsDaoDto entity) {
        SeasonsRecord record = DSL.using(dsl.configuration()).newRecord(SEASONS);

        record.set(SEASONS.NAME, entity.getName());
        record.set(SEASONS.DESCRIPTION, entity.getDescription());
        record.set(SEASONS.START_TIME, entity.getStartTime().toEpochMilli());
        record.set(SEASONS.END_TIME, entity.getEndTime().toEpochMilli());
        record.set(SEASONS.ACTIVE, entity.getActive());
        //Default Fields
        record.set(SEASONS.ID, entity.getId());
        record.set(SEASONS.CREATE_TIME, entity.getCreateTime().toEpochMilli());
        record.set(SEASONS.CREATE_USER, entity.getCreateUser());
        record.set(SEASONS.LAST_MODIFY_TIME, entity.getLastModifyTime().toEpochMilli());
        record.set(SEASONS.LAST_MODIFY_USER, entity.getLastModifyUser());

        return record;
    }
}
