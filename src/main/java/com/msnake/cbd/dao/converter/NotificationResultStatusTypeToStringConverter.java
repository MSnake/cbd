package com.msnake.cbd.dao.converter;

import com.msnake.cbd.dao.model.type.NotificationResultStatusType;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.WritingConverter;

import java.util.Objects;

@WritingConverter
public class NotificationResultStatusTypeToStringConverter implements Converter<NotificationResultStatusType, String> {
    @Override
    public String convert(NotificationResultStatusType source) {
        return Objects.nonNull(source) ? source.name() : null;
    }
}
