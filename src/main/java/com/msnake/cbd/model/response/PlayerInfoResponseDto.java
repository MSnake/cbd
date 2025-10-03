package com.msnake.cbd.model.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Schema(description = "Информация об игроке")
public class PlayerInfoResponseDto implements ResponseEntity {
    @Schema(
            description = "Уникальный идентификатор записи (UUID)",
            example = "5e4f0392-142b-43b6-8138-14bb731a00f3",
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
            description = "Имя игрока/клиента",
            example = "Иван",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String firstName;
    @Schema(
            description = "Фамилия игрока/клиента",
            example = "Иванов",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String lastName;
    @Schema(
            description = "Отчество игрока/клиента",
            example = "Иванович"
    )
    private String middleName;
    @Schema(
            description = "Полное имя игрока/клиента",
            example = "Иванович"
    )
    private String fullName;
    @Schema(
            description = "Никнейм игрока/клиента",
            example = "Иванович"
    )
    private String nickname;
    @Schema(
            description = "Электронная почта игрока/клиента",
            example = "Иванович"
    )
    private String email;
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
