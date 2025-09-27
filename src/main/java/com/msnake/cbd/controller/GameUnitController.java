package com.msnake.cbd.controller;

import com.msnake.cbd.mapper.entity.GameUnitEntityMapper;
import com.msnake.cbd.model.request.GameUnitRequestDto;
import com.msnake.cbd.model.response.GameUnitResponseDto;
import com.msnake.cbd.service.entity.GameUnitService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/game/unit")
@RequiredArgsConstructor
public class GameUnitController {

    private final GameUnitService service;
    private final GameUnitEntityMapper mapper;

    @PostMapping
    public Mono<GameUnitResponseDto> create(@RequestBody GameUnitRequestDto requestDto) {
        return Mono.deferContextual(Mono::just)
                .map(ctx -> mapper.requestDtoToEntity(requestDto))
                .flatMap(service::create)
                .map(mapper::entityToResponseDto);
    }

    @PutMapping("/{id}")
    public Mono<GameUnitResponseDto> update(@PathVariable UUID id, @RequestBody GameUnitRequestDto requestDto) {
        return Mono.deferContextual(Mono::just)
                .map(ctx -> mapper.requestDtoToEntity(requestDto, id))
                .flatMap(service::update)
                .map(mapper::entityToResponseDto);
    }

    @GetMapping("/{id}")
    public Mono<GameUnitResponseDto> getById(@PathVariable UUID id) {
        return Mono.deferContextual(Mono::just)
                .flatMap(ctx -> service.findById(id))
                .map(mapper::entityToResponseDto);
    }

    @GetMapping("/season/{seasonId}")
    public Flux<GameUnitResponseDto> findBySeasonId(@PathVariable UUID seasonId) {
        return Mono.deferContextual(Mono::just)
                .flatMapMany(ctx -> service.findBySeasonId(seasonId))
                .map(mapper::entityToResponseDto);
    }
}
