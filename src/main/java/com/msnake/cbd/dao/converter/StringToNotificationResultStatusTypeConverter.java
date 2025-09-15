package com.msnake.cbd.dao.converter;

import com.msnake.cbd.dao.model.type.NotificationResultStatusType;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.ReadingConverter;

import java.util.Objects;

@ReadingConverter
public class StringToNotificationResultStatusTypeConverter implements Converter<String, NotificationResultStatusType> {
    @Override
    public NotificationResultStatusType convert(String source) {
        return Objects.nonNull(source) ? NotificationResultStatusType.valueOf(source) : null;
    }
}