package com.msnake.cbd.model.response.game.process.state;

import com.msnake.cbd.model.response.json.game.state.GameStateSpaceInfoResponseDto;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class GameStateInfoResponseDto {
    /**
     * Информация о прогрессе игровых пространств
     */
    private List<GameStateSpaceInfoResponseDto> spaces;
}
