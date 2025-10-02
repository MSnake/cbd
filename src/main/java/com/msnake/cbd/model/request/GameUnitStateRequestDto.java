package com.msnake.cbd.model.request;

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
public class GameUnitStateRequestDto implements RequestEntity {
    /**
     * Идентификатор игрока/клиента
     */
    private String playerId;
    /**
     * Идентификатор записи сезона
     */
    private UUID seasonId;
    /**
     * Идентификатор записи игровой единицы
     */
    private UUID gameUnitId;
    /**
     * Уровень игровой единицы(начинается с 1)
     */
    private Integer level;
    /**
     * Сумма вложений
     */
    private Long amount;
    /**
     * Доход
     */
    private Long earning;
    /**
     * Время перезарядки выплаты дохода в секундах
     */
    private Integer earningCoolDown;
    /**
     * Время в UTC когда можно когда можно получить награду
     */
    private Instant earningTime;
    /**
     * Стоимость повышения уровня
     */
    private Long levelUpCost;
    /**
     * Время перезарядки повышения уровня в секундах
     */
    private Integer levelUpCoolDown;
    /**
     * Время в UTC когда можно повысить уровень
     */
    private Instant levelUpTime;
    /**
     * Статус активации
     */
    private ActivationStatusType status;
}
