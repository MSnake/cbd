package com.msnake.cbd.mapper.entity;

import com.msnake.cbd.dao.model.entity.CbSurveyResultEntity;
import com.msnake.cbd.model.request.CbSurveyResultRequestDto;
import com.msnake.cbd.model.response.CbSurveyResultResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import java.util.Objects;
import java.util.UUID;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface CbSurveyResultEntityMapper extends BaseEntityMapper<CbSurveyResultEntity> {

    @Mapping(target = "id", ignore = true)
    CbSurveyResultEntity requestDtoToEntity(CbSurveyResultRequestDto dto);

    CbSurveyResultResponseDto entityToResponseDto(CbSurveyResultEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createTime", ignore = true)
    @Mapping(target = "createUser", ignore = true)
    void patchEntityFromEntity(CbSurveyResultEntity from, @MappingTarget CbSurveyResultEntity target);

    default CbSurveyResultEntity requestDtoToEntity(CbSurveyResultRequestDto dto, UUID id) {
        CbSurveyResultEntity entity = requestDtoToEntity(dto);
        entity.setId(id);
        return entity;
    }

    default CbSurveyResultEntity requestDtoToEntity(CbSurveyResultRequestDto dto, String playerId) {
        CbSurveyResultEntity entity = requestDtoToEntity(dto);
        if (Objects.isNull(entity.getPlayerId())) {
            entity.setPlayerId(playerId);
        }
        return entity;
    }
}
