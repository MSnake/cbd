package com.msnake.cbd.dao.converter;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.msnake.cbd.dao.model.json.map.MapData;
import com.msnake.cbd.exception.CbdException;
import io.r2dbc.postgresql.codec.Json;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.WritingConverter;

import java.util.Objects;

@WritingConverter
public class MapDataToJsonConverter implements Converter<MapData, Json> {

    private final ObjectMapper objectMapper;

    public MapDataToJsonConverter(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public Json convert(MapData source) {
        try {
            if (Objects.isNull(source)) {
                return null;
            }
            String jsonString = objectMapper.writeValueAsString(source);
            // используем R2DBC Json
            return Json.of(jsonString);
        } catch (JsonProcessingException e) {
            throw new CbdException("Failed convert MapData object to jsonb string", "Ошибка преобразование объекта MapData в jsonb строку", e);
        }
    }
}
