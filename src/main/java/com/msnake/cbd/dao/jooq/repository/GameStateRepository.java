package com.msnake.cbd.dao.jooq.repository;

import com.msnake.cbd.dao.jooq.model.GameStateDaoDto;
import com.msnake.cbd.dao.jooq.generated.tables.records.GameStateRecord;
import io.r2dbc.spi.Row;
import org.jooq.DSLContext;
import org.jooq.JSONB;
import org.jooq.impl.DSL;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

import java.util.UUID;

import static com.msnake.cbd.dao.jooq.generated.tables.GameState.GAME_STATE;


@Repository
public class GameStateRepository extends BaseRepository<GameStateRecord, GameStateDaoDto, UUID> {

    public GameStateRepository(DSLContext dsl, DatabaseClient client) {
        super(dsl, client, GAME_STATE);
    }

    @Override
    protected GameStateDaoDto mapRowToDto(Row row) {
        GameStateDaoDto result = GameStateDaoDto.builder()
                .playerId(row.get("player_id", String.class))
                .seasonId(row.get("season_id", UUID.class))
                .balance(row.get("balance", Long.class))
                .jsonData(row.get("json_data", String.class))
                .build();

        fillBaseEntityFromRow(result, row);
        return result;
    }

    @Override
    protected GameStateRecord toRecord(GameStateDaoDto entity) {
        GameStateRecord record = DSL.using(dsl.configuration()).newRecord(GAME_STATE);

        record.set(GAME_STATE.PLAYER_ID, entity.getPlayerId());
        record.set(GAME_STATE.SEASON_ID, entity.getSeasonId());
        record.set(GAME_STATE.BALANCE, entity.getBalance());

        if (StringUtils.hasText(entity.getJsonData())) {
            record.set(GAME_STATE.JSON_DATA, JSONB.valueOf(entity.getJsonData()));
        } else {
            record.set(GAME_STATE.JSON_DATA, null);
        }

        //Default Fields
        record.set(GAME_STATE.ID, entity.getId());
        record.set(GAME_STATE.CREATE_TIME, entity.getCreateTime().toEpochMilli());
        record.set(GAME_STATE.CREATE_USER, entity.getCreateUser());
        record.set(GAME_STATE.LAST_MODIFY_TIME, entity.getLastModifyTime().toEpochMilli());
        record.set(GAME_STATE.LAST_MODIFY_USER, entity.getLastModifyUser());

        return record;
    }
}
