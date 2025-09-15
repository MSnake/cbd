package com.msnake.cbd.controller;

import com.msnake.cbd.dao.model.entity.CbMeetingEntity;
import com.msnake.cbd.service.CbMeetingService;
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
@RequestMapping("/api/v1/cb/meetings")
@RequiredArgsConstructor
public class CbMeetingController {

    private final CbMeetingService service;

    @PostMapping
    public Mono<CbMeetingEntity> create(@RequestBody CbMeetingEntity dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public Mono<CbMeetingEntity> update(@PathVariable UUID id, @RequestBody CbMeetingEntity dto) {
        dto.setId(id);
        return service.update(dto);
    }

    @GetMapping("/{id}")
    public Mono<CbMeetingEntity> getById(@PathVariable UUID id) {
        return service.findById(id);
    }

    @GetMapping
    public Flux<CbMeetingEntity> getAll() {
        return service.findAll();
    }
}
