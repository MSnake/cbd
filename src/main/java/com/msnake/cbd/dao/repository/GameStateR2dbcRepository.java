package com.msnake.cbd.dao.repository;

import com.msnake.cbd.dao.model.entity.GameStateEntity;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Repository
public interface GameStateR2dbcRepository extends R2dbcRepository<GameStateEntity, UUID> {

    Mono<GameStateEntity> findByPlayerIdAndSeasonId(String playerId, UUID seasonId);
}
