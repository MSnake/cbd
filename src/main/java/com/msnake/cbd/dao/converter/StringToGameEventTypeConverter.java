package com.msnake.cbd.dao.converter;

import com.msnake.cbd.dao.model.type.GameEventType;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.ReadingConverter;

import java.util.Objects;

@ReadingConverter
public class StringToGameEventTypeConverter implements Converter<String, GameEventType> {
    @Override
    public GameEventType convert(String source) {
        return Objects.nonNull(source) ? GameEventType.valueOf(source) : null;
    }
}