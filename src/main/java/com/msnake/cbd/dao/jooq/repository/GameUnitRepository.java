package com.msnake.cbd.dao.jooq.repository;

import com.msnake.cbd.dao.jooq.model.GameUnitDaoDto;
import com.msnake.cbd.dao.jooq.generated.tables.records.GameUnitsRecord;
import io.r2dbc.spi.Row;
import org.jooq.DSLContext;
import org.jooq.impl.DSL;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Repository;

import java.util.UUID;

import static com.msnake.cbd.dao.jooq.generated.tables.GameUnits.GAME_UNITS;


@Repository
public class GameUnitRepository extends BaseRepository<GameUnitsRecord, GameUnitDaoDto, UUID> {

    public GameUnitRepository(DSLContext dsl, DatabaseClient client) {
        super(dsl, client, GAME_UNITS);
    }

    @Override
    protected GameUnitDaoDto mapRowToDto(Row row) {
        GameUnitDaoDto result = GameUnitDaoDto.builder()
                .name(row.get("name", String.class))
                .description(row.get("description", String.class))
                .seasonId(row.get("season_id", UUID.class))
                .placementArea(row.get("placement_area", Integer.class))
                .rank(row.get("rank", Integer.class))
                .lineOrdering(row.get("line_ordering", Integer.class))
                .baseCost(row.get("base_cost", Long.class))
                .upgradeCostRate(row.get("upgrade_cost_rate", Integer.class))
                .baseUpgradeCoolDown(row.get("base_upgrade_cool_down", Integer.class))
                .upgradeCoolDownRate(row.get("upgrade_cool_down_rate", Integer.class))
                .baseIncome(row.get("base_income", Long.class))
                .incomeRate(row.get("income_rate", Integer.class))
                .baseIncomeCoolDown(row.get("base_income_cool_down", Integer.class))
                .incomeCoolDownRate(row.get("income_cool_down_rate", Integer.class))
                .build();

        fillBaseEntityFromRow(result, row);
        return result;
    }

    @Override
    protected GameUnitsRecord toRecord(GameUnitDaoDto entity) {
        GameUnitsRecord record = DSL.using(dsl.configuration()).newRecord(GAME_UNITS);

        record.set(GAME_UNITS.NAME, entity.getName());
        record.set(GAME_UNITS.DESCRIPTION, entity.getDescription());
        record.set(GAME_UNITS.SEASON_ID, entity.getSeasonId());
        record.set(GAME_UNITS.PLACEMENT_AREA, entity.getPlacementArea());
        record.set(GAME_UNITS.RANK, entity.getRank());
        record.set(GAME_UNITS.LINE_ORDERING, entity.getLineOrdering());
        record.set(GAME_UNITS.BASE_COST, entity.getBaseCost());
        record.set(GAME_UNITS.UPGRADE_COST_RATE, entity.getUpgradeCostRate());
        record.set(GAME_UNITS.BASE_UPGRADE_COOL_DOWN, entity.getBaseUpgradeCoolDown());
        record.set(GAME_UNITS.UPGRADE_COOL_DOWN_RATE, entity.getUpgradeCoolDownRate());
        record.set(GAME_UNITS.BASE_INCOME, entity.getBaseIncome());
        record.set(GAME_UNITS.INCOME_RATE, entity.getIncomeRate());
        record.set(GAME_UNITS.BASE_INCOME_COOL_DOWN, entity.getBaseIncomeCoolDown());
        record.set(GAME_UNITS.INCOME_COOL_DOWN_RATE, entity.getIncomeCoolDownRate());
        //Default Fields
        record.set(GAME_UNITS.ID, entity.getId());
        record.set(GAME_UNITS.CREATE_TIME, entity.getCreateTime().toEpochMilli());
        record.set(GAME_UNITS.CREATE_USER, entity.getCreateUser());
        record.set(GAME_UNITS.LAST_MODIFY_TIME, entity.getLastModifyTime().toEpochMilli());
        record.set(GAME_UNITS.LAST_MODIFY_USER, entity.getLastModifyUser());

        return record;
    }
}
