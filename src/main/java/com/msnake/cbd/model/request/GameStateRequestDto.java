package com.msnake.cbd.model.request;

import com.msnake.cbd.model.request.json.game.state.GameStateDataRequestDto;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
public class GameStateRequestDto implements RequestEntity {
    /**
     * Идентификатор игрока/клиента
     */
    private String playerId;
    /**
     * Идентификатор записи сезона
     */
    private UUID seasonId;
    /**
     * Баланс
     */
    private Long balance;
    /**
     * Данные прогресса игры в json формате
     */
    private GameStateDataRequestDto jsonData;
}
