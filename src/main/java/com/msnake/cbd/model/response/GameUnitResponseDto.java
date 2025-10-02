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
    /**
     * Идентификатор записи
     */
    private UUID id;
    /**
     * Код игровой единицы
     */
    private String code;
    /**
     * Название игровой единицы
     */
    private String name;
    /**
     * Описание игровой единицы
     */
    private String description;
    /**
     * Информация об игровой единице/обучающая информация
     */
    private String infoText;
    /**
     * Идентификатор записи сезона
     */
    private UUID seasonId;
    /**
     * Зона размещения(начинается с 1)
     */
    private Integer placementArea;
    /**
     * Сложность игровой единицы(начинается с 1)
     */
    private Integer rank;
    /**
     * Порядок размещения
     */
    private Integer lineOrdering;
    /**
     * Стоимость покупки
     */
    private Long baseCost;
    /**
     * Множитель увеличения стоимости улучшения
     */
    private Integer upgradeCostRate;
    /**
     * Базовый показатель времени перезарядки улучшения в секундах
     */
    private Integer baseUpgradeCoolDown;
    /**
     * Множитель увеличения времени перезарядки улучшения в секундах
     */
    private Integer upgradeCoolDownRate;
    /**
     * Базовый доход
     */
    private Long baseIncome;
    /**
     * Множитель увеличения дохода
     */
    private Integer incomeRate;
    /**
     * Базовый показатель времени перезарядки выплаты дохода в секундах
     */
    private Integer baseIncomeCoolDown;
    /**
     * Множитель увеличения времени перезарядки выплаты дохода
     */
    private Integer incomeCoolDownRate;
    /**
     * Дата/Время создания записи в UTC
     */
    private Instant createTime;
    /**
     * Идентификатор пользователя, который создал запись
     */
    private String createUser;
    /**
     * Дата/Время последнего изменения записи в UTC
     */
    private Instant lastModifyTime;
    /**
     * Идентификатор пользователя, осуществившего последнее изменение записи
     */
    private String lastModifyUser;
}
