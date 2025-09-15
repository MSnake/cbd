package com.msnake.cbd.dao.converter;

import com.msnake.cbd.dao.model.type.PredictionResultStatusType;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.WritingConverter;

import java.util.Objects;

@WritingConverter
public class PredictionResultStatusTypeToStringConverter implements Converter<PredictionResultStatusType, String> {
    @Override
    public String convert(PredictionResultStatusType source) {
        return Objects.nonNull(source) ? source.name() : null;
    }
}
