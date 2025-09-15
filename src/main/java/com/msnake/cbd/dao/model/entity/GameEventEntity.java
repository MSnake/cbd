package com.msnake.cbd.dao.model.entity;

import com.msnake.cbd.dao.model.type.ActivationStatusTypeDao;
import com.msnake.cbd.dao.model.type.GameEventTypeDao;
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
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Table("game_events")
public class GameEventEntity extends BaseEntity {

    /**
     * Поле БД - name
     */
    @Column("name")
    private String name;
    /**
     * Поле БД - description
     */
    @Column("description")
    private String description;
    /**
     * Поле БД - season_id
     */
    @Column("season_id")
    private UUID seasonId;
    /**
     * Поле БД - event_type
     */
    @Column("event_type")
    private GameEventTypeDao eventType;
    /**
     * Поле БД - status
     */
    @Column("status")
    private ActivationStatusTypeDao status;
    /**
     * Поле БД - start_time
     */
    @Column("start_time")
    private Instant startTime;
    /**
     * Поле БД - end_time
     */
    @Column("end_time")
    private Instant endTime;
    /**
     * Поле БД - json_data
     */
    @Column("json_data")
    private String jsonData;
}
