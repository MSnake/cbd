package com.msnake.cbd.service;

import com.msnake.cbd.dao.model.entity.SeasonsEntity;
import com.msnake.cbd.dao.repository.SeasonR2dbcRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class SeasonService extends BaseService<SeasonsEntity, UUID> {

    public SeasonService(SeasonR2dbcRepository repository) {
        super(repository);
    }
}
