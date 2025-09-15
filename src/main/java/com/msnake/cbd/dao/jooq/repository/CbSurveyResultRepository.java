package com.msnake.cbd.dao.jooq.repository;

import com.msnake.cbd.dao.jooq.model.CbSurveyResultDaoDto;
import com.msnake.cbd.dao.jooq.generated.tables.records.CbSurveyResultsRecord;
import com.msnake.cbd.dao.model.type.ChangeDirectionType;
import com.msnake.cbd.dao.model.type.NotificationResultStatusType;
import com.msnake.cbd.dao.model.type.PredictionResultStatusType;
import io.r2dbc.spi.Row;
import org.jooq.DSLContext;
import org.jooq.impl.DSL;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Repository;

import java.util.Objects;
import java.util.UUID;

import static com.msnake.cbd.dao.jooq.generated.tables.CbSurveyResults.CB_SURVEY_RESULTS;


@Repository
public class CbSurveyResultRepository extends BaseRepository<CbSurveyResultsRecord, CbSurveyResultDaoDto, UUID> {

    public CbSurveyResultRepository(DSLContext dsl, DatabaseClient client) {
        super(dsl, client, CB_SURVEY_RESULTS);
    }

    @Override
    protected CbSurveyResultDaoDto mapRowToDto(Row row) {
        CbSurveyResultDaoDto result = CbSurveyResultDaoDto.builder()
                .playerId(row.get("player_id", String.class))
                .seasonId(row.get("season_id", UUID.class))
                .cbMeetingId(row.get("cb_meeting_id", UUID.class))
                .changeRate(row.get("change_rate", Integer.class))
                .build();

        String changeDirectionStringValue = row.get("change_direction", String.class);
        if (Objects.nonNull(changeDirectionStringValue)) {
            result.setChangeDirection(ChangeDirectionType.valueOf(changeDirectionStringValue));
        }
        String predictionResultStatusValue = row.get("prediction_result_status", String.class);
        if (Objects.nonNull(predictionResultStatusValue)) {
            result.setPredictionResultStatus(PredictionResultStatusType.valueOf(predictionResultStatusValue));
        }
        String notificationResultStatusValue = row.get("notification_result_status", String.class);
        if (Objects.nonNull(notificationResultStatusValue)) {
            result.setNotificationResultStatus(NotificationResultStatusType.valueOf(notificationResultStatusValue));
        }

        fillBaseEntityFromRow(result, row);
        return result;
    }

    @Override
    protected CbSurveyResultsRecord toRecord(CbSurveyResultDaoDto entity) {
        CbSurveyResultsRecord record = DSL.using(dsl.configuration()).newRecord(CB_SURVEY_RESULTS);

        record.set(CB_SURVEY_RESULTS.PLAYER_ID, entity.getPlayerId());
        record.set(CB_SURVEY_RESULTS.CB_MEETING_ID, entity.getCbMeetingId());
        record.set(CB_SURVEY_RESULTS.SEASON_ID, entity.getSeasonId());
        record.set(CB_SURVEY_RESULTS.CHANGE_RATE, entity.getChangeRate());
        record.set(CB_SURVEY_RESULTS.CHANGE_DIRECTION, entity.getChangeDirection().name());
        record.set(CB_SURVEY_RESULTS.PREDICTION_RESULT_STATUS, entity.getPredictionResultStatus().name());
        record.set(CB_SURVEY_RESULTS.NOTIFICATION_RESULT_STATUS, entity.getNotificationResultStatus().name());
        //Default Fields
        record.set(CB_SURVEY_RESULTS.ID, entity.getId());
        record.set(CB_SURVEY_RESULTS.CREATE_TIME, entity.getCreateTime().toEpochMilli());
        record.set(CB_SURVEY_RESULTS.CREATE_USER, entity.getCreateUser());
        record.set(CB_SURVEY_RESULTS.LAST_MODIFY_TIME, entity.getLastModifyTime().toEpochMilli());
        record.set(CB_SURVEY_RESULTS.LAST_MODIFY_USER, entity.getLastModifyUser());

        return record;
    }
}
