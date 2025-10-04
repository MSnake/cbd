package com.msnake.cbd.model.request;

import com.msnake.cbd.model.request.json.game.state.GameStateDataRequestDto;
import com.msnake.cbd.model.response.json.game.state.GameStateDataResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Schema(description = "Информация о состоянии игры игрока в сезоне")
public class GameStateRequestDto implements RequestEntity {
    @Schema(
            description = "Идентификатор игрока/клиента",
            example = "TSTPLID",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String playerId;
    @Schema(
            description = "Уникальный идентификатор записи сезона (UUID)",
            example = "04c4f7b5-b3bc-493c-9413-a55ae90469d1",
            format = "uuid",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private UUID seasonId;
    @Schema(
            description = "Текущий состояние баланса(внутренняя игровая валюта) игрока в сезоне",
            example = "20000",
            minimum = "0",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Long balance;
    @Schema(
            description = "JSON-данные с информацией состоянии/прогрессе игры",
            implementation = GameStateDataRequestDto.class,
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private GameStateDataRequestDto jsonData;
}
