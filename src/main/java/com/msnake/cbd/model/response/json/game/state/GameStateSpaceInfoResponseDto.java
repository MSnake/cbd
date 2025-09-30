package com.msnake.cbd.model.response.json.game.state;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class GameStateSpaceInfoResponseDto {
    private Integer rank;
    private Integer stage;
    private Integer areaIndex;
    private List<GameStateDepartmentInfoResponseDto> departments;
}
