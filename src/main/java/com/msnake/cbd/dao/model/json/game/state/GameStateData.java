package com.msnake.cbd.dao.model.json.game.state;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class GameStateData {
    private List<GameStateSpaceInfo> spaces;
}
