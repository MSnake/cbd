package com.msnake.cbd.model.request;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
public class SeasonRequestDto implements RequestEntity {
    /**
     * Название сезона
     */
    private String name;
    /**
     * Описание сезона
     */
    private String description;
    /**
     * Стартовый баланс в сезоне
     */
    private Long startBalance;
    /**
     * Маркер текущего сезона
     */
    private Boolean active;
    /**
     * Время начала сезона в UTC
     */
    private Instant startTime;
    /**
     * Время завершения сезона в UTC
     */
    private Instant endTime;
}
