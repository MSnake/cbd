package com.msnake.cbd.mapper.entity;

import com.msnake.cbd.dao.model.entity.GameEventEntity;
import com.msnake.cbd.model.request.GameEventRequestDto;
import com.msnake.cbd.model.response.GameEventResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import java.util.UUID;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface GameEventEntityMapper extends BaseEntityMapper<GameEventEntity> {

    @Mapping(target = "id", ignore = true)
    GameEventEntity requestDtoToEntity(GameEventRequestDto dto);

    GameEventResponseDto entityToResponseDto(GameEventEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createTime", ignore = true)
    @Mapping(target = "createUser", ignore = true)
    void patchEntityFromEntity(GameEventEntity from, @MappingTarget GameEventEntity target);

    default GameEventEntity requestDtoToEntity(GameEventRequestDto dto, UUID id) {
        GameEventEntity entity = requestDtoToEntity(dto);
        entity.setId(id);
        return entity;
    }
}
