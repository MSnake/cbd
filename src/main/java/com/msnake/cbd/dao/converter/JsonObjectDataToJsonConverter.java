package com.msnake.cbd.dao.converter;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.msnake.cbd.dao.model.json.JsonObjectData;
import com.msnake.cbd.exception.CbdException;
import com.msnake.cbd.utils.JsonObjectDataUtils;
import io.r2dbc.postgresql.codec.Json;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.WritingConverter;

@WritingConverter
public class JsonObjectDataToJsonConverter implements Converter<JsonObjectData, Json> {

    private final ObjectMapper objectMapper;

    public JsonObjectDataToJsonConverter(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public Json convert(JsonObjectData source) {
        try {
            if (JsonObjectDataUtils.isEmpty(source)) {
                return null;
            }
            String jsonString = objectMapper.writeValueAsString(source.getData());
            // используем R2DBC Json
            return Json.of(jsonString);
        } catch (JsonProcessingException e) {
            throw new CbdException("Failed convert JsonObjectData object to jsonb string", "Ошибка преобразование объекта JsonObjectData в jsonb строку", e);
        }
    }
}
