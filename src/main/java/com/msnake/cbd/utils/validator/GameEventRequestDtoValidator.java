package com.msnake.cbd.utils.validator;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.msnake.cbd.dao.model.type.GameEventType;
import com.msnake.cbd.exception.CbdException;
import com.msnake.cbd.exception.ValidationException;
import com.msnake.cbd.model.request.GameEventRequestDto;
import com.msnake.cbd.model.request.json.JsonObjectDataRequestDto;
import com.msnake.cbd.utils.JsonObjectDataUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;

import java.util.Objects;

@Slf4j
@Component
@RequiredArgsConstructor
public class GameEventRequestDtoValidator implements DefaultPayloadValidator<GameEventRequestDto> {

    private final ObjectMapper objectMapper;

    @Override
    public void validate(GameEventRequestDto request) {
        if (ObjectUtils.isEmpty(request.getEventType())) {
            throw new ValidationException("Empty request event type", "Не задан тип события");
        }

        JsonObjectDataRequestDto jsonData = request.getJsonData();
        if (Objects.nonNull(jsonData) && Objects.nonNull(jsonData.getData())) {
            GameEventType eventType = request.getEventType();
            try {
                JsonObjectDataUtils.jsonNodeAsTargetObject(jsonData.getData(), eventType.getJsonDataObjectClass(), objectMapper);
            } catch (CbdException ex) {
                throw new ValidationException("JsonData field is not valid. Details: " + ex.getMessage(), "Ошибка валидации поля jsonData. Подробнее: " + ex.getUserMessage());
            }
        }
    }
}
