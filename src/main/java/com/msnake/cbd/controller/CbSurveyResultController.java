package com.msnake.cbd.controller;

import com.msnake.cbd.dao.model.entity.CbSurveyResultEntity;
import com.msnake.cbd.service.CbSurveyResultService;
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
@RequestMapping("/api/v1/cb/survey/results")
@RequiredArgsConstructor
public class CbSurveyResultController {

    private final CbSurveyResultService service;

    @PostMapping
    public Mono<CbSurveyResultEntity> create(@RequestBody CbSurveyResultEntity dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public Mono<CbSurveyResultEntity> update(@PathVariable UUID id, @RequestBody CbSurveyResultEntity dto) {
        dto.setId(id);
        return service.update(dto);
    }

    @GetMapping("/{id}")
    public Mono<CbSurveyResultEntity> getById(@PathVariable UUID id) {
        return service.findById(id);
    }

    @GetMapping
    public Flux<CbSurveyResultEntity> getAll() {
        return service.findAll();
    }
}
