package com.msnake.cbd.controller;

import com.msnake.cbd.dao.model.entity.PlayerInfoEntity;
import com.msnake.cbd.service.PlayerInfoService;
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
@RequestMapping("/api/v1/players/info")
@RequiredArgsConstructor
public class PlayerInfoController {

    private final PlayerInfoService service;

    @PostMapping
    public Mono<PlayerInfoEntity> create(@RequestBody PlayerInfoEntity dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public Mono<PlayerInfoEntity> update(@PathVariable UUID id, @RequestBody PlayerInfoEntity dto) {
        dto.setId(id);
        return service.update(dto);
    }

    @GetMapping("/{id}")
    public Mono<PlayerInfoEntity> getById(@PathVariable UUID id) {
        return service.findById(id);
    }

    @GetMapping
    public Flux<PlayerInfoEntity> getAll() {
        return service.findAll();
    }
}
