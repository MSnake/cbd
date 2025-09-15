package com.msnake.cbd.dao.jooq.repository;

import com.msnake.cbd.dao.jooq.model.MapDaoDto;
import com.msnake.cbd.dao.jooq.generated.tables.records.MapsRecord;
import io.r2dbc.spi.Row;
import org.jooq.DSLContext;
import org.jooq.JSONB;
import org.jooq.impl.DSL;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

import java.util.UUID;

import static com.msnake.cbd.dao.jooq.generated.tables.Maps.MAPS;


@Repository
public class MapRepository extends BaseRepository<MapsRecord, MapDaoDto, UUID> {

    public MapRepository(DSLContext dsl, DatabaseClient client) {
        super(dsl, client, MAPS);
    }

    @Override
    protected MapDaoDto mapRowToDto(Row row) {
        MapDaoDto result = MapDaoDto.builder()
                .name(row.get("name", String.class))
                .description(row.get("description", String.class))
                .seasonId(row.get("season_id", UUID.class))
                .areasCount(row.get("areas_count", Integer.class))
                .jsonData(row.get("json_data", String.class))
                .build();

        fillBaseEntityFromRow(result, row);
        return result;
    }

    @Override
    protected MapsRecord toRecord(MapDaoDto entity) {
        MapsRecord record = DSL.using(dsl.configuration()).newRecord(MAPS);

        record.set(MAPS.NAME, entity.getName());
        record.set(MAPS.DESCRIPTION, entity.getDescription());
        record.set(MAPS.SEASON_ID, entity.getSeasonId());
        record.set(MAPS.AREAS_COUNT, entity.getAreasCount());

        if (StringUtils.hasText(entity.getJsonData())) {
            record.set(MAPS.JSON_DATA, JSONB.valueOf(entity.getJsonData()));
        } else {
            record.set(MAPS.JSON_DATA, null);
        }

        //Default Fields
        record.set(MAPS.ID, entity.getId());
        record.set(MAPS.CREATE_TIME, entity.getCreateTime().toEpochMilli());
        record.set(MAPS.CREATE_USER, entity.getCreateUser());
        record.set(MAPS.LAST_MODIFY_TIME, entity.getLastModifyTime().toEpochMilli());
        record.set(MAPS.LAST_MODIFY_USER, entity.getLastModifyUser());

        return record;
    }
}
