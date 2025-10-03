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
@Schema(description = "Информация об игровой единице сезона")
public class GameUnitResponseDto implements ResponseEntity {
    @Schema(
            description = "Уникальный идентификатор записи (UUID)",
            example = "f1e7ae1b-c2ab-47b0-b323-2abd5cd7df40",
            format = "uuid",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private UUID id;
    @Schema(
            description = "Код игровой единицы",
            example = "depositDepartment",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String code;
    @Schema(
            description = "Название игровой единицы",
            example = "Отдел депозитов физических лиц",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String name;
    @Schema(
            description = "Описание игровой единицы",
            example = "Отдел, который принимает вклады от частных клиентов",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String description;
    @Schema(
            description = "Информация об игровой единице/обучающая информация с html разметкой",
            example = """
                    <h2>Депозиты физических лиц</h2>
                    
                    <p>Это деньги, которые обычные люди доверяют банкам хранить под процент.</p>
                    """,
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String infoText;
    @Schema(
            description = "Уникальный идентификатор записи сезона (UUID)",
            example = "04c4f7b5-b3bc-493c-9413-a55ae90469d1",
            format = "uuid",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private UUID seasonId;
    @Schema(
            description = "Индекс игрового пространства/области, в котором размещается игровая единицы",
            example = "1",
            minimum = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Integer placementArea;
    @Schema(
            description = "Ранг/уровень сложности игровой единицы",
            example = "1",
            minimum = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Integer rank;
    @Schema(
            description = "Порядок размещения игровой единицы",
            example = "3",
            minimum = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Integer lineOrdering;
    @Schema(
            description = "Стоимость покупки игровой единицы",
            example = "2500",
            minimum = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Long baseCost;
    @Schema(
            description = """
                    Множитель увеличения стоимости улучшения игровой единицы
                    
                    Значение 100 обозначает множитель равный 1 (множитель, который не меняет стоимость)
                    
                    Значение 125 обозначает множитель равный 1,25 (множитель, который меняет стоимость увеличивая ее на четверть)
                    """,
            example = "125",
            minimum = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Integer upgradeCostRate;
    @Schema(
            description = "Базовый показатель времени перезарядки улучшения игровой единицы (в секундах)",
            example = "90",
            minimum = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Integer baseUpgradeCoolDown;
    @Schema(
            description = """
                    Множитель увеличения времени перезарядки улучшения игровой единицы
                    
                    Значение 100 обозначает множитель равный 1 (множитель, который не меняет время перезарядки)
                    
                    Значение 125 обозначает множитель равный 1,25 (множитель, который меняет время перезарядки увеличивая его на четверть)
                    """,
            example = "125",
            minimum = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Integer upgradeCoolDownRate;
    @Schema(
            description = "Базовый доход игровой единицы",
            example = "300",
            minimum = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Long baseIncome;
    @Schema(
            description = """
                    Множитель увеличения дохода игровой единицы
                    
                    Значение 100 обозначает множитель равный 1 (множитель, который не меняет доход)
                    
                    Значение 125 обозначает множитель равный 1,25 (множитель, который меняет доход увеличивая его на четверть)
                    """,
            example = "125",
            minimum = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Integer incomeRate;
    @Schema(
            description = "Базовый показатель времени перезарядки выплаты дохода игровой единицы (в секундах)",
            example = "125",
            minimum = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Integer baseIncomeCoolDown;
    /**
     * Множитель увеличения времени перезарядки выплаты дохода
     */
    @Schema(
            description = """
                    Множитель увеличения времени перезарядки выплаты дохода игровой единицы
                    
                    Значение 100 обозначает множитель равный 1 (множитель, который не меняет время перезарядки выплаты дохода)
                    
                    Значение 125 обозначает множитель равный 1,25 (множитель, который меняет время перезарядки выплаты дохода увеличивая его на четверть)
                    """,
            example = "125",
            minimum = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Integer incomeCoolDownRate;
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
