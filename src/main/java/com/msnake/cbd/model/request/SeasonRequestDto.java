package com.msnake.cbd.model.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@Schema(description = "Информация о сезоне")
public class SeasonRequestDto implements RequestEntity {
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
}
