package com.msnake.cbd.model.request;

import com.msnake.cbd.model.response.json.map.MapDataResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Schema(description = "Информация о карте сезона")
public class MapRequestDto implements RequestEntity {
    @Schema(
            description = "Название карты",
            example = "ЦБД",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String name;
    @Schema(
            description = "Описание карты",
            example = "Стартовая карта"
    )
    private String description;
    @Schema(
            description = "Уникальный идентификатор записи сезона (UUID)",
            example = "04c4f7b5-b3bc-493c-9413-a55ae90469d1",
            format = "uuid",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private UUID seasonId;
    @Schema(
            description = "Количество зон на карте",
            example = "3",
            minimum = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Integer areasCount;
    @Schema(
            description = "JSON-данные и информацией о карте",
            implementation = MapDataResponseDto.class
    )
    private MapDataResponseDto jsonData;
}
