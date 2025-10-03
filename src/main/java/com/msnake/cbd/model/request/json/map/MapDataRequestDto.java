package com.msnake.cbd.model.request.json.map;

import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Schema(description = "Информация о карте")
public class MapDataRequestDto {
    @ArraySchema(
            schema = @Schema(implementation = MapSpaceInfoRequestDto.class),
            arraySchema = @Schema(description = "Список игровых пространств/областей на карте"),
            minItems = 1,
            uniqueItems = true
    )
    private List<MapSpaceInfoRequestDto> spaces;
}
