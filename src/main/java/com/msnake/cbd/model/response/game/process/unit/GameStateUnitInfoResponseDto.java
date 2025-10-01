package com.msnake.cbd.model.response.game.process.unit;

import com.msnake.cbd.dao.model.type.ActivationStatusType;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
public class GameStateUnitInfoResponseDto {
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
     * Время в UTC когда можно когда можно получить награду
     */
    private Instant earningTime;
    /**
     * Стоимость повышения уровня
     */
    private Long levelUpCost;
    /**
     * Время в UTC когда можно повысить уровень
     */
    private Instant levelUpTime;
    /**
     * Статус активации
     */
    private ActivationStatusType status;
}
