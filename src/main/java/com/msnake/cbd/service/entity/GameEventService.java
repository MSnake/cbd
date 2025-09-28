package com.msnake.cbd.service.entity;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.msnake.cbd.dao.model.entity.GameEventEntity;
import com.msnake.cbd.dao.model.json.JsonObjectData;
import com.msnake.cbd.dao.repository.GameEventR2dbcRepository;
import com.msnake.cbd.exception.CbdException;
import com.msnake.cbd.mapper.entity.GameEventEntityMapper;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Objects;
import java.util.UUID;

@Service
public class GameEventService extends BaseEntityService<GameEventEntity, UUID> {

    private final ObjectMapper objectMapper;

    public GameEventService(GameEventR2dbcRepository repository, GameEventEntityMapper entityMapper, ObjectMapper objectMapper) {
        super(repository, entityMapper);
        this.objectMapper = objectMapper;
    }

    /**
     * Преобразование JsonObjectData в конкретный тип
     *
     * @param jsonData   json объект для преобразования
     * @param targetType результирующий класс объекта преобразования
     * @param <T>        результирующий объект преобразования
     * @return объект после преобразования
     */
    public <T> T convertJsonData(JsonObjectData jsonData, Class<T> targetType) {
        if (Objects.isNull(jsonData) || jsonData.isEmpty()) {
            return null;
        }
        return jsonData.asTargetObject(targetType, objectMapper);
    }

    /**
     * Создание JsonObjectData из объекта
     *
     * @param data произвольный объект
     * @return объект JsonObjectData после преобразования
     */
    public JsonObjectData createJsonData(Object data) {
        if (Objects.isNull(data)) {
            return new JsonObjectData();
        }

        try {
            return new JsonObjectData(data, objectMapper);
        } catch (Exception e) {
            throw new CbdException("Failed to create JsonObjectData from object",
                    "Ошибка создания JsonObjectData из произвольного объекта", e);
        }
    }

    /**
     * Создание JsonObjectData из Map
     *
     * @param data map для преобразования
     * @return объект JsonObjectData после преобразования
     */
    public JsonObjectData createJsonData(Map<String, Object> data) {
        if (Objects.isNull(data) || data.isEmpty()) {
            return new JsonObjectData();
        }

        try {
            return new JsonObjectData(data, objectMapper);
        } catch (Exception e) {
            throw new CbdException("Failed to create JsonObjectData from map",
                    "Ошибка создания JsonObjectData из map", e);
        }
    }
}
