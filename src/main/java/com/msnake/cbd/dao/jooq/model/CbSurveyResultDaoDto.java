package com.msnake.cbd.dao.jooq.model;

import com.msnake.cbd.dao.model.type.ChangeDirectionType;
import com.msnake.cbd.dao.model.type.NotificationResultStatusType;
import com.msnake.cbd.dao.model.type.PredictionResultStatusType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class CbSurveyResultDaoDto extends BaseDaoDto {

    /**
     * Поле БД - player_id
     */
    private String playerId;
    /**
     * Поле БД - season_id
     */
    private UUID seasonId;
    /**
     * Поле БД - cb_meeting_id
     */
    private UUID cbMeetingId;
    /**
     * Поле БД - change_direction
     */
    private ChangeDirectionType changeDirection;
    /**
     * Поле БД - change_rate
     */
    private Integer changeRate;
    /**
     * Поле БД - prediction_result_status
     */
    private PredictionResultStatusType predictionResultStatus;
    /**
     * Поле БД - notification_result_status
     */
    private NotificationResultStatusType notificationResultStatus;
}
