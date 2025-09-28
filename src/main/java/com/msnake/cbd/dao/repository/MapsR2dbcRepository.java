package com.msnake.cbd.dao.repository;

import com.msnake.cbd.dao.model.entity.MapEntity;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Repository
public interface MapsR2dbcRepository extends R2dbcRepository<MapEntity, UUID> {

    Mono<MapEntity> findBySeasonId(UUID seasonId);
}
