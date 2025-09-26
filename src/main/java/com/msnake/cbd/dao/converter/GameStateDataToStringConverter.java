package com.msnake.cbd.dao.converter;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.msnake.cbd.dao.model.json.game.state.GameStateData;
import com.msnake.cbd.exception.CbdException;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.WritingConverter;

import java.util.Objects;

@WritingConverter
public class GameStateDataToStringConverter implements Converter<GameStateData, String> {

    private final ObjectMapper objectMapper;

    public GameStateDataToStringConverter(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public String convert(GameStateData source) {
        try {
            return Objects.nonNull(source) ? objectMapper.writeValueAsString(source) : null;
        } catch (JsonProcessingException e) {
            throw new CbdException("Failed convert data object to json string", "Ошибка преобразование объекта в json строку", e);
        }
    }
}
