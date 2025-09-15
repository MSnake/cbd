package com.msnake.cbd.dao.jooq.repository;

import com.msnake.cbd.dao.jooq.model.GameUnitStateDaoDto;
import com.msnake.cbd.dao.jooq.generated.tables.records.GameUnitsStateRecord;
import com.msnake.cbd.dao.model.type.ActivationStatusTypeDao;
import io.r2dbc.spi.Row;
import org.jooq.DSLContext;
import org.jooq.impl.DSL;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

import static com.msnake.cbd.dao.jooq.generated.tables.GameUnitsState.GAME_UNITS_STATE;


@Repository
public class GameUnitStateRepository extends BaseRepository<GameUnitsStateRecord, GameUnitStateDaoDto, UUID> {

    public GameUnitStateRepository(DSLContext dsl, DatabaseClient client) {
        super(dsl, client, GAME_UNITS_STATE);
    }

    @Override
    protected GameUnitStateDaoDto mapRowToDto(Row row) {
        GameUnitStateDaoDto result = GameUnitStateDaoDto.builder()
                .playerId(row.get("player_id", String.class))
                .seasonId(row.get("season_id", UUID.class))
                .gameUnitId(row.get("game_unit_id", UUID.class))
                .level(row.get("level", Integer.class))
                .amount(row.get("amount", Long.class))
                .earning(row.get("earning", Long.class))
                .build();

        Long levelUpTimeLongValue = row.get("level_up_time", Long.class);
        if (Objects.nonNull(levelUpTimeLongValue)) {
            result.setLevelUpTime(Instant.ofEpochMilli(levelUpTimeLongValue));
        }
        String statusValue = row.get("status", String.class);
        if (Objects.nonNull(statusValue)) {
            result.setStatus(ActivationStatusTypeDao.valueOf(statusValue));
        }

        fillBaseEntityFromRow(result, row);
        return result;
    }

    @Override
    protected GameUnitsStateRecord toRecord(GameUnitStateDaoDto entity) {
        GameUnitsStateRecord record = DSL.using(dsl.configuration()).newRecord(GAME_UNITS_STATE);

        record.set(GAME_UNITS_STATE.PLAYER_ID, entity.getPlayerId());
        record.set(GAME_UNITS_STATE.SEASON_ID, entity.getSeasonId());
        record.set(GAME_UNITS_STATE.GAME_UNIT_ID, entity.getGameUnitId());
        record.set(GAME_UNITS_STATE.LEVEL, entity.getLevel());
        record.set(GAME_UNITS_STATE.AMOUNT, entity.getAmount());
        record.set(GAME_UNITS_STATE.EARNING, entity.getEarning());
        record.set(GAME_UNITS_STATE.LEVEL_UP_TIME, entity.getLevelUpTime().toEpochMilli());
        record.set(GAME_UNITS_STATE.STATUS, entity.getStatus().name());
        //Default Fields
        record.set(GAME_UNITS_STATE.ID, entity.getId());
        record.set(GAME_UNITS_STATE.CREATE_TIME, entity.getCreateTime().toEpochMilli());
        record.set(GAME_UNITS_STATE.CREATE_USER, entity.getCreateUser());
        record.set(GAME_UNITS_STATE.LAST_MODIFY_TIME, entity.getLastModifyTime().toEpochMilli());
        record.set(GAME_UNITS_STATE.LAST_MODIFY_USER, entity.getLastModifyUser());

        return record;
    }
}
