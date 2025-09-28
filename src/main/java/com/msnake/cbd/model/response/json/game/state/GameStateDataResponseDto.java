package com.msnake.cbd.model.response.json.game.state;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class GameStateDataResponseDto {
    private List<GameStateFloorInfoResponseDto> floors;
}
