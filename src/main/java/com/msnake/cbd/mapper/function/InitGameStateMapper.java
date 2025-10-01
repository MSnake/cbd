package com.msnake.cbd.mapper.function;

import com.msnake.cbd.dao.model.entity.GameStateEntity;
import com.msnake.cbd.dao.model.entity.GameUnitStateEntity;
import com.msnake.cbd.dao.model.entity.MapEntity;
import com.msnake.cbd.mapper.BaseMapper;
import com.msnake.cbd.model.response.game.process.state.GameStateInfoResponseDto;
import com.msnake.cbd.model.response.game.process.state.GameStateInitResponseDto;
import com.msnake.cbd.model.response.game.process.map.GameStateMapInfoResponseDto;
import com.msnake.cbd.model.response.game.process.unit.GameStateUnitInfoResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface InitGameStateMapper extends BaseMapper {

    @Mapping(target = "balance", source = "gameStateEntity.balance")
    @Mapping(target = "map", source = "mapEntity")
    @Mapping(target = "gameState", source = "gameStateEntity")
    @Mapping(target = "unitsState", source = "gameUnitStateEntityList")
    GameStateInitResponseDto toGameStateInitResponseDto(MapEntity mapEntity, GameStateEntity gameStateEntity,
                                                        List<GameUnitStateEntity> gameUnitStateEntityList);

    @Mapping(target = "areasCount", source = "mapEntity.areasCount")
    @Mapping(target = "spaces", source = "mapEntity.jsonData.spaces")
    GameStateMapInfoResponseDto toGameStateMapInfoResponseDto(MapEntity mapEntity);

    @Mapping(target = "spaces", source = "gameStateEntity.jsonData.spaces")
    GameStateInfoResponseDto toGameStateInfoResponseDto(GameStateEntity gameStateEntity);

    GameStateUnitInfoResponseDto toGameStateUnitInfoResponseDto(GameUnitStateEntity gameUnitStateEntity);
}
