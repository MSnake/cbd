package com.msnake.cbd.controller;

import com.msnake.cbd.dao.model.entity.GameUnitStateEntity;
import com.msnake.cbd.service.GameUnitStateService;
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
@RequestMapping("/api/v1/game/unit/state")
@RequiredArgsConstructor
public class GameUnitStateController {

    private final GameUnitStateService service;

    @PostMapping
    public Mono<GameUnitStateEntity> create(@RequestBody GameUnitStateEntity dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public Mono<GameUnitStateEntity> update(@PathVariable UUID id, @RequestBody GameUnitStateEntity dto) {
        dto.setId(id);
        return service.update(dto);
    }

    @GetMapping("/{id}")
    public Mono<GameUnitStateEntity> getById(@PathVariable UUID id) {
        return service.findById(id);
    }

    @GetMapping
    public Flux<GameUnitStateEntity> getAll() {
        return service.findAll();
    }
}
