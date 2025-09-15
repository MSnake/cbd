package com.msnake.cbd.controller;

import com.msnake.cbd.dao.model.entity.SeasonEntity;
import com.msnake.cbd.service.SeasonService;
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
@RequestMapping("/api/v1/seasons")
@RequiredArgsConstructor
public class SeasonController {

    private final SeasonService service;

    @PostMapping
    public Mono<SeasonEntity> create(@RequestBody SeasonEntity dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public Mono<SeasonEntity> update(@PathVariable UUID id, @RequestBody SeasonEntity dto) {
        dto.setId(id);
        return service.update(dto);
    }

    @GetMapping("/{id}")
    public Mono<SeasonEntity> getById(@PathVariable UUID id) {
        return service.findById(id);
    }

    @GetMapping
    public Flux<SeasonEntity> getAll() {
        return service.findAll();
    }
}
