package com.msnake.cbd.controller;

import com.msnake.cbd.dao.model.entity.GameStateEntity;
import com.msnake.cbd.service.GameStateService;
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
@RequestMapping("/api/v1/game/state")
@RequiredArgsConstructor
public class GameStateController {

    private final GameStateService service;

    @PostMapping
    public Mono<GameStateEntity> create(@RequestBody GameStateEntity dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public Mono<GameStateEntity> update(@PathVariable UUID id, @RequestBody GameStateEntity dto) {
        dto.setId(id);
        return service.update(dto);
    }

    @GetMapping("/{id}")
    public Mono<GameStateEntity> getById(@PathVariable UUID id) {
        return service.findById(id);
    }

    @GetMapping
    public Flux<GameStateEntity> getAll() {
        return service.findAll();
    }
}
