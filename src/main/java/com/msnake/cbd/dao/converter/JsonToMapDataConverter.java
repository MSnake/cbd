package com.msnake.cbd.dao.converter;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.msnake.cbd.dao.model.json.map.MapData;
import com.msnake.cbd.exception.CbdException;
import io.r2dbc.postgresql.codec.Json;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.ReadingConverter;
import org.springframework.util.StringUtils;

import java.util.Objects;

@ReadingConverter
public class JsonToMapDataConverter implements Converter<Json, MapData> {

    private final ObjectMapper objectMapper;

    public JsonToMapDataConverter(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public MapData convert(Json source) {
        try {
            if (Objects.isNull(source)) {
                return null;
            }
            return StringUtils.hasText(source.asString()) ? objectMapper.readValue(source.asString(), MapData.class) : null;
        } catch (JsonProcessingException e) {
            throw new CbdException("Failed convert jsonb string to MapData object", "Ошибка преобразование jsonb строки в объект MapData", e);
        }
    }
}
