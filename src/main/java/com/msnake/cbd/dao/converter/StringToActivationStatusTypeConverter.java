package com.msnake.cbd.dao.converter;

import com.msnake.cbd.dao.model.type.ActivationStatusType;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.ReadingConverter;
import org.springframework.util.StringUtils;

@ReadingConverter
public class StringToActivationStatusTypeConverter implements Converter<String, ActivationStatusType> {
    @Override
    public ActivationStatusType convert(String source) {
        return StringUtils.hasText(source) ? ActivationStatusType.valueOf(source) : null;
    }
}