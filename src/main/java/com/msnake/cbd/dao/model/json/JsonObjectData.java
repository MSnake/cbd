package com.msnake.cbd.dao.model.json;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Map;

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
}
