package com.msnake.cbd.dao.jooq.repository;

import com.msnake.cbd.dao.jooq.model.GameEventDaoDto;
import com.msnake.cbd.dao.jooq.generated.tables.records.GameEventsRecord;
import com.msnake.cbd.dao.model.type.ActivationStatusTypeDao;
import com.msnake.cbd.dao.model.type.GameEventTypeDao;
import io.r2dbc.spi.Row;
import org.jooq.DSLContext;
import org.jooq.JSONB;
import org.jooq.impl.DSL;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

import static com.msnake.cbd.dao.jooq.generated.tables.GameEvents.GAME_EVENTS;


@Repository
public class GameEventRepository extends BaseRepository<GameEventsRecord, GameEventDaoDto, UUID> {

    public GameEventRepository(DSLContext dsl, DatabaseClient client) {
        super(dsl, client, GAME_EVENTS);
    }

    @Override
    protected GameEventDaoDto mapRowToDto(Row row) {
        GameEventDaoDto result = GameEventDaoDto.builder()
                .name(row.get("name", String.class))
                .description(row.get("description", String.class))
                .seasonId(row.get("season_id", UUID.class))
                .jsonData(row.get("json_data", String.class))
                .build();

        String eventTypeValue = row.get("event_type", String.class);
        if (Objects.nonNull(eventTypeValue))
            result.setEventType(GameEventTypeDao.valueOf(eventTypeValue));
        String statusValue = row.get("status", String.class);
        if (Objects.nonNull(statusValue))
            result.setStatus(ActivationStatusTypeDao.valueOf(statusValue));

        Long startTimeLongValue = row.get("start_time", Long.class);
        if (Objects.nonNull(startTimeLongValue)) {
            result.setStartTime(Instant.ofEpochMilli(startTimeLongValue));
        }
        Long endTimeLongValue = row.get("end_time", Long.class);
        if (Objects.nonNull(endTimeLongValue)) {
            result.setEndTime(Instant.ofEpochMilli(endTimeLongValue));
        }

        fillBaseEntityFromRow(result, row);
        return result;
    }

    @Override
    protected GameEventsRecord toRecord(GameEventDaoDto entity) {
        GameEventsRecord record = DSL.using(dsl.configuration()).newRecord(GAME_EVENTS);

        record.set(GAME_EVENTS.NAME, entity.getName());
        record.set(GAME_EVENTS.DESCRIPTION, entity.getDescription());
        record.set(GAME_EVENTS.SEASON_ID, entity.getSeasonId());
        record.set(GAME_EVENTS.EVENT_TYPE, entity.getEventType().name());
        record.set(GAME_EVENTS.STATUS, entity.getStatus().name());
        record.set(GAME_EVENTS.START_TIME, entity.getStartTime().toEpochMilli());
        record.set(GAME_EVENTS.END_TIME, entity.getEndTime().toEpochMilli());

        if (StringUtils.hasText(entity.getJsonData())) {
            record.set(GAME_EVENTS.JSON_DATA, JSONB.valueOf(entity.getJsonData()));
        } else {
            record.set(GAME_EVENTS.JSON_DATA, null);
        }

        //Default Fields
        record.set(GAME_EVENTS.ID, entity.getId());
        record.set(GAME_EVENTS.CREATE_TIME, entity.getCreateTime().toEpochMilli());
        record.set(GAME_EVENTS.CREATE_USER, entity.getCreateUser());
        record.set(GAME_EVENTS.LAST_MODIFY_TIME, entity.getLastModifyTime().toEpochMilli());
        record.set(GAME_EVENTS.LAST_MODIFY_USER, entity.getLastModifyUser());

        return record;
    }
}
