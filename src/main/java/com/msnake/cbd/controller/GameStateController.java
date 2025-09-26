package com.msnake.cbd.controller;

import com.msnake.cbd.mapper.entity.GameStateEntityMapper;
import com.msnake.cbd.model.request.GameStateRequestDto;
import com.msnake.cbd.model.response.GameStateResponseDto;
import com.msnake.cbd.service.entity.GameStateService;
import lombok.RequiredArgsConstructor;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.UUID;

import static com.msnake.cbd.utils.RequestHeaderUtils.createPlatformHeader;

@RestController
@RequestMapping("/api/v1/game/state")
@RequiredArgsConstructor
public class GameStateController {

    private final GameStateService service;
    private final GameStateEntityMapper mapper;

    @PostMapping
    public Mono<GameStateResponseDto> create(@RequestBody GameStateRequestDto requestDto,
                                             @RequestHeader MultiValueMap<String, String> httpHeaders) {
        return Mono.deferContextual(Mono::just)
                .map(ctx -> mapper.requestDtoToEntity(requestDto, createPlatformHeader(httpHeaders).getPlayerId()))
                .flatMap(service::create)
                .map(mapper::entityToResponseDto);
    }

    @PutMapping("/{id}")
    public Mono<GameStateResponseDto> update(@PathVariable UUID id, @RequestBody GameStateRequestDto requestDto) {
        return Mono.deferContextual(Mono::just)
                .map(ctx -> mapper.requestDtoToEntity(requestDto, id))
                .flatMap(service::update)
                .map(mapper::entityToResponseDto);
    }

    @GetMapping("/{id}")
    public Mono<GameStateResponseDto> getById(@PathVariable UUID id) {
        return Mono.deferContextual(Mono::just)
                .flatMap(ctx -> service.findById(id))
                .map(mapper::entityToResponseDto);
    }
}
