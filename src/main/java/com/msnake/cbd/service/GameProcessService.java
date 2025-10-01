package com.msnake.cbd.service;

import com.msnake.cbd.dao.model.entity.GameStateEntity;
import com.msnake.cbd.dao.model.entity.GameUnitEntity;
import com.msnake.cbd.dao.model.entity.GameUnitStateEntity;
import com.msnake.cbd.exception.ImpossibleOperationException;
import com.msnake.cbd.exception.NotFoundException;
import com.msnake.cbd.model.InitGameResult;
import com.msnake.cbd.service.entity.GameStateService;
import com.msnake.cbd.service.entity.GameUnitService;
import com.msnake.cbd.service.entity.GameUnitStateService;
import com.msnake.cbd.service.entity.MapService;
import com.msnake.cbd.service.entity.SeasonService;
import com.msnake.cbd.service.generator.GameStateGenerator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Mono;

import java.time.Instant;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class GameProcessService {

    private final SeasonService seasonService;
    private final MapService mapService;
    private final GameUnitService gameUnitService;
    private final GameUnitStateService gameUnitStateService;
    private final GameStateService gameStateService;
    private final GameStateGenerator gameStateGenerator;

    @Transactional
    public Mono<InitGameResult> initGame(String playerId, UUID seasonId) {
        return Mono.deferContextual(Mono::just)
                .doOnNext(ctx -> log.debug("Инициализация игрового состояния для игрока {} в сезоне {}", playerId, seasonId))
                .flatMap(ctx -> getOrCreateGameState(playerId, seasonId))
                .flatMap(gameStateEntity -> Mono.zip(
                                Mono.just(gameStateEntity),
                                mapService.getMapBySeason(seasonId),
                                gameUnitStateService.findBySeasonForPlayer(playerId, seasonId).collectList()
                        )
                )
                .map(tuple -> InitGameResult.builder()
                        .gameStateEntity(tuple.getT1())
                        .mapEntity(tuple.getT2())
                        .gameUnitStateEntityList(tuple.getT3()).build()
                )
                .doOnSuccess(result -> log.info("Успешная инициализация игрового состояния для игрока {} в сезоне {} с {} игровыми единицами",
                        playerId, seasonId, result.getGameUnitStateEntityList().size()))
                .doOnError(error -> log.error("Ошибка при инициализации игрового состояния для игрока {} в сезоне {}. Подробнее: {}",
                        playerId, seasonId, error.getMessage(), error));
    }

    @Transactional
    public Mono<Void> buyUnit(String playerId, UUID seasonId, UUID unitId) {
        return Mono.deferContextual(Mono::just)
                .flatMap(ctx -> gameUnitService.getGameUnitBySeason(unitId, seasonId))
                .flatMap(gameUnit -> buyUnit(playerId, seasonId, gameUnit))
                .doOnSuccess(it -> log.info("Успешная покупка игровой единицы с идентификатором {} в сезоне {} для игрока {}", unitId, seasonId, playerId))
                .doOnError(error -> log.error("Ошибка при покупке игровой единицы с идентификатором {} в сезоне {} для игрока {}. Подробнее: {}",
                        unitId, seasonId, playerId, error.getMessage()))
                .then();
    }

    @Transactional
    public Mono<Void> levelUpGameUnitState(String playerId, UUID seasonId, UUID unitId) {
        return Mono.deferContextual(Mono::just)
                .flatMap(ctx -> gameUnitStateService.getBySeasonAndUnitForPlayer(playerId, seasonId, unitId))
                .filter(gameUnitState -> Instant.now().isAfter(gameUnitState.getLevelUpTime()))
                .switchIfEmpty(Mono.error(new ImpossibleOperationException("Upgrade unit state level operation not available cause level up time has not been reached",
                        "Повышение уровня состояния игровой единицы недоступно в связи с тем, что время обновления еще не наступило")))
                .flatMap(gameUnitState -> levelUpGameUnitState(playerId, seasonId, gameUnitState))
                .doOnSuccess(it -> log.info("Успешное повышение уровня игровой единицы {} в сезоне {} для игрока {}", unitId, seasonId, playerId))
                .doOnError(error -> log.error("Ошибка при повышении уровня игровой единицы {} в сезоне {} для игрока {}. Подробнее: {}",
                        unitId, seasonId, playerId, error.getMessage()))
                .then();
    }

    @Transactional
    public Mono<Void> collectEarning(String playerId, UUID seasonId, UUID unitId) {
        return Mono.deferContextual(Mono::just)
                .flatMap(ctx -> gameUnitStateService.getBySeasonAndUnitForPlayer(playerId, seasonId, unitId))
                .filter(gameUnitState -> Instant.now().isAfter(gameUnitState.getEarningTime()))
                .switchIfEmpty(Mono.error(new ImpossibleOperationException("Collect earning operation not available cause earning time has not been reached",
                        "Сбор прибыли недоступен в связи с тем, что время сбора прибыли еще не наступило")))
                .flatMap(gameUnitState -> collectEarning(playerId, seasonId, gameUnitState))
                .doOnSuccess(it -> log.info("Успешный сбор прибыли с игровой единицы {} в сезоне {} для игрока {}", unitId, seasonId, playerId))
                .doOnError(error -> log.error("Ошибка при сборе прибыли с игровой единицы {} в сезоне {} для игрока {}. Подробнее: {}",
                        unitId, seasonId, playerId, error.getMessage()))
                .then();
    }

    private Mono<GameStateEntity> getOrCreateGameState(String playerId, UUID seasonId) {
        return gameStateService.getGameStateBySeason(playerId, seasonId)
                .onErrorResume(NotFoundException.class, e -> {
                    log.debug("Не найдено существующее игровое состояние для игрока {} в сезоне {}. \n" +
                            "Приступаю к созданию нового игрового состояния для игрока {} в сезоне {}", playerId, seasonId, playerId, seasonId);
                    return createNewGameState(playerId, seasonId);
                });
    }


    private Mono<GameStateEntity> createNewGameState(String playerId, UUID seasonId) {
        return Mono.deferContextual(Mono::just)
                .flatMap(ctx -> Mono.zip(
                        seasonService.findById(seasonId),
                        mapService.getMapBySeason(seasonId),
                        gameUnitService.findBySeasonId(seasonId).collectList())
                )
                .map(tuple -> gameStateGenerator.generate(playerId, tuple.getT1(), tuple.getT2(), tuple.getT3()))
                .flatMap(gameStateService::create);
    }

    private Mono<Void> buyUnit(String playerId, UUID seasonId, GameUnitEntity gameUnit) {
        return Mono.deferContextual(Mono::just)
                .flatMap(ctx -> gameStateService.getGameStateBySeason(playerId, seasonId))
                .filter(gameState -> gameState.getBalance() > gameUnit.getBaseCost())
                .switchIfEmpty(Mono.error(new ImpossibleOperationException("Buy unit operation not available cause is not enough balance",
                        "Покупка игровой единицы недоступна в связи с нехваткой средств на балансе")))
                .flatMap(gameState -> {
                    // 1. Обновляем баланс игрока
                    long newBalanceValue = gameState.getBalance() - gameUnit.getBaseCost();
                    gameState.setBalance(newBalanceValue);
                    Mono<GameStateEntity> updatedGameState = gameStateService.update(gameState);

                    // 2. Создаем запись о состоянии игровой единцы для игрока на основе данных об игровой единие
                    Mono<GameUnitStateEntity> createdGameUnitState = gameUnitStateService.createByGameUnit(playerId, seasonId, gameUnit);

                    // 3. Выполняем оба обновления параллельно
                    return updatedGameState.and(createdGameUnitState);
                });
    }

    private Mono<Void> levelUpGameUnitState(String playerId, UUID seasonId, GameUnitStateEntity gameUnitState) {
        return Mono.deferContextual(Mono::just)
                .flatMap(ctx -> gameStateService.getGameStateBySeason(playerId, seasonId))
                .filter(gameState -> gameState.getBalance() > gameUnitState.getLevelUpCost())
                .switchIfEmpty(Mono.error(new ImpossibleOperationException("Upgrade unit state level operation not available cause is not enough balance",
                        "Повышение уровня состояния игровой единицы недоступно в связи с нехваткой средств на балансе")))
                .flatMap(gameState -> {
                    // 1. Обновляем баланс игрока
                    long newBalanceValue = gameState.getBalance() - gameUnitState.getLevelUpCost();
                    gameState.setBalance(newBalanceValue);
                    Mono<GameStateEntity> updatedGameState = gameStateService.update(gameState);

                    // 2. Обновляем показатели связанные с переходом на новый уровень
                    Mono<GameUnitStateEntity> updatedGameUnitState = gameUnitStateService.levelUp(gameUnitState);

                    // 3. Выполняем оба обновления параллельно
                    return updatedGameState.and(updatedGameUnitState);
                });
    }

    private Mono<Void> collectEarning(String playerId, UUID seasonId, GameUnitStateEntity gameUnitState) {
        return Mono.deferContextual(Mono::just)
                .flatMap(ctx -> gameStateService.getGameStateBySeason(playerId, seasonId))
                .flatMap(gameState -> {
                    // 1. Обновляем баланс игрока
                    long newBalanceValue = gameState.getBalance() + gameUnitState.getEarning();
                    gameState.setBalance(newBalanceValue);
                    Mono<GameStateEntity> gameStateUpdate = gameStateService.update(gameState);

                    // 2. Обновляем время следующего сбора прибыли
                    Instant nextEarnTime = Instant.now().plusSeconds(gameUnitState.getEarningCoolDown());
                    gameUnitState.setEarningTime(nextEarnTime);
                    Mono<GameUnitStateEntity> gameUnitStateUpdate = gameUnitStateService.update(gameUnitState);

                    // 3. Выполняем оба обновления параллельно
                    // Mono.when(gameStateUpdate, gameUnitStateUpdate) - можно и так
                    return gameStateUpdate.and(gameUnitStateUpdate);
                });
    }
}
