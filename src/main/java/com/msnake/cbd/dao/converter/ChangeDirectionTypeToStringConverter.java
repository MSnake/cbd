package com.msnake.cbd.dao.converter;

import com.msnake.cbd.dao.model.type.ChangeDirectionType;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.WritingConverter;

import java.util.Objects;

@WritingConverter
public class ChangeDirectionTypeToStringConverter implements Converter<ChangeDirectionType, String> {
    @Override
    public String convert(ChangeDirectionType source) {
        return Objects.nonNull(source) ? source.name() : null;
    }
}
