package com.msnake.cbd.mapper.entity;

import com.msnake.cbd.dao.model.entity.GameUnitEntity;
import com.msnake.cbd.dao.model.entity.GameUnitStateEntity;
import com.msnake.cbd.model.request.GameUnitStateRequestDto;
import com.msnake.cbd.model.response.GameUnitStateResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface GameUnitStateEntityMapper extends BaseEntityMapper<GameUnitStateEntity> {

    @Mapping(target = "id", ignore = true)
    GameUnitStateEntity requestDtoToEntity(GameUnitStateRequestDto dto);

    GameUnitStateResponseDto entityToResponseDto(GameUnitStateEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createTime", ignore = true)
    @Mapping(target = "createUser", ignore = true)
    void patchEntityFromEntity(GameUnitStateEntity from, @MappingTarget GameUnitStateEntity target);

    default GameUnitStateEntity requestDtoToEntity(GameUnitStateRequestDto dto, UUID id) {
        GameUnitStateEntity entity = requestDtoToEntity(dto);
        entity.setId(id);
        return entity;
    }

    default GameUnitStateEntity requestDtoToEntity(GameUnitStateRequestDto dto, String playerId) {
        GameUnitStateEntity entity = requestDtoToEntity(dto);
        if (Objects.isNull(entity.getPlayerId())) {
            entity.setPlayerId(playerId);
        }
        return entity;
    }

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "playerId", source = "playerId")
    @Mapping(target = "gameUnitId", source = "unitEntity.id")
    @Mapping(target = "seasonId", source = "seasonId")
    @Mapping(target = "amount", source = "unitEntity.baseCost")
    @Mapping(target = "earning", source = "unitEntity.baseIncome")
    @Mapping(target = "earningCoolDown", source = "unitEntity.baseIncomeCoolDown")
    @Mapping(target = "level", constant = "1")
    @Mapping(target = "status", constant = "ACTIVE")
    @Mapping(target = "earningTime", expression = "java(java.time.Instant.now())")
    @Mapping(target = "levelUpCost", expression = "java(calculateLevelUpCost(unitEntity.getBaseCost(), unitEntity.getUpgradeCostRate()))")
    @Mapping(target = "levelUpCoolDown", source = "unitEntity.baseUpgradeCoolDown")
    @Mapping(target = "levelUpTime", expression = "java(calculateLevelUpTime(unitEntity.getBaseUpgradeCoolDown()))")
    @Mapping(target = "createTime", expression = "java(java.time.Instant.now())")
    @Mapping(target = "lastModifyTime", expression = "java(java.time.Instant.now())")
    @Mapping(target = "createUser", ignore = true)
    @Mapping(target = "lastModifyUser", ignore = true)
    GameUnitStateEntity gameUnitToNewEntity(GameUnitEntity unitEntity, String playerId, UUID seasonId);

    // Утилита для расчета времени апгрейда
    default Instant calculateLevelUpTime(Integer baseUpgradeCoolDown) {
        if (baseUpgradeCoolDown == null) {
            return Instant.now();
        }
        return Instant.now().plusSeconds(baseUpgradeCoolDown);
    }

    // Утилита для расчета стоимости апгрейда
    default Long calculateLevelUpCost(Long currentCost, Integer upgradeCostRate) {
        return currentCost * upgradeCostRate;
    }
}
