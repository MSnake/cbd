package com.msnake.cbd.dao.model.entity;

import com.msnake.cbd.dao.model.type.ChangeDirectionType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.Instant;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Table("cb_meetings")
public class CbMeetingEntity extends BaseEntity {

    /**
     * Поле БД - meeting_time
     */
    @Column("meeting_time")
    private Instant meetingTime;
    /**
     * Поле БД - reward
     */
    @Column("reward")
    private Long reward;
    /**
     * Поле БД - change_direction
     */
    @Column("change_direction")
    private ChangeDirectionType changeDirection;
    /**
     * Поле БД - change_rate
     */
    @Column("change_rate")
    private Integer changeRate;
}
