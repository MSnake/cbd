package com.msnake.cbd.config.jackson;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import com.msnake.cbd.model.request.json.JsonObjectDataRequestDto;

import java.io.IOException;

public class JsonObjectDataRequestDtoDeserializer extends StdDeserializer<JsonObjectDataRequestDto> {

    public JsonObjectDataRequestDtoDeserializer() {
        super(JsonObjectDataRequestDto.class);
    }

    @Override
    public JsonObjectDataRequestDto deserialize(JsonParser p, DeserializationContext ctx) throws IOException {
        JsonNode node = p.readValueAsTree();
        return new JsonObjectDataRequestDto(node);
    }
}
