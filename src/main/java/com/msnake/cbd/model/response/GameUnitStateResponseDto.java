package com.msnake.cbd.model.response;

import com.msnake.cbd.dao.model.type.ActivationStatusType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Schema(description = "Информация об игровой единице игрока в сезоне")
public class GameUnitStateResponseDto implements ResponseEntity {
    @Schema(
            description = "Уникальный идентификатор записи (UUID)",
            example = "f1e7ae1b-c2ab-47b0-b323-2abd5cd7df40",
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
            description = "Уникальный идентификатор записи игровой единицы (UUID)",
            example = "081d2d2c-5e04-4b93-820a-f7d826fd7a93",
            format = "uuid",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private UUID gameUnitId;
    @Schema(
            description = "Уровень игровой единицы",
            example = "3",
            minimum = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Integer level;
    @Schema(
            description = "Сумма вложений в игровую единицу",
            example = "2500",
            minimum = "0",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Long amount;
    @Schema(
            description = "Доход от игровой единицы",
            example = "350",
            minimum = "0",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Long earning;
    @Schema(
            description = "Время перезарядки выплаты дохода игровой единицой (в секундах)",
            example = "60",
            minimum = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Integer earningCoolDown;
    @Schema(
            description = "Дата/время когда можно получить накопленный доход от игровой единицы (UTC, ISO-8601)",
            example = "2025-11-02T16:15:42Z",
            format = "date-time",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Instant earningTime;
    @Schema(
            description = "Стоимость повышения уровня игровой единицы",
            example = "380",
            minimum = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Long levelUpCost;
    @Schema(
            description = "Время перезарядки повышения уровня игровой единицы (в секундах)",
            example = "45",
            minimum = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Integer levelUpCoolDown;
    @Schema(
            description = "Дата/время когда можно повысить уровень игровой единицы (UTC, ISO-8601)",
            example = "2025-12-02T13:25:08Z",
            format = "date-time",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Instant levelUpTime;
    @Schema(
            description = """
                    Статус игровой единицы:\s
                    - ACTIVE — Активно/доступно
                    - DISABLE — Не активно/не доступно
                    - BLOCKED — Заблокировано
                    """,
            example = "ACTIVE",
            allowableValues = {"ACTIVE", "DISABLE", "BLOCKED"},
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private ActivationStatusType status;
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
