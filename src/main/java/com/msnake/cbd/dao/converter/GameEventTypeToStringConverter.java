package com.msnake.cbd.dao.converter;

import com.msnake.cbd.dao.model.type.GameEventType;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.WritingConverter;

import java.util.Objects;

@WritingConverter
public class GameEventTypeToStringConverter implements Converter<GameEventType, String> {
    @Override
    public String convert(GameEventType source) {
        return Objects.nonNull(source) ? source.name() : null;
    }
}
