package com.msnake.cbd.dao.jooq.repository;

import com.msnake.cbd.dao.jooq.generated.tables.records.PlayersInfoRecord;
import com.msnake.cbd.dao.jooq.model.PlayerInfoDaoDto;
import io.r2dbc.spi.Row;
import org.jooq.DSLContext;
import org.jooq.impl.DSL;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Repository;

import java.util.UUID;

import static com.msnake.cbd.dao.jooq.generated.tables.PlayersInfo.PLAYERS_INFO;


@Repository
public class PlayerInfoRepository extends BaseRepository<PlayersInfoRecord, PlayerInfoDaoDto, UUID> {

    public PlayerInfoRepository(DSLContext dsl, DatabaseClient client) {
        super(dsl, client, PLAYERS_INFO);
    }

    @Override
    protected PlayerInfoDaoDto mapRowToDto(Row row) {
        PlayerInfoDaoDto result = PlayerInfoDaoDto.builder()
                .playerId(row.get("player_id", String.class))
                .firstName(row.get("first_name", String.class))
                .lastName(row.get("last_name", String.class))
                .middleName(row.get("middle_name", String.class))
                .fullName(row.get("full_name", String.class))
                .nickname(row.get("nickname", String.class))
                .email(row.get("email", String.class))
                .build();

        fillBaseEntityFromRow(result, row);
        return result;
    }

    @Override
    protected PlayersInfoRecord toRecord(PlayerInfoDaoDto entity) {
        PlayersInfoRecord record = DSL.using(dsl.configuration()).newRecord(PLAYERS_INFO);

        record.set(PLAYERS_INFO.PLAYER_ID, entity.getPlayerId());
        record.set(PLAYERS_INFO.FIRST_NAME, entity.getFirstName());
        record.set(PLAYERS_INFO.LAST_NAME, entity.getLastName());
        record.set(PLAYERS_INFO.MIDDLE_NAME, entity.getMiddleName());
        record.set(PLAYERS_INFO.FULL_NAME, entity.getFullName());
        record.set(PLAYERS_INFO.NICKNAME, entity.getNickname());
        record.set(PLAYERS_INFO.EMAIL, entity.getEmail());
        //Default Fields
        record.set(PLAYERS_INFO.ID, entity.getId());
        record.set(PLAYERS_INFO.CREATE_TIME, entity.getCreateTime().toEpochMilli());
        record.set(PLAYERS_INFO.CREATE_USER, entity.getCreateUser());
        record.set(PLAYERS_INFO.LAST_MODIFY_TIME, entity.getLastModifyTime().toEpochMilli());
        record.set(PLAYERS_INFO.LAST_MODIFY_USER, entity.getLastModifyUser());

        return record;
    }
}
