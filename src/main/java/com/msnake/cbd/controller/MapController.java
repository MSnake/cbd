package com.msnake.cbd.controller;

import com.msnake.cbd.dao.model.entity.GameStateEntity;
import com.msnake.cbd.dao.model.entity.MapEntity;
import com.msnake.cbd.service.GameStateService;
import com.msnake.cbd.service.MapService;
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
@RequestMapping("/api/v1/maps")
@RequiredArgsConstructor
public class MapController {

    private final MapService service;

    @PostMapping
    public Mono<MapEntity> create(@RequestBody MapEntity dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public Mono<MapEntity> update(@PathVariable UUID id, @RequestBody MapEntity dto) {
        dto.setId(id);
        return service.update(dto);
    }

    @GetMapping("/{id}")
    public Mono<MapEntity> getById(@PathVariable UUID id) {
        return service.findById(id);
    }

    @GetMapping
    public Flux<MapEntity> getAll() {
        return service.findAll();
    }
}
