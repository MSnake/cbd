package com.msnake.cbd.dao.converter;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.msnake.cbd.dao.model.json.game.state.GameStateData;
import com.msnake.cbd.exception.CbdException;
import io.r2dbc.postgresql.codec.Json;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.WritingConverter;

import java.util.Objects;

@WritingConverter
public class GameStateDataToJsonConverter implements Converter<GameStateData, Json> {

    private final ObjectMapper objectMapper;

    public GameStateDataToJsonConverter(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public Json convert(GameStateData source) {
        try {
            if (Objects.isNull(source)) {
                return null;
            }
            String jsonString = objectMapper.writeValueAsString(source);
            // используем R2DBC Json
            return Json.of(jsonString);
        } catch (JsonProcessingException e) {
            throw new CbdException("Failed convert GameStateData object to jsonb string", "Ошибка преобразование объекта GameStateData в jsonb строку", e);
        }
    }
}
