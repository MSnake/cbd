package com.msnake.cbd.service;

import com.msnake.cbd.dao.model.entity.GameUnitEntity;
import com.msnake.cbd.dao.model.entity.GameUnitStateEntity;
import com.msnake.cbd.exception.ImpossibleOperationException;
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

    private final GameUnitService gameUnitService;
    private final GameUnitStateService gameUnitStateService;
    private final GameStateService gameStateService;

    @Transactional
    public Mono<Void> buyUnit(String playerId, UUID seasonId, UUID unitId) {
        return Mono.deferContextual(Mono::just)
                .flatMap(ctx -> gameUnitService.getGameUnitBySeason(unitId, seasonId))
                .flatMap(gameUnit -> buyUnit(playerId, seasonId, gameUnit))
                .doOnSuccess(it -> log.info("Successfully purchased unit {} in season {} for player {}", unitId, seasonId, playerId))
                .doOnError(error -> log.error("Failed to purchase unit {} in season {} for player {}: {}", unitId, seasonId, playerId, error.getMessage()))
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
                .doOnSuccess(it -> log.info("Successfully up level for unit {} in season {} for player {}", unitId, seasonId, playerId))
                .doOnError(error -> log.error("Failed to up level for unit {} in season {} for player {}: {}", unitId, seasonId, playerId, error.getMessage()))
                .then();
    }

    private Mono<Void> levelUpGameUnitState(String playerId, UUID seasonId, GameUnitStateEntity gameUnitState) {
        return Mono.deferContextual(Mono::just)
                .flatMap(ctx -> gameStateService.getGameStateBySeason(playerId, seasonId))
                .filter(gameState -> gameState.getBalance() > gameUnitState.getLevelUpCost())
                .switchIfEmpty(Mono.error(new ImpossibleOperationException("Upgrade unit state level operation not available cause is not enough balance",
                        "Повышение уровня состояния игровой единицы недоступно в связи с нехваткой средств на балансе")))
                .flatMap(gameState -> {
                    long newBalanceValue = gameState.getBalance() - gameUnitState.getLevelUpCost();
                    gameState.setBalance(newBalanceValue);
                    return gameStateService.update(gameState);
                })
                .flatMap(gameState -> gameUnitStateService.levelUp(gameUnitState))
                .then();
    }

    private Mono<Void> buyUnit(String playerId, UUID seasonId, GameUnitEntity gameUnit) {
        return Mono.deferContextual(Mono::just)
                .flatMap(ctx -> gameStateService.getGameStateBySeason(playerId, seasonId))
                .filter(gameState -> gameState.getBalance() > gameUnit.getBaseCost())
                .switchIfEmpty(Mono.error(new ImpossibleOperationException("Buy unit operation not available cause is not enough balance",
                        "Покупка игровой единицы недоступна в связи с нехваткой средств на балансе")))
                .flatMap(gameState -> {
                    long newBalanceValue = gameState.getBalance() - gameUnit.getBaseCost();
                    gameState.setBalance(newBalanceValue);
                    return gameStateService.update(gameState);
                })
                .flatMap(gameState -> gameUnitStateService.createByGameUnit(playerId, seasonId, gameUnit))
                .then();
    }
}
