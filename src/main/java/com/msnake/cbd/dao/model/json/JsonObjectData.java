package com.msnake.cbd.dao.model.json;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.msnake.cbd.exception.CbdException;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class JsonObjectData {

    private JsonNode data;

    public JsonObjectData(Map<String, Object> map, ObjectMapper objectMapper) {
        this.data = objectMapper.valueToTree(map);
    }

    public JsonObjectData(Object object, ObjectMapper objectMapper) {
        this.data = objectMapper.valueToTree(object);
    }

    // Удобные методы доступа
    public String getString(String fieldName) {
        return Objects.nonNull(data) && data.has(fieldName) && !data.get(fieldName).isNull() ?
                data.get(fieldName).asText() : null;
    }

    public Integer getInteger(String fieldName) {
        return Objects.nonNull(data) && data.has(fieldName) && data.get(fieldName).isNumber() ?
                data.get(fieldName).asInt() : null;
    }

    public Long getLong(String fieldName) {
        return Objects.nonNull(data) && data.has(fieldName) && data.get(fieldName).isNumber() ?
                data.get(fieldName).asLong() : null;
    }

    public Boolean getBoolean(String fieldName) {
        return Objects.nonNull(data) && data.has(fieldName) && data.get(fieldName).isBoolean() ?
                data.get(fieldName).asBoolean() : null;
    }

    public Double getDouble(String fieldName) {
        return Objects.nonNull(data) && data.has(fieldName) && data.get(fieldName).isNumber() ?
                data.get(fieldName).asDouble() : null;
    }

    public List<JsonNode> getArray(String fieldName) {
        if (Objects.nonNull(data) && data.has(fieldName) && data.get(fieldName).isArray()) {
            JsonNode arrayNode = data.get(fieldName);
            List<JsonNode> result = new ArrayList<>();
            arrayNode.forEach(result::add);
            return result;
        }
        return Collections.emptyList();
    }

    public JsonNode getObject(String fieldName) {
        return Objects.nonNull(data) && data.has(fieldName) && data.get(fieldName).isObject() ?
                data.get(fieldName) : null;
    }

    // Навигация по вложенным полям
    public JsonNode getNested(String... path) {
        JsonNode current = data;
        for (String field : path) {
            if (current == null || !current.has(field)) {
                return null;
            }
            current = current.get(field);
        }
        return current;
    }

    // Получение как Map
    public Map<String, Object> asMap(ObjectMapper objectMapper) {
        try {
            return objectMapper.convertValue(data, Map.class);
        } catch (Exception e) {
            throw new CbdException("Failed convert json object data to map object",
                    "Ошибка преобразование json строки в map", e);
        }
    }

    public <T> T asTargetObject(Class<T> targetType, ObjectMapper objectMapper) {
        if (Objects.isNull(data) || data.isEmpty()) {
            return null;
        }
        try {
            return objectMapper.treeToValue(data, targetType);
        } catch (Exception e) {
            throw new CbdException("Failed convert json object data to object " + targetType.getSimpleName(),
                    "Ошибка преобразование json строки в объект " + targetType.getSimpleName(), e);
        }
    }

    public boolean isEmpty() {
        return Objects.isNull(data) || data.isNull() || data.isEmpty();
    }

    public boolean hasField(String fieldName) {
        return Objects.nonNull(data) && data.has(fieldName);
    }

    public Set<String> getFieldNames() {
        if (Objects.nonNull(data) && data.isObject()) {
            Set<String> fieldNames = new HashSet<>();
            data.fieldNames().forEachRemaining(fieldNames::add);
            return fieldNames;
        }
        return Collections.emptySet();
    }
}
