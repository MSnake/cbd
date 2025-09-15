package com.msnake.cbd.dao.jooq.repository;

import com.msnake.cbd.dao.jooq.model.CbMeetingDaoDto;
import com.msnake.cbd.dao.jooq.generated.tables.records.CbMeetingsRecord;
import com.msnake.cbd.dao.model.type.ChangeDirectionType;
import io.r2dbc.spi.Row;
import org.jooq.DSLContext;
import org.jooq.impl.DSL;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

import static com.msnake.cbd.dao.jooq.generated.tables.CbMeetings.CB_MEETINGS;


@Repository
public class CbMeetingRepository extends BaseRepository<CbMeetingsRecord, CbMeetingDaoDto, UUID> {

    public CbMeetingRepository(DSLContext dsl, DatabaseClient client) {
        super(dsl, client, CB_MEETINGS);
    }

    @Override
    protected CbMeetingDaoDto mapRowToDto(Row row) {
        CbMeetingDaoDto result = CbMeetingDaoDto.builder()
                .reward(row.get("reward", Long.class))
                .changeRate(row.get("change_rate", Integer.class))
                .build();

        Long meetingTimeLongValue = row.get("meeting_time", Long.class);
        if (Objects.nonNull(meetingTimeLongValue)) {
            result.setMeetingTime(Instant.ofEpochMilli(meetingTimeLongValue));
        }
        String changeDirectionStringValue = row.get("change_direction", String.class);
        if (Objects.nonNull(changeDirectionStringValue)) {
            result.setChangeDirection(ChangeDirectionType.valueOf(changeDirectionStringValue));
        }

        fillBaseEntityFromRow(result, row);
        return result;
    }

    @Override
    protected CbMeetingsRecord toRecord(CbMeetingDaoDto entity) {
        CbMeetingsRecord record = DSL.using(dsl.configuration()).newRecord(CB_MEETINGS);

        record.set(CB_MEETINGS.MEETING_TIME, entity.getMeetingTime().toEpochMilli());
        record.set(CB_MEETINGS.CHANGE_DIRECTION, entity.getChangeDirection().name());
        record.set(CB_MEETINGS.REWARD, entity.getReward());
        record.set(CB_MEETINGS.CHANGE_RATE, entity.getChangeRate());
        //Default Fields
        record.set(CB_MEETINGS.ID, entity.getId());
        record.set(CB_MEETINGS.CREATE_TIME, entity.getCreateTime().toEpochMilli());
        record.set(CB_MEETINGS.CREATE_USER, entity.getCreateUser());
        record.set(CB_MEETINGS.LAST_MODIFY_TIME, entity.getLastModifyTime().toEpochMilli());
        record.set(CB_MEETINGS.LAST_MODIFY_USER, entity.getLastModifyUser());

        return record;
    }
}
