package com.msnake.cbd.dao.converter;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.msnake.cbd.dao.model.json.map.MapData;
import com.msnake.cbd.exception.CbdException;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.ReadingConverter;
import org.springframework.util.StringUtils;

@ReadingConverter
public class StringToMapDataConverter implements Converter<String, MapData> {

    private final ObjectMapper objectMapper;

    public StringToMapDataConverter(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public MapData convert(String source) {
        try {
            return StringUtils.hasText(source) ? objectMapper.readValue(source, MapData.class) : null;
        } catch (JsonProcessingException e) {
            throw new CbdException("Failed convert json string to data object", "Ошибка преобразование json строки в объект", e);
        }
    }
}
