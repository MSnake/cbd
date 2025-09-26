package com.msnake.cbd.mapper.entity;

import com.msnake.cbd.dao.model.entity.BaseEntity;
import com.msnake.cbd.mapper.BaseMapper;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneOffset;

public interface BaseEntityMapper<T extends BaseEntity> extends BaseMapper {

    /**
     * Полное обновление сущности
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createTime", ignore = true)
    @Mapping(target = "createUser", ignore = true)
    @Mapping(target = "lastModifyTime", expression = "java(java.time.Instant.now())")
    @Mapping(target = "lastModifyUser", source = "lastModifyUser")
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(T source, @MappingTarget T target, String lastModifyUser);

    /**
     * Копирование сущности (для клонирования)
     */
    @Mapping(target = "id", expression = "java(java.util.UUID.randomUUID())")
    @Mapping(target = "createTime", expression = "java(java.time.Instant.now())")
    @Mapping(target = "lastModifyTime", expression = "java(java.time.Instant.now())")
    @Mapping(target = "createUser", source = "currentUser")
    @Mapping(target = "lastModifyUser", source = "currentUser")
    T cloneEntity(T source, String currentUser);
}
