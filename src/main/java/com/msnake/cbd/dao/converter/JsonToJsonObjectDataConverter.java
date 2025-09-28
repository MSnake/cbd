package com.msnake.cbd.dao.converter;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.msnake.cbd.dao.model.json.JsonObjectData;
import com.msnake.cbd.exception.CbdException;
import io.r2dbc.postgresql.codec.Json;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.ReadingConverter;
import org.springframework.util.StringUtils;

import java.util.Objects;

@ReadingConverter
public class JsonToJsonObjectDataConverter implements Converter<Json, JsonObjectData> {

    private final ObjectMapper objectMapper;

    public JsonToJsonObjectDataConverter(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public JsonObjectData convert(Json source) {
        try {
            if (Objects.isNull(source)) {
                return null;
            }

            String jsonString = source.asString();
            if (!StringUtils.hasText(jsonString)) {
                return new JsonObjectData();
            }

            JsonNode jsonNode = objectMapper.readTree(jsonString);
            return new JsonObjectData(jsonNode);
        } catch (Exception e) {
            throw new CbdException("Failed convert jsonb string to JsonObjectData object", "Ошибка преобразование jsonb строки в объект JsonObjectData", e);
        }
    }
}
