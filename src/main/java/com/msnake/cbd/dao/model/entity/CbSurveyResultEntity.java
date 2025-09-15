package com.msnake.cbd.dao.model.entity;

import com.msnake.cbd.dao.model.type.ChangeDirectionType;
import com.msnake.cbd.dao.model.type.NotificationResultStatusType;
import com.msnake.cbd.dao.model.type.PredictionResultStatusType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.util.UUID;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Table("cb_survey_results")
public class CbSurveyResultEntity extends BaseEntity {

    /**
     * Поле БД - player_id
     */
    @Column("player_id")
    private String playerId;
    /**
     * Поле БД - season_id
     */
    @Column("season_id")
    private UUID seasonId;
    /**
     * Поле БД - cb_meeting_id
     */
    @Column("cb_meeting_id")
    private UUID cbMeetingId;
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
    /**
     * Поле БД - prediction_result_status
     */
    @Column("prediction_result_status")
    private PredictionResultStatusType predictionResultStatus;
    /**
     * Поле БД - notification_result_status
     */
    @Column("notification_result_status")
    private NotificationResultStatusType notificationResultStatus;
}
