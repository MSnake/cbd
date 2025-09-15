package com.msnake.cbd.dao.converter;

import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.ReadingConverter;

import java.time.Instant;
import java.util.Objects;

@ReadingConverter
public class LongToInstantConverter implements Converter<Long, Instant> {
    @Override
    public Instant convert(Long source) {
        return Objects.nonNull(source) ? Instant.ofEpochMilli(source) : null;
    }
}
