package com.msnake.cbd.model.response;

import com.msnake.cbd.dao.model.type.ChangeDirectionType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Schema(description = "Информация о заседании Центробанка")
public class CbMeetingResponseDto implements ResponseEntity {
    @Schema(
            description = "Уникальный идентификатор записи (UUID)",
            example = "546022f2-377d-492b-8299-7acd26baf29e",
            format = "uuid",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private UUID id;
    @Schema(
            description = "Дата/время заседания Центробанка (UTC, ISO-8601)",
            example = "2025-09-15T10:00:00Z",
            format = "date-time",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Instant meetingTime;
    @Schema(
            description = "Награда за успешное предсказание изменения ставки",
            example = "500",
            minimum = "0",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Long reward;
    @Schema(
            description = """
                    Направление изменения ставки Центробанка:\s
                    - INCREASED — Увеличение
                    - DECREASED — Снижение
                    - UNCHANGED — Без изменений
                    - UNKNOWN — Не известно
                    """,
            example = "UNKNOWN",
            allowableValues = {"INCREASED", "DECREASED", "UNCHANGED", "UNKNOWN"},
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private ChangeDirectionType changeDirection;
    @Schema(
            description = """
                    Величина изменения ставки Центробанка (в базисных пунктах):\s
                    - Значение 0 обозначает изменение на 0%(процентов)
                    - Значение 5 обозначает изменение на 0,5%(процента)
                    - Значение 10 обозначает изменение на 1%(процент)
                    - Значение 26 обозначает изменение на 2,6%(процента)
                    """,
            example = "15",
            minimum = "0"
    )
    private Integer changeRate;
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
