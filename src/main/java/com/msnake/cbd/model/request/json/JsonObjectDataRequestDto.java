package com.msnake.cbd.model.request.json;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.msnake.cbd.config.jackson.JsonObjectDataRequestDtoDeserializer;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@JsonDeserialize(using = JsonObjectDataRequestDtoDeserializer.class)
@Schema(description = "Информация об объекте произвольной структуры")
public class JsonObjectDataRequestDto {
    @Schema(description = """
            JSON-данные произвольной структуры.
                        
            Хранятся в корневом узле. Узел data следует игнорировать.
            """
    )
    private JsonNode data;
}
