package com.msnake.cbd.service.entity;

import com.msnake.cbd.dao.model.entity.SeasonEntity;
import com.msnake.cbd.dao.repository.SeasonR2dbcRepository;
import com.msnake.cbd.mapper.entity.SeasonEntityMapper;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.UUID;

@Service
public class SeasonService extends BaseEntityService<SeasonEntity, UUID> {

    private final SeasonR2dbcRepository repository;

    public SeasonService(SeasonR2dbcRepository repository, SeasonEntityMapper entityMapper) {
        super(repository, entityMapper);
        this.repository = repository;
    }

    public Flux<SeasonEntity> findAllActive() {
        return repository.findAllByActive(true);
    }
}
