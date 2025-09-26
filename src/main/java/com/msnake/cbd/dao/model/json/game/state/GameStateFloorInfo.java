package com.msnake.cbd.dao.model.json.game.state;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class GameStateFloorInfo {
    private Integer rank;
    private Integer stage;
    private Integer areaIndex;
    private List<GameStateDepartmentInfo> departments;
}
