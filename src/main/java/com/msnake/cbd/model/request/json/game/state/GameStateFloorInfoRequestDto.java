package com.msnake.cbd.model.request.json.game.state;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class GameStateFloorInfoRequestDto {
    private Integer rank;
    private Integer stage;
    private Integer areaIndex;
    private List<GameStateDepartmentInfoRequestDto> departments;
}
