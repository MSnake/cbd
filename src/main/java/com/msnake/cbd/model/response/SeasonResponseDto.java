package com.msnake.cbd.model.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Информация о сезоне")
public class SeasonResponseDto implements ResponseEntity {
    @Schema(
            description = "Уникальный идентификатор записи (UUID)",
            example = "550e8400-e29b-41d4-a716-446655440000",
            format = "uuid",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private UUID id;
    @Schema(
            description = "Название сезона",
            example = "DEFAULT SEASON",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String name;
    @Schema(
            description = "Описание сезона",
            example = "Сезон по-умолчанию"
    )
    private String description;
    @Schema(
            description = "Стартовый баланс(внутренняя игровая валюта) в сезоне",
            example = "20000",
            minimum = "0",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Long startBalance;
    @Schema(
            description = "Маркер активного/текущего сезона",
            example = "true",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Boolean active;
    @Schema(
            description = "Дата/время начала сезона (UTC, ISO-8601)",
            example = "2025-01-01T15:00:00Z",
            format = "date-time",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Instant startTime;
    @Schema(
            description = "Дата/время завершения сезона (UTC, ISO-8601)",
            example = "2030-12-31T21:00:00Z",
            format = "date-time",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Instant endTime;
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
