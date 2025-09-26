package com.msnake.cbd.mapper.entity;

import com.msnake.cbd.dao.model.entity.MapEntity;
import com.msnake.cbd.model.request.MapRequestDto;
import com.msnake.cbd.model.response.MapResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import java.util.UUID;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface MapEntityMapper extends BaseEntityMapper<MapEntity> {

    @Mapping(target = "id", ignore = true)
    MapEntity requestDtoToEntity(MapRequestDto dto);

    MapResponseDto entityToResponseDto(MapEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createTime", ignore = true)
    @Mapping(target = "createUser", ignore = true)
    void patchEntityFromEntity(MapEntity from, @MappingTarget MapEntity target);

    default MapEntity requestDtoToEntity(MapRequestDto dto, UUID id) {
        MapEntity entity = requestDtoToEntity(dto);
        entity.setId(id);
        return entity;
    }
}
