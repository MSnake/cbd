package com.msnake.cbd.model.response;

import com.msnake.cbd.dao.model.type.ActivationStatusType;
import com.msnake.cbd.dao.model.type.GameEventType;
import com.msnake.cbd.model.response.json.JsonObjectDataResponseDto;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
public class GameEventResponseDto implements ResponseEntity {
    /**
     * Идентификатор записи
     */
    private UUID id;
    /**
     * Название события
     */
    private String name;
    /**
     * Описание события
     */
    private String description;
    /**
     * Идентификатор сезона
     */
    private UUID seasonId;
    /**
     * Тип события
     */
    private GameEventType eventType;
    /**
     * Статус активации
     */
    private ActivationStatusType status;
    /**
     * Время начала события в UTC
     */
    private Instant startTime;
    /**
     * Время окончания события в UTC
     */
    private Instant endTime;
    /**
     * Данные о событии
     */
    private JsonObjectDataResponseDto jsonData;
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
