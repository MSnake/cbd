package com.msnake.cbd.model.request.json.game.state;

import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Schema(description = "Информация о состоянии игрового пространства/области игры")
public class GameStateSpaceInfoRequestDto {
    @Schema(
            description = "Ранг/уровень сложности игрового пространства/области игры",
            example = "1",
            minimum = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Integer rank;
    @Schema(
            description = "Высота/этажность на котором расположено игровое пространство/область игры",
            example = "2",
            minimum = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Integer stage;
    @Schema(
            description = "Индекс зоны, в котором расположено игровое пространство/область игры",
            example = "1",
            minimum = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @ArraySchema(
            schema = @Schema(implementation = GameStateDepartmentInfoRequestDto.class),
            arraySchema = @Schema(description = "Список отделов/игровых единиц, расположенных в игровом пространстве/области на карте"),
            minItems = 1
    )
    private List<GameStateDepartmentInfoRequestDto> departments;
}
