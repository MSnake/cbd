package com.msnake.cbd.dao.converter;

import com.msnake.cbd.dao.model.type.ChangeDirectionType;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.ReadingConverter;

import java.util.Objects;

@ReadingConverter
public class StringToChangeDirectionTypeConverter implements Converter<String, ChangeDirectionType> {
    @Override
    public ChangeDirectionType convert(String source) {
        return Objects.nonNull(source) ? ChangeDirectionType.valueOf(source) : null;
    }
}