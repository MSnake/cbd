package com.msnake.cbd.mapper.entity;

import com.msnake.cbd.dao.model.entity.PlayerInfoEntity;
import com.msnake.cbd.model.request.PlayerInfoRequestDto;
import com.msnake.cbd.model.response.PlayerInfoResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import java.util.Objects;
import java.util.UUID;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface PlayerInfoEntityMapper extends BaseEntityMapper<PlayerInfoEntity> {

    @Mapping(target = "id", ignore = true)
    PlayerInfoEntity requestDtoToEntity(PlayerInfoRequestDto dto);

    PlayerInfoResponseDto entityToResponseDto(PlayerInfoEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createTime", ignore = true)
    @Mapping(target = "createUser", ignore = true)
    void patchEntityFromEntity(PlayerInfoEntity from, @MappingTarget PlayerInfoEntity target);

    default PlayerInfoEntity requestDtoToEntity(PlayerInfoRequestDto dto, UUID id) {
        PlayerInfoEntity entity = requestDtoToEntity(dto);
        entity.setId(id);
        return entity;
    }

    default PlayerInfoEntity requestDtoToEntity(PlayerInfoRequestDto dto, String playerId) {
        PlayerInfoEntity entity = requestDtoToEntity(dto);
        if (Objects.isNull(entity.getPlayerId())) {
            entity.setPlayerId(playerId);
        }
        return entity;
    }
}
