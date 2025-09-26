package com.msnake.cbd.mapper.entity;

import com.msnake.cbd.dao.model.entity.SeasonEntity;
import com.msnake.cbd.model.request.SeasonRequestDto;
import com.msnake.cbd.model.response.SeasonResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import java.util.UUID;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface SeasonEntityMapper extends BaseEntityMapper<SeasonEntity> {

    @Mapping(target = "id", ignore = true)
    SeasonEntity requestDtoToEntity(SeasonRequestDto dto);

    SeasonResponseDto entityToResponseDto(SeasonEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createTime", ignore = true)
    @Mapping(target = "createUser", ignore = true)
    void patchEntityFromEntity(SeasonEntity from, @MappingTarget SeasonEntity target);

    default SeasonEntity requestDtoToEntity(SeasonRequestDto dto, UUID id) {
        SeasonEntity entity = requestDtoToEntity(dto);
        entity.setId(id);
        return entity;
    }
}
