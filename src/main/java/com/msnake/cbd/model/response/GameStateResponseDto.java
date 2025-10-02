package com.msnake.cbd.model.response;

import com.msnake.cbd.model.response.json.game.state.GameStateDataResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Schema(description = "Информация о состоянии игры игрока в сезоне")
public class GameStateResponseDto implements ResponseEntity {
    /**
     * Идентификатор записи
     */
    private UUID id;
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
    private GameStateDataResponseDto jsonData;
    /**
     * Дата/Время создания записи в UTC
     */
    private Instant createTime;
    /**
     * Идентификатор пользователя, который создал запись
     */
    private String createUser;
    /**
     * Дата/Время последнего изменения записи в UTC
     */
    private Instant lastModifyTime;
    /**
     * Идентификатор пользователя, осуществившего последнее изменение записи
     */
    private String lastModifyUser;
}
