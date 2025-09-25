package com.msnake.cbd.dao.converter;

import com.msnake.cbd.dao.model.type.ChangeDirectionType;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.ReadingConverter;
import org.springframework.util.StringUtils;

@ReadingConverter
public class StringToChangeDirectionTypeConverter implements Converter<String, ChangeDirectionType> {
    @Override
    public ChangeDirectionType convert(String source) {
        return StringUtils.hasText(source) ? ChangeDirectionType.valueOf(source) : null;
    }
}