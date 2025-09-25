package com.msnake.cbd.dao.converter;

import com.msnake.cbd.dao.model.type.PredictionResultStatusType;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.ReadingConverter;
import org.springframework.util.StringUtils;

@ReadingConverter
public class StringToPredictionResultStatusTypeConverter implements Converter<String, PredictionResultStatusType> {
    @Override
    public PredictionResultStatusType convert(String source) {
        return StringUtils.hasText(source) ? PredictionResultStatusType.valueOf(source) : null;
    }
}