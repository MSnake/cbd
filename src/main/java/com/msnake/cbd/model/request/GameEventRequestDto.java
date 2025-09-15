package com.msnake.cbd.model.request;

import com.msnake.cbd.dao.model.entity.BaseEntity;
import com.msnake.cbd.dao.model.type.ActivationStatusType;
import com.msnake.cbd.dao.model.type.GameEventType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
public class GameEventRequestDto implements RequestEntity {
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
    private String jsonData;
}
