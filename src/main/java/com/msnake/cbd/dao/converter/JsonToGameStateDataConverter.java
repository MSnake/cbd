package com.msnake.cbd.dao.converter;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.msnake.cbd.dao.model.json.game.state.GameStateData;
import com.msnake.cbd.exception.CbdException;
import io.r2dbc.postgresql.codec.Json;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.ReadingConverter;
import org.springframework.util.StringUtils;

import java.util.Objects;

@ReadingConverter
public class JsonToGameStateDataConverter implements Converter<Json, GameStateData> {

    private final ObjectMapper objectMapper;

    public JsonToGameStateDataConverter(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public GameStateData convert(Json source) {
        try {
            if (Objects.isNull(source)) {
                return null;
            }
            return StringUtils.hasText(source.asString()) ? objectMapper.readValue(source.asString(), GameStateData.class) : null;
        } catch (JsonProcessingException e) {
            throw new CbdException("Failed convert jsonb string to GameStateData object", "Ошибка преобразование jsonb строки в объект GameStateData", e);
        }
    }
}
