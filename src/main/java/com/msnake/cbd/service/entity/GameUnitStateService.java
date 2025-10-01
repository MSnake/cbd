package com.msnake.cbd.service.entity;

import com.msnake.cbd.dao.model.entity.GameUnitEntity;
import com.msnake.cbd.dao.model.entity.GameUnitStateEntity;
import com.msnake.cbd.dao.repository.GameUnitStateR2dbcRepository;
import com.msnake.cbd.exception.NotFoundException;
import com.msnake.cbd.mapper.entity.GameUnitStateEntityMapper;
import com.msnake.cbd.mapper.function.GameUnitStateLevelUpEntityMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Slf4j
@Service
public class GameUnitStateService extends BaseEntityService<GameUnitStateEntity, UUID> {
    private final GameUnitStateR2dbcRepository repository;
    private final GameUnitStateEntityMapper entityMapper;
    private final GameUnitStateLevelUpEntityMapper levelUpMapper;
    private final GameUnitService gameUnitService;

    public GameUnitStateService(GameUnitStateR2dbcRepository repository, GameUnitStateEntityMapper entityMapper,
                                GameUnitStateLevelUpEntityMapper levelUpMapper, GameUnitService gameUnitService) {
        super(repository, entityMapper);
        this.repository = repository;
        this.entityMapper = entityMapper;
        this.levelUpMapper = levelUpMapper;
        this.gameUnitService = gameUnitService;
    }

    public Mono<GameUnitStateEntity> createByGameUnit(String playerId, UUID seasonId, GameUnitEntity gameUnit) {
        return Mono.deferContextual(Mono::just)
                .map(ctx -> entityMapper.gameUnitToNewEntity(gameUnit, playerId, seasonId))
                .flatMap(this::create)
                .doOnSuccess(it -> log.debug("Успешное добавление игровой единицы с идентификатором {} для игрока {} " +
                        "в сезоне с идентификатором {}", gameUnit.getId(), playerId, seasonId))
                .doOnError(error -> log.debug("Произошла ошибка при добавлении игровой единицы с идентификатором {} " +
                        "для игрока {} в сезоне с идентификатором {}", gameUnit.getId(), playerId, seasonId, error));
    }

    public Flux<GameUnitStateEntity> findBySeasonForPlayer(String playerId, UUID seasonId) {
        return Mono.deferContextual(Mono::just)
                .flatMapMany(ctx -> repository.findByPlayerIdAndSeasonId(playerId, seasonId))
                .doOnNext(entity -> log.trace("Найдено состояние игровой единицы с идентификатором: {}", entity.getId()))
                .doOnComplete(() -> log.debug("Успешное получение состояний игровых единиц из БД по идентификатору " +
                        " сезона {} и идентификатору игрока {}", seasonId, playerId))
                .doOnError(error -> log.debug("Произошла ошибка при поиске состояний игровых единиц в БД по идентификатору " +
                        " сезона {} и идентификатору игрока {}", seasonId, playerId, error));
    }

    public Mono<GameUnitStateEntity> getBySeasonAndUnitForPlayer(String playerId, UUID seasonId, UUID unitId) {
        return Mono.deferContextual(Mono::just)
                .flatMap(ctx -> repository.findByPlayerIdAndSeasonIdAndGameUnitId(playerId, seasonId, unitId))
                .switchIfEmpty(Mono.error(new NotFoundException("Not found game unit state with unit id = " + unitId +
                        " and season id = " + seasonId + " for player id = " + playerId,
                        "Состояние игровой единицы с заданным идентификатором игровой единицы, идентификатором сезона для игрока не найдена")))
                .doOnSuccess(it -> log.debug("Успешное получение состояния игровой единицы из БД по идентификатору " +
                        "игровой единицы {}, идентификатору сезона {} и идентификатору игрока {}", unitId, seasonId, playerId))
                .doOnError(error -> log.debug("Произошла ошибка при поиске состояния игровой единицы в БД по идентификатору " +
                        "игровой единицы {}, идентификатору сезона {} и идентификатору игрока {}", unitId, seasonId, playerId, error));
    }

    public Mono<GameUnitStateEntity> levelUp(GameUnitStateEntity sourceGameUnitState) {
        return Mono.deferContextual(Mono::just)
                .flatMap(ctx -> gameUnitService.getGameUnitBySeason(sourceGameUnitState.getGameUnitId(), sourceGameUnitState.getSeasonId()))
                .map(gameUnit -> levelUpMapper.toNextLevelEntity(sourceGameUnitState, gameUnit))
                .flatMap(this::update);
    }
}
