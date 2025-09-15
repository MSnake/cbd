package com.msnake.cbd.dao.jooq.model;

import com.msnake.cbd.dao.model.type.ChangeDirectionDao;
import com.msnake.cbd.dao.model.type.NotificationResultStatusDao;
import com.msnake.cbd.dao.model.type.PredictionResultStatusDao;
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
    private ChangeDirectionDao changeDirection;
    /**
     * Поле БД - change_rate
     */
    private Integer changeRate;
    /**
     * Поле БД - prediction_result_status
     */
    private PredictionResultStatusDao predictionResultStatus;
    /**
     * Поле БД - notification_result_status
     */
    private NotificationResultStatusDao notificationResultStatus;
}
