package com.msnake.cbd.controller;

import com.msnake.cbd.dao.model.entity.GameUnitEntity;
import com.msnake.cbd.service.GameUnitService;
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

    @PostMapping
    public Mono<GameUnitEntity> create(@RequestBody GameUnitEntity dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public Mono<GameUnitEntity> update(@PathVariable UUID id, @RequestBody GameUnitEntity dto) {
        dto.setId(id);
        return service.update(dto);
    }

    @GetMapping("/{id}")
    public Mono<GameUnitEntity> getById(@PathVariable UUID id) {
        return service.findById(id);
    }

    @GetMapping
    public Flux<GameUnitEntity> getAll() {
        return service.findAll();
    }
}
