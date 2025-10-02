package com.msnake.cbd.model.response;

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
@Schema(description = "Информация о сезоне")
public class SeasonResponseDto implements ResponseEntity {
    /**
     * Идентификатор записи
     */
    private UUID id;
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
