package com.msnake.cbd.service.entity;

import com.msnake.cbd.dao.model.entity.GameStateEntity;
import com.msnake.cbd.dao.repository.GameStateR2dbcRepository;
import com.msnake.cbd.exception.NotFoundException;
import com.msnake.cbd.mapper.entity.GameStateEntityMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Slf4j
@Service
public class GameStateService extends BaseEntityService<GameStateEntity, UUID> {

    private final GameStateR2dbcRepository repository;

    public GameStateService(GameStateR2dbcRepository repository, GameStateEntityMapper entityMapper) {
        super(repository, entityMapper);
        this.repository = repository;
    }

    public Mono<GameStateEntity> getGameStateBySeason(String playerId, UUID seasonId) {
        return Mono.deferContextual(Mono::just)
                .flatMap(ctx -> repository.findByPlayerIdAndSeasonId(playerId, seasonId))
                .switchIfEmpty(Mono.error(new NotFoundException("Not found game state with player id = " + playerId + " and seasonId = " + seasonId,
                        "Состояние игрового процесса с заданным идентификатором игрока и идентификатором сезона не найдено")))
                .doOnSuccess(it -> log.debug("Успешное получение состояния игрового процесса из БД по идентификатору игрока {} и идентификатору сезона {}", playerId, seasonId))
                .doOnError(it -> log.debug("Произошла ошибка при поиске состояния игрового процесса в БД по идентификатору игрока {} и идентификатору сезона {}", playerId, seasonId, it));
    }
}
