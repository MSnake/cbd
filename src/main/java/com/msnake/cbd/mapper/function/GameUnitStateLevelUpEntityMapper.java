package com.msnake.cbd.mapper.function;

import com.msnake.cbd.dao.model.entity.GameUnitEntity;
import com.msnake.cbd.dao.model.entity.GameUnitStateEntity;
import com.msnake.cbd.mapper.BaseMapper;
import com.msnake.cbd.mapper.entity.BaseEntityMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.time.Instant;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface GameUnitStateLevelUpEntityMapper extends BaseMapper {

    @Mapping(target = "id", source = "sourceGameUnitState.id")
    @Mapping(target = "playerId", source = "sourceGameUnitState.playerId")
    @Mapping(target = "seasonId", source = "sourceGameUnitState.seasonId")
    @Mapping(target = "gameUnitId", source = "sourceGameUnitState.gameUnitId")
    @Mapping(target = "level", expression = "java(sourceGameUnitState.getLevel() + 1)")
    @Mapping(target = "status", source = "sourceGameUnitState.status")
    @Mapping(target = "createTime", source = "sourceGameUnitState.createTime")
    @Mapping(target = "lastModifyTime", expression = "java(java.time.Instant.now())")
    @Mapping(target = "createUser", source = "sourceGameUnitState.createUser")
    @Mapping(target = "lastModifyUser", source = "sourceGameUnitState.lastModifyUser")
    @Mapping(target = "amount", expression = "java(calculateNewAmount(sourceGameUnitState))")
    @Mapping(target = "earning", expression = "java(calculateNewEarning(sourceGameUnitState, gameUnit))")
    @Mapping(target = "levelUpCost", expression = "java(calculateNewLevelUpCost(sourceGameUnitState, gameUnit))")
    @Mapping(target = "earningCoolDown", expression = "java(calculateNewEarningCoolDown(sourceGameUnitState, gameUnit))")
    @Mapping(target = "earningTime", expression = "java(java.time.Instant.now())")
    @Mapping(target = "levelUpCoolDown", expression = "java(calculateNewLevelUpCoolDown(sourceGameUnitState, gameUnit))")
    @Mapping(target = "levelUpTime", expression = "java(calculateLevelUpTime(sourceGameUnitState, gameUnit))")
    GameUnitStateEntity toNextLevelEntity(GameUnitStateEntity sourceGameUnitState, GameUnitEntity gameUnit);

    // Утилиты для расчетов
    default Long calculateNewAmount(GameUnitStateEntity source) {
        return source.getAmount() + source.getLevelUpCost();
    }

    default Long calculateNewEarning(GameUnitStateEntity source, GameUnitEntity gameUnit) {
        return (source.getEarning() * gameUnit.getIncomeRate()) / 100;
    }

    default Long calculateNewLevelUpCost(GameUnitStateEntity source, GameUnitEntity gameUnit) {
        return (source.getLevelUpCost() * gameUnit.getUpgradeCostRate()) / 100;
    }

    default Integer calculateNewEarningCoolDown(GameUnitStateEntity source, GameUnitEntity gameUnit) {
        return (source.getEarningCoolDown() * gameUnit.getIncomeCoolDownRate()) / 100;
    }

    default Integer calculateNewLevelUpCoolDown(GameUnitStateEntity source, GameUnitEntity gameUnit) {
        return (source.getLevelUpCoolDown() * gameUnit.getUpgradeCoolDownRate()) / 100;
    }

    default Instant calculateLevelUpTime(GameUnitStateEntity source, GameUnitEntity gameUnit) {
        Integer newCoolDown = calculateNewLevelUpCoolDown(source, gameUnit);
        return Instant.now().plusSeconds(newCoolDown != null ? newCoolDown : 0);
    }

}
