package com.msnake.cbd.dao.jooq.mapper;

import com.msnake.cbd.dao.jooq.generated.tables.records.SeasonsRecord;
import com.msnake.cbd.dao.jooq.model.SeasonsDaoDto;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;
import org.springframework.stereotype.Component;

@Component
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface SeasonJooqEntityMapper extends JooqEntityMapper<SeasonsRecord, SeasonsDaoDto> {

    @Override
    SeasonsDaoDto mapRecordToEntity(SeasonsRecord record);

    @Override
    SeasonsRecord mapEntityToRecord(SeasonsDaoDto entity);

    @Override
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createTime", ignore = true)
    void updateEntityToRecord(SeasonsDaoDto entity, @MappingTarget SeasonsRecord record);

    @Override
    SeasonsRecord mapEntityToRecordForPatch(SeasonsDaoDto entity);
}
