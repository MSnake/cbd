package com.msnake.cbd.dao.jooq.mapper;

import com.msnake.cbd.dao.jooq.model.BaseDaoDto;

import java.time.Instant;
import java.util.Objects;

public interface JooqEntityMapper<R extends org.jooq.Record, T extends BaseDaoDto> {

    T mapRecordToEntity(R record);

    R mapEntityToRecord(T entity);

    void updateEntityToRecord(T entity, R record);

    R mapEntityToRecordForPatch(T entity);

    default Instant longToInstant(Long mills) {
        return Objects.nonNull(mills) ? Instant.ofEpochMilli(mills) : null;
    }

    default Long instantToLong(Instant instant) {
        return Objects.nonNull(instant) ? instant.toEpochMilli() : null;
    }
}
