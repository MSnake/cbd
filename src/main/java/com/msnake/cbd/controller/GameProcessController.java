package com.msnake.cbd.controller;

import com.msnake.cbd.mapper.function.InitGameStateMapper;
import com.msnake.cbd.model.response.game.process.state.GameStateInitResponseDto;
import com.msnake.cbd.service.GameProcessService;
import lombok.RequiredArgsConstructor;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.UUID;

import static com.msnake.cbd.utils.RequestHeaderUtils.createPlatformHeader;

@RestController
@RequestMapping("/api/v1/game/process")
@RequiredArgsConstructor
public class GameProcessController {

    private final GameProcessService service;
    private final InitGameStateMapper initGameStateMapper;

    @PostMapping("/season/{seasonId}/game/init")
    public Mono<GameStateInitResponseDto> initGame(@PathVariable UUID seasonId,
                                                   @RequestHeader MultiValueMap<String, String> httpHeaders) {
        return Mono.deferContextual(Mono::just)
                .flatMap(ctx -> service.initGame(createPlatformHeader(httpHeaders).getPlayerId(), seasonId))
                .map(result -> initGameStateMapper.toGameStateInitResponseDto(result.getMapEntity(), result.getGameStateEntity(), result.getGameUnitStateEntityList()));
    }

    @PostMapping("/season/{seasonId}/unit/{unitId}/buy")
    public Mono<Void> buyUnit(@PathVariable UUID seasonId, @PathVariable UUID unitId,
                              @RequestHeader MultiValueMap<String, String> httpHeaders) {
        return Mono.deferContextual(Mono::just)
                .flatMap(ctx -> service.buyUnit(createPlatformHeader(httpHeaders).getPlayerId(), seasonId, unitId));
    }

    @PostMapping("/season/{seasonId}/unit/{unitId}/state/level/up")
    public Mono<Void> levelUpGameUnitState(@PathVariable UUID seasonId, @PathVariable UUID unitId,
                                           @RequestHeader MultiValueMap<String, String> httpHeaders) {
        return Mono.deferContextual(Mono::just)
                .flatMap(ctx -> service.levelUpGameUnitState(createPlatformHeader(httpHeaders).getPlayerId(), seasonId, unitId));
    }

    @PostMapping("/season/{seasonId}/unit/{unitId}/earning/collect")
    public Mono<Void> collectEarning(@PathVariable UUID seasonId, @PathVariable UUID unitId,
                                     @RequestHeader MultiValueMap<String, String> httpHeaders) {
        return Mono.deferContextual(Mono::just)
                .flatMap(ctx -> service.collectEarning(createPlatformHeader(httpHeaders).getPlayerId(), seasonId, unitId));
    }
}
