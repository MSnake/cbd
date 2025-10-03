package com.msnake.cbd.model.response;

import com.msnake.cbd.model.response.json.map.MapDataResponseDto;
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
@Schema(description = "Информация о карте сезона")
public class MapResponseDto implements ResponseEntity {
    @Schema(
            description = "Уникальный идентификатор записи (UUID)",
            example = "04c4f7b5-b3bc-493c-9413-a55ae90469d1",
            format = "uuid",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private UUID id;
    @Schema(
            description = "Название карты",
            example = "ЦБД",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String name;
    @Schema(
            description = "Описание карты",
            example = "Стартовая карта"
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
            description = "Количество зон на карте",
            example = "3",
            minimum = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Integer areasCount;
    @Schema(
            description = "JSON-данные и информацией о карте",
            implementation = MapDataResponseDto.class
    )
    private MapDataResponseDto jsonData;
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
