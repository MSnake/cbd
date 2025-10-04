package com.msnake.cbd.model.request.json.game.state;

import com.msnake.cbd.model.response.json.game.state.GameStateSpaceInfoResponseDto;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Schema(description = "Информация о состоянии/прогрессе игры")
public class GameStateDataRequestDto {
    @ArraySchema(
            schema = @Schema(implementation = GameStateSpaceInfoResponseDto.class),
            arraySchema = @Schema(description = "Список состояний/прогресса игровых пространств/областей на карте"),
            minItems = 1,
            uniqueItems = true
    )
    private List<GameStateSpaceInfoRequestDto> spaces;
}
