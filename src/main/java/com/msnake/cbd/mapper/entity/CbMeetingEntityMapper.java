package com.msnake.cbd.mapper.entity;

import com.msnake.cbd.dao.model.entity.CbMeetingEntity;
import com.msnake.cbd.model.request.CbMeetingRequestDto;
import com.msnake.cbd.model.response.CbMeetingResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import java.util.UUID;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface CbMeetingEntityMapper extends BaseEntityMapper<CbMeetingEntity> {

    @Mapping(target = "id", ignore = true)
    CbMeetingEntity requestDtoToEntity(CbMeetingRequestDto dto);

    CbMeetingResponseDto entityToResponseDto(CbMeetingEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createTime", ignore = true)
    @Mapping(target = "createUser", ignore = true)
    void patchEntityFromEntity(CbMeetingEntity from, @MappingTarget CbMeetingEntity target);

    default CbMeetingEntity requestDtoToEntity(CbMeetingRequestDto dto, UUID id) {
        CbMeetingEntity entity = requestDtoToEntity(dto);
        entity.setId(id);
        return entity;
    }
}
