package com.msnake.cbd.controller;

import com.msnake.cbd.mapper.entity.GameUnitStateEntityMapper;
import com.msnake.cbd.model.request.GameUnitStateRequestDto;
import com.msnake.cbd.model.response.GameUnitStateResponseDto;
import com.msnake.cbd.service.entity.GameUnitStateService;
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
@RequestMapping("/api/v1/game/unit/state")
@RequiredArgsConstructor
public class GameUnitStateController {

    private final GameUnitStateService service;
    private final GameUnitStateEntityMapper mapper;

    @PostMapping
    public Mono<GameUnitStateResponseDto> create(@RequestBody GameUnitStateRequestDto requestDto,
                                                 @RequestHeader MultiValueMap<String, String> httpHeaders) {
        return Mono.deferContextual(Mono::just)
                .map(ctx -> mapper.requestDtoToEntity(requestDto, createPlatformHeader(httpHeaders).getPlayerId()))
                .flatMap(service::create)
                .map(mapper::entityToResponseDto);
    }

    @PutMapping("/{id}")
    public Mono<GameUnitStateResponseDto> update(@PathVariable UUID id, @RequestBody GameUnitStateRequestDto requestDto) {
        return Mono.deferContextual(Mono::just)
                .map(ctx -> mapper.requestDtoToEntity(requestDto, id))
                .flatMap(service::update)
                .map(mapper::entityToResponseDto);
    }

    @GetMapping("/{id}")
    public Mono<GameUnitStateResponseDto> getById(@PathVariable UUID id) {
        return Mono.deferContextual(Mono::just)
                .flatMap(ctx -> service.findById(id))
                .map(mapper::entityToResponseDto);
    }
}
