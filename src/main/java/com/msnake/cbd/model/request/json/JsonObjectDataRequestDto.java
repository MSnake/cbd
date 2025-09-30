package com.msnake.cbd.model.request.json;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.msnake.cbd.config.jackson.JsonObjectDataRequestDtoDeserializer;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@JsonDeserialize(using = JsonObjectDataRequestDtoDeserializer.class)
public class JsonObjectDataRequestDto {
    private JsonNode data;

    public JsonObjectDataRequestDto(JsonNode data) {
        this.data = data;
    }
}
