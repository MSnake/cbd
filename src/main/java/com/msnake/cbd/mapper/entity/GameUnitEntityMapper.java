package com.msnake.cbd.mapper.entity;

import com.msnake.cbd.dao.model.entity.GameUnitEntity;
import com.msnake.cbd.model.request.GameUnitRequestDto;
import com.msnake.cbd.model.response.GameUnitResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import java.util.UUID;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface GameUnitEntityMapper extends BaseEntityMapper<GameUnitEntity> {

    @Mapping(target = "id", ignore = true)
    GameUnitEntity requestDtoToEntity(GameUnitRequestDto dto);

    GameUnitResponseDto entityToResponseDto(GameUnitEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createTime", ignore = true)
    @Mapping(target = "createUser", ignore = true)
    void patchEntityFromEntity(GameUnitEntity from, @MappingTarget GameUnitEntity target);

    default GameUnitEntity requestDtoToEntity(GameUnitRequestDto dto, UUID id) {
        GameUnitEntity entity = requestDtoToEntity(dto);
        entity.setId(id);
        return entity;
    }
}
