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
    @Schema(
            description = "Уникальный идентификатор записи (UUID)",
            example = "96932497-164f-421e-b2f0-913b87f409df",
            format = "uuid",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private UUID id;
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
            implementation = GameStateDataResponseDto.class,
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private GameStateDataResponseDto jsonData;
    @Schema(
            description = "Дата/время создания записи (UTC, ISO-8601)",
            example = "2025-10-02T12:34:56Z",
            format = "date-time",
            accessMode = Schema.AccessMode.READ_ONLY
    )
    private Instant createTime;
    @Schema(
            description = "Идентификатор пользователя, который создал запись",
            example = "TSTPLID",
            accessMode = Schema.AccessMode.READ_ONLY
    )
    private String createUser;
    @Schema(
            description = "Дата/время последнего изменения записи (UTC, ISO-8601)",
            example = "2025-10-02T12:45:01Z",
            format = "date-time",
            accessMode = Schema.AccessMode.READ_ONLY
    )
    private Instant lastModifyTime;
    @Schema(
            description = "Идентификатор пользователя, осуществившего последнее изменение записи",
            example = "TSTPLID",
            accessMode = Schema.AccessMode.READ_ONLY
    )
    private String lastModifyUser;
}
