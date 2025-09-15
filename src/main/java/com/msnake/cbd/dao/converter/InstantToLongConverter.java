package com.msnake.cbd.dao.converter;

import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.WritingConverter;

import java.time.Instant;
import java.util.Objects;

@WritingConverter
public class InstantToLongConverter implements Converter<Instant, Long> {
    @Override
    public Long convert(Instant source) {
        return Objects.nonNull(source) ? source.toEpochMilli() : null;
    }
}