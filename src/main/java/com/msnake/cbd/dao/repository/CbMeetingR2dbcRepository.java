package com.msnake.cbd.dao.repository;

import com.msnake.cbd.dao.model.entity.CbMeetingEntity;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CbMeetingR2dbcRepository extends R2dbcRepository<CbMeetingEntity, UUID> {

}
