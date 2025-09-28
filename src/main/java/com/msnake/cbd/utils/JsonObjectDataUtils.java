package com.msnake.cbd.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.msnake.cbd.dao.model.json.JsonObjectData;
import com.msnake.cbd.exception.CbdException;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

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
    public static <T> T convertJsonObjectData(JsonObjectData jsonData, Class<T> targetType, ObjectMapper objectMapper) {
        if (isEmpty(jsonData) || Objects.isNull(objectMapper)) {
            return null;
        }
        return jsonNodeAsTargetObject(jsonData.getData(), targetType, objectMapper);
    }

    public static <T> T jsonNodeAsTargetObject(JsonNode data, Class<T> targetType, ObjectMapper objectMapper) {
        if (isEmpty(data) || Objects.isNull(objectMapper)) {
            return null;
        }
        try {
            return objectMapper.treeToValue(data, targetType);
        } catch (InvalidFormatException e) {
            throw new CbdException("Failed convert json object data to object " + targetType.getSimpleName() + " cause: " + e.getOriginalMessage(),
                    "Ошибка преобразование json строки в объект " + targetType.getSimpleName() + " по причине: " + e.getOriginalMessage(), e);
        } catch (Exception e) {
            throw new CbdException("Failed convert json object data to object " + targetType.getSimpleName() + " cause : " + e.getMessage(),
                    "Ошибка преобразование json строки в объект " + targetType.getSimpleName() + " по причине: " + e.getMessage(), e);
        }
    }

    public static Map<String, Object> asMap(JsonObjectData data, ObjectMapper objectMapper) {
        return asMap(data.getData(), objectMapper);
    }

    public static Map<String, Object> asMap(JsonNode data, ObjectMapper objectMapper) {
        try {
            return objectMapper.convertValue(data, Map.class);
        } catch (Exception e) {
            throw new CbdException("Failed convert json data to map object",
                    "Ошибка преобразование json строки в map", e);
        }
    }

    /**
     * Методы доступа
     */
    public static String getString(JsonObjectData data, String fieldName) {
        return Objects.nonNull(data) ? getString(data.getData(), fieldName) : null;
    }

    public static String getString(JsonNode data, String fieldName) {
        return Objects.nonNull(data) && data.has(fieldName) && !data.get(fieldName).isNull() ? data.get(fieldName).asText() : null;
    }

    public static Integer getInteger(JsonObjectData data, String fieldName) {
        return Objects.nonNull(data) ? getInteger(data.getData(), fieldName) : null;
    }

    public static Integer getInteger(JsonNode data, String fieldName) {
        return Objects.nonNull(data) && data.has(fieldName) && data.get(fieldName).isNumber() ? data.get(fieldName).asInt() : null;
    }

    public static Long getLong(JsonObjectData data, String fieldName) {
        return Objects.nonNull(data) ? getLong(data.getData(), fieldName) : null;
    }

    public static Long getLong(JsonNode data, String fieldName) {
        return Objects.nonNull(data) && data.has(fieldName) && data.get(fieldName).isNumber() ? data.get(fieldName).asLong() : null;
    }

    public static Boolean getBoolean(JsonObjectData data, String fieldName) {
        return Objects.nonNull(data) ? getBoolean(data.getData(), fieldName) : null;
    }

    public static Boolean getBoolean(JsonNode data, String fieldName) {
        return Objects.nonNull(data) && data.has(fieldName) && data.get(fieldName).isBoolean() ? data.get(fieldName).asBoolean() : null;
    }

    public static Double getDouble(JsonObjectData data, String fieldName) {
        return Objects.nonNull(data) ? getDouble(data.getData(), fieldName) : null;
    }

    public static Double getDouble(JsonNode data, String fieldName) {
        return Objects.nonNull(data) && data.has(fieldName) && data.get(fieldName).isNumber() ? data.get(fieldName).asDouble() : null;
    }

    public static List<JsonNode> getArray(JsonObjectData data, String fieldName) {
        if (Objects.nonNull(data)) {
            return getArray(data.getData(), fieldName);
        }
        return Collections.emptyList();
    }

    public static List<JsonNode> getArray(JsonNode data, String fieldName) {
        if (Objects.nonNull(data) && data.has(fieldName) && data.get(fieldName).isArray()) {
            JsonNode arrayNode = data.get(fieldName);
            List<JsonNode> result = new ArrayList<>();
            arrayNode.forEach(result::add);
            return result;
        }
        return Collections.emptyList();
    }

    public static JsonNode getObject(JsonObjectData data, String fieldName) {
        return Objects.nonNull(data) ? getObject(data.getData(), fieldName) : null;
    }

    public static JsonNode getObject(JsonNode data, String fieldName) {
        return Objects.nonNull(data) && data.has(fieldName) && data.get(fieldName).isObject() ? data.get(fieldName) : null;
    }

    // Навигация по вложенным полям
    public static JsonNode getNested(JsonObjectData data, String... path) {
        if (Objects.nonNull(data)) {
            return getNested(data.getData(), path);
        }
        return null;
    }

    public static JsonNode getNested(JsonNode data, String... path) {
        JsonNode current = data;
        for (String field : path) {
            if (Objects.isNull(current) || !current.has(field)) {
                return null;
            }
            current = current.get(field);
        }
        return current;
    }

    public static boolean isEmpty(JsonObjectData data) {
        return Objects.isNull(data) || isEmpty(data.getData());
    }

    public static boolean isEmpty(JsonNode data) {
        return Objects.isNull(data) || data.isNull() || data.isEmpty();
    }

    public static boolean hasField(JsonObjectData data, String fieldName) {
        return Objects.nonNull(data) && hasField(data.getData(), fieldName);
    }

    public static boolean hasField(JsonNode data, String fieldName) {
        return Objects.nonNull(data) && data.has(fieldName);
    }

    public static Set<String> getFieldNames(JsonObjectData data) {
        if (Objects.nonNull(data)) {
            return getFieldNames(data.getData());
        }
        return Collections.emptySet();
    }

    public static Set<String> getFieldNames(JsonNode data) {
        if (Objects.nonNull(data) && data.isObject()) {
            Set<String> fieldNames = new HashSet<>();
            data.fieldNames().forEachRemaining(fieldNames::add);
            return fieldNames;
        }
        return Collections.emptySet();
    }
}
