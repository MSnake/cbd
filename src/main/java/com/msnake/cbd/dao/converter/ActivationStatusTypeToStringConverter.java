package com.msnake.cbd.dao.converter;

import com.msnake.cbd.dao.model.type.ActivationStatusType;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.WritingConverter;

import java.util.Objects;

@WritingConverter
public class ActivationStatusTypeToStringConverter implements Converter<ActivationStatusType, String> {
    @Override
    public String convert(ActivationStatusType source) {
        return Objects.nonNull(source) ? source.name() : null;
    }
}
