package com.msnake.cbd.service.entity;

import com.msnake.cbd.dao.model.entity.CbMeetingEntity;
import com.msnake.cbd.dao.repository.CbMeetingR2dbcRepository;
import com.msnake.cbd.mapper.entity.CbMeetingEntityMapper;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CbMeetingService extends BaseEntityService<CbMeetingEntity, UUID> {

    public CbMeetingService(CbMeetingR2dbcRepository repository, CbMeetingEntityMapper entityMapper) {
        super(repository, entityMapper);
    }
}
