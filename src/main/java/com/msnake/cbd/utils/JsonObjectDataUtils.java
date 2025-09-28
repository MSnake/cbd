package com.msnake.cbd.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.msnake.cbd.dao.model.json.JsonObjectData;
import com.msnake.cbd.exception.CbdException;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.Map;
import java.util.Objects;

/**
 * Утилиты по работе с объектом JsonObjectData
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class JsonObjectDataUtils {

    /**
     * Создание JsonObjectData из объекта
     *
     * @param data         произвольный объект
     * @param objectMapper маппер с настройками преобразования
     * @return объект JsonObjectData после преобразования
     */
    public static JsonObjectData createJsonData(Object data, ObjectMapper objectMapper) {
        if (Objects.isNull(data) || Objects.isNull(objectMapper)) {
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
     * @param data         map для преобразования
     * @param objectMapper маппер с настройками преобразования
     * @return объект JsonObjectData после преобразования
     */
    public static JsonObjectData createJsonData(Map<String, Object> data, ObjectMapper objectMapper) {
        if (Objects.isNull(data) || Objects.isNull(objectMapper)) {
            return new JsonObjectData();
        }

        try {
            return new JsonObjectData(data, objectMapper);
        } catch (Exception e) {
            throw new CbdException("Failed to create JsonObjectData from map",
                    "Ошибка создания JsonObjectData из map", e);
        }
    }

    /**
     * Преобразование JsonObjectData в конкретный тип
     *
     * @param jsonData     json объект для преобразования
     * @param targetType   результирующий класс объекта преобразования
     * @param objectMapper маппер с настройками преобразования
     * @param <T>          результирующий объект преобразования
     * @return объект после преобразования
     */
    public static <T> T convertJsonData(JsonObjectData jsonData, Class<T> targetType, ObjectMapper objectMapper) {
        if (Objects.isNull(jsonData) || jsonData.isEmpty() || Objects.isNull(objectMapper)) {
            return null;
        }
        return jsonData.asTargetObject(targetType, objectMapper);
    }
}
