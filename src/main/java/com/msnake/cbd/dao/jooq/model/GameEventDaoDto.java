package com.msnake.cbd.dao.jooq.model;

import com.msnake.cbd.dao.model.type.ActivationStatusTypeDao;
import com.msnake.cbd.dao.model.type.GameEventTypeDao;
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
public class GameEventDaoDto extends BaseDaoDto {

    /**
     * Поле БД - name
     */
    private String name;
    /**
     * Поле БД - description
     */
    private String description;
    /**
     * Поле БД - season_id
     */
    private UUID seasonId;
    /**
     * Поле БД - event_type
     */
    private GameEventTypeDao eventType;
    /**
     * Поле БД - status
     */
    private ActivationStatusTypeDao status;
    /**
     * Поле БД - start_time
     */
    private Instant startTime;
    /**
     * Поле БД - end_time
     */
    private Instant endTime;
    /**
     * Поле БД - json_data
     */
    private String jsonData;
}
