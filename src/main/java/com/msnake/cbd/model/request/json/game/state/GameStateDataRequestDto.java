package com.msnake.cbd.model.request.json.game.state;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Schema(description = "Информация о состоянии игры")
public class GameStateDataRequestDto {
    private List<GameStateSpaceInfoRequestDto> spaces;
}
