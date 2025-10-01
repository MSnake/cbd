package com.msnake.cbd.model.response.game.process.state;

import com.msnake.cbd.model.response.ResponseEntity;
import com.msnake.cbd.model.response.game.process.unit.GameStateUnitInfoResponseDto;
import com.msnake.cbd.model.response.game.process.map.GameStateMapInfoResponseDto;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class GameStateInitResponseDto implements ResponseEntity {
    /**
     * Баланс
     */
    private Long balance;
    /**
     * Информация о карте
     */
    private GameStateMapInfoResponseDto map;
    /**
     * Информация о прогрессе игры
     */
    private GameStateInfoResponseDto gameState;
    /**
     * Информация о состоянии игровых единиц
     */
    private List<GameStateUnitInfoResponseDto> unitsState;
}
