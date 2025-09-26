package com.msnake.cbd.dao.converter;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.msnake.cbd.dao.model.json.map.MapData;
import com.msnake.cbd.exception.CbdException;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.WritingConverter;

import java.util.Objects;

@WritingConverter
public class MapDataToStringConverter implements Converter<MapData, String> {

    private final ObjectMapper objectMapper;

    public MapDataToStringConverter(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public String convert(MapData source) {
        try {
            return Objects.nonNull(source) ? objectMapper.writeValueAsString(source) : null;
        } catch (JsonProcessingException e) {
            throw new CbdException("Failed convert data object to json string", "Ошибка преобразование объекта в json строку", e);
        }
    }
}
