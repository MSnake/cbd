package com.msnake.cbd.service;

import com.msnake.cbd.dao.model.entity.CbMeetingEntity;
import com.msnake.cbd.dao.repository.CbMeetingR2dbcRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CbMeetingService extends BaseService<CbMeetingEntity, UUID> {

    public CbMeetingService(CbMeetingR2dbcRepository repository) {
        super(repository);
    }
}
