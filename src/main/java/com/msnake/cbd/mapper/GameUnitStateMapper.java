package com.msnake.cbd.mapper;

import com.msnake.cbd.dao.model.entity.GameUnitStateEntity;
import com.msnake.cbd.model.request.GameUnitStateRequestDto;
import com.msnake.cbd.model.response.GameUnitStateResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import java.util.Objects;
import java.util.UUID;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface GameUnitStateMapper extends BaseMapper {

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
}
