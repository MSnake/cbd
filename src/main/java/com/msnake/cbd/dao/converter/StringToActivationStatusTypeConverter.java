package com.msnake.cbd.dao.converter;

import com.msnake.cbd.dao.model.type.ActivationStatusType;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.ReadingConverter;

import java.util.Objects;

@ReadingConverter
public class StringToActivationStatusTypeConverter implements Converter<String, ActivationStatusType> {
    @Override
    public ActivationStatusType convert(String source) {
        return Objects.nonNull(source) ? ActivationStatusType.valueOf(source) : null;
    }
}