package com.msnake.cbd.model.response.json.game.state;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Schema(description = "Информация о состоянии игрового пространства игры")
public class GameStateSpaceInfoResponseDto {
    private Integer rank;
    private Integer stage;
    private Integer areaIndex;
    private List<GameStateDepartmentInfoResponseDto> departments;
}
