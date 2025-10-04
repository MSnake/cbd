package com.msnake.cbd.model.response;

import com.msnake.cbd.dao.model.type.ActivationStatusType;
import com.msnake.cbd.dao.model.type.GameEventType;
import com.msnake.cbd.model.response.json.JsonObjectDataResponseDto;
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
public class GameEventResponseDto implements ResponseEntity {
    @Schema(
            description = "Уникальный идентификатор записи (UUID)",
            example = "80a12ded-0f2a-49ce-b2f8-1bc0405bfa1c",
            format = "uuid",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private UUID id;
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
            implementation = JsonObjectDataResponseDto.class
    )
    private JsonObjectDataResponseDto jsonData;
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
