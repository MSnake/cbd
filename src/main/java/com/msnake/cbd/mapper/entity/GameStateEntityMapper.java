package com.msnake.cbd.mapper.entity;

import com.msnake.cbd.dao.model.entity.GameStateEntity;
import com.msnake.cbd.model.request.GameStateRequestDto;
import com.msnake.cbd.model.response.GameStateResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import java.util.Objects;
import java.util.UUID;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface GameStateEntityMapper extends BaseEntityMapper<GameStateEntity> {

    @Mapping(target = "id", ignore = true)
    GameStateEntity requestDtoToEntity(GameStateRequestDto dto);

    GameStateResponseDto entityToResponseDto(GameStateEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createTime", ignore = true)
    @Mapping(target = "createUser", ignore = true)
    void patchEntityFromEntity(GameStateEntity from, @MappingTarget GameStateEntity target);

    default GameStateEntity requestDtoToEntity(GameStateRequestDto dto, UUID id) {
        GameStateEntity entity = requestDtoToEntity(dto);
        entity.setId(id);
        return entity;
    }

    default GameStateEntity requestDtoToEntity(GameStateRequestDto dto, String playerId) {
        GameStateEntity entity = requestDtoToEntity(dto);
        if (Objects.isNull(entity.getPlayerId())) {
            entity.setPlayerId(playerId);
        }
        return entity;
    }
}
