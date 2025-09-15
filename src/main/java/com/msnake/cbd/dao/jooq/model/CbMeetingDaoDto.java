package com.msnake.cbd.dao.jooq.model;

import com.msnake.cbd.dao.model.type.ChangeDirectionType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.Instant;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class CbMeetingDaoDto extends BaseDaoDto {

    /**
     * Поле БД - meeting_time
     */
    private Instant meetingTime;
    /**
     * Поле БД - reward
     */
    private Long reward;
    /**
     * Поле БД - change_direction
     */
    private ChangeDirectionType changeDirection;
    /**
     * Поле БД - change_rate
     */
    private Integer changeRate;
}
