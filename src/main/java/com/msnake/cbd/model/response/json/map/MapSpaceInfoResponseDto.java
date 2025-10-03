package com.msnake.cbd.model.response.json.map;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Schema(description = "Информация об игровом пространстве/области карты")
public class MapSpaceInfoResponseDto {
    @Schema(
            description = "Ширина игрового пространства/области (в условных единицах карты)",
            example = "12",
            minimum = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Integer width;
    @Schema(
            description = "Высота игрового пространства/области (в условных единицах карты)",
            example = "12",
            minimum = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Integer height;
    @Schema(
            description = "Ранг/уровень сложности игрового пространства/области",
            example = "1",
            minimum = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Integer rank;
    @Schema(
            description = "Высота/этажность на котором расположено игровое пространство/область",
            example = "2",
            minimum = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Integer stage;
    @Schema(
            description = "Индекс зоны, в котором расположено игровое пространство/область",
            example = "1",
            minimum = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Integer areaIndex;
    @Schema(
            description = "Количество игровых единиц, которые могут быть размещены в игровом пространстве/области",
            example = "6",
            minimum = "0",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Integer unitsCount;
    @Schema(
            description = """
                    Флаг указывающий на характер порядка следования игровых единиц в игровом пространстве/области:\s
                     - true — упорядочено,
                     - false — произвольно
                    """,
            example = "true",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Boolean ordering;
}
