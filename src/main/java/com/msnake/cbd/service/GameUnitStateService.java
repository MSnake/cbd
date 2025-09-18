package com.msnake.cbd.service;

import com.msnake.cbd.dao.model.entity.GameUnitEntity;
import com.msnake.cbd.dao.model.entity.GameUnitStateEntity;
import com.msnake.cbd.dao.repository.GameUnitStateR2dbcRepository;
import com.msnake.cbd.mapper.GameUnitStateMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Slf4j
@Service
public class GameUnitStateService extends BaseService<GameUnitStateEntity, UUID> {
    private final GameUnitStateR2dbcRepository repository;
    private final GameUnitStateMapper mapper;

    public GameUnitStateService(GameUnitStateR2dbcRepository repository, GameUnitStateMapper mapper) {
        super(repository);
        this.repository = repository;
        this.mapper = mapper;
    }

    public Mono<GameUnitStateEntity> createByGameUnit(String playerId, UUID seasonId, GameUnitEntity gameUnit) {
        return Mono.deferContextual(Mono::just)
                .map(ctx -> mapper.gameUnitToNewEntity(gameUnit, playerId, seasonId))
                .flatMap(this::create)
                .doOnSuccess(it -> log.debug("Успешное добавление игровой единицы с идентификатором {} для игрока {} в сезоне с идентификатором {}", gameUnit.getId(), playerId, seasonId))
                .doOnError(error -> log.debug("Произошла ошибка при добавлении игровой единицы с идентификатором {} для игрока {} в сезоне с идентификатором {}", gameUnit.getId(), playerId, seasonId, error));
    }
}
