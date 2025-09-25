package com.msnake.cbd.dao.converter;

import com.msnake.cbd.dao.model.type.NotificationResultStatusType;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.ReadingConverter;
import org.springframework.util.StringUtils;

@ReadingConverter
public class StringToNotificationResultStatusTypeConverter implements Converter<String, NotificationResultStatusType> {
    @Override
    public NotificationResultStatusType convert(String source) {
        return StringUtils.hasText(source) ? NotificationResultStatusType.valueOf(source) : null;
    }
}