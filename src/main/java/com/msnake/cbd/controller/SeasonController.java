package com.msnake.cbd.controller;

import com.msnake.cbd.mapper.entity.SeasonEntityMapper;
import com.msnake.cbd.model.request.SeasonRequestDto;
import com.msnake.cbd.model.response.SeasonResponseDto;
import com.msnake.cbd.service.entity.SeasonService;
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
@RequestMapping("/api/v1/season")
@RequiredArgsConstructor
public class SeasonController {

    private final SeasonService service;
    private final SeasonEntityMapper mapper;

    @PostMapping
    public Mono<SeasonResponseDto> create(@RequestBody SeasonRequestDto requestDto) {
        return Mono.deferContextual(Mono::just)
                .map(ctx -> mapper.requestDtoToEntity(requestDto))
                .flatMap(service::create)
                .map(mapper::entityToResponseDto);
    }

    @PutMapping("/{id}")
    public Mono<SeasonResponseDto> update(@PathVariable UUID id, @RequestBody SeasonRequestDto requestDto) {
        return Mono.deferContextual(Mono::just)
                .map(ctx -> mapper.requestDtoToEntity(requestDto, id))
                .flatMap(service::update)
                .map(mapper::entityToResponseDto);
    }

    @GetMapping("/{id}")
    public Mono<SeasonResponseDto> getById(@PathVariable UUID id) {
        return Mono.deferContextual(Mono::just)
                .flatMap(ctx -> service.findById(id))
                .map(mapper::entityToResponseDto);
    }

    @GetMapping("/active")
    public Flux<SeasonResponseDto> getActiveSeason() {
        return Mono.deferContextual(Mono::just)
                .flatMapMany(ctx -> service.findAllActive())
                .map(mapper::entityToResponseDto);
    }
}
