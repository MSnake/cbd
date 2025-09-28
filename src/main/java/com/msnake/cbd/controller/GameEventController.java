package com.msnake.cbd.controller;

import com.msnake.cbd.dao.model.type.GameEventType;
import com.msnake.cbd.mapper.entity.GameEventEntityMapper;
import com.msnake.cbd.model.request.GameEventRequestDto;
import com.msnake.cbd.model.response.GameEventResponseDto;
import com.msnake.cbd.model.response.json.game.event.DefaultEventDataResponseDto;
import com.msnake.cbd.service.entity.GameEventService;
import com.msnake.cbd.utils.validator.GameEventRequestDtoValidator;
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
@RequestMapping("/api/v1/game/event")
@RequiredArgsConstructor
public class GameEventController {

    private final GameEventService service;
    private final GameEventRequestDtoValidator gameEventRequestDtoValidator;
    private final GameEventEntityMapper mapper;

    @PostMapping
    public Mono<GameEventResponseDto> create(@RequestBody GameEventRequestDto requestDto) {
        return Mono.deferContextual(Mono::just)
                .doOnNext(ctx -> gameEventRequestDtoValidator.validate(requestDto))
                .map(ctx -> mapper.requestDtoToEntity(requestDto))
                .flatMap(service::create)
                .map(mapper::entityToResponseDto);
    }

    @PutMapping("/{id}")
    public Mono<GameEventResponseDto> update(@PathVariable UUID id, @RequestBody GameEventRequestDto requestDto) {
        return Mono.deferContextual(Mono::just)
                .doOnNext(ctx -> gameEventRequestDtoValidator.validate(requestDto))
                .map(ctx -> mapper.requestDtoToEntity(requestDto, id))
                .flatMap(service::update)
                .map(mapper::entityToResponseDto);
    }

    @GetMapping("/{id}")
    public Mono<GameEventResponseDto> getById(@PathVariable UUID id) {
        return Mono.deferContextual(Mono::just)
                .flatMap(ctx -> service.findById(id))
                .map(mapper::entityToResponseDto);
    }

    @GetMapping("/type/list")
    public Flux<GameEventType> getEventTypes() {
        return Mono.deferContextual(ctx -> Mono.just(GameEventType.values()))
                .flatMapMany(Flux::fromArray);
    }

    @GetMapping("/type/default/{id}")
    public Mono<DefaultEventDataResponseDto> getDefaultEvent(@PathVariable UUID id) {
        return Mono.deferContextual(Mono::just)
                .flatMap(ctx -> service.getDefaultEventById(id))
                .map(mapper::defaultEventDataToDefaultEventDataResponseDto);
    }
}
