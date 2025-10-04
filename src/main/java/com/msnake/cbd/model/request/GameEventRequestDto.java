package com.msnake.cbd.model.request;

import com.msnake.cbd.dao.model.type.ActivationStatusType;
import com.msnake.cbd.dao.model.type.GameEventType;
import com.msnake.cbd.model.request.json.JsonObjectDataRequestDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Schema(description = "Информация об игровом событии сезона")
public class GameEventRequestDto implements RequestEntity {
    @Schema(
            description = "Название игрового события",
            example = "CBD Event",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String name;
    @Schema(
            description = "Описание игрового события",
            example = "Событие по-умолчанию"
    )
    private String description;
    @Schema(
            description = "Уникальный идентификатор записи сезона (UUID)",
            example = "04c4f7b5-b3bc-493c-9413-a55ae90469d1",
            format = "uuid",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private UUID seasonId;
    @Schema(
            description = """
                    Тип события:\s
                    - DEFAULT — Событие по-умолчанию
                    """,
            example = "DEFAULT",
            allowableValues = {"DEFAULT"},
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private GameEventType eventType;
    @Schema(
            description = """
                    Статус события:\s
                    - ACTIVE — Активно/доступно
                    - DISABLE — Не активно/не доступно
                    """,
            example = "ACTIVE",
            allowableValues = {"ACTIVE", "DISABLE"},
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private ActivationStatusType status;
    @Schema(
            description = "Дата/время начала события (UTC, ISO-8601)",
            example = "2025-10-15T15:00:00Z",
            format = "date-time",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Instant startTime;
    @Schema(
            description = "Дата/время завершения события (UTC, ISO-8601)",
            example = "2030-11-16T21:00:00Z",
            format = "date-time",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Instant endTime;
    @Schema(
            description = "JSON-данные с информацией о событии",
            implementation = JsonObjectDataRequestDto.class
    )
    private JsonObjectDataRequestDto jsonData;
}
