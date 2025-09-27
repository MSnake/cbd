package com.msnake.cbd.dao.repository;

import com.msnake.cbd.dao.model.entity.GameUnitEntity;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Repository
public interface GameUnitR2dbcRepository extends R2dbcRepository<GameUnitEntity, UUID> {

    Mono<GameUnitEntity> findByIdAndSeasonId(UUID id, UUID seasonId);

    Flux<GameUnitEntity> findBySeasonId(UUID seasonId);
}
