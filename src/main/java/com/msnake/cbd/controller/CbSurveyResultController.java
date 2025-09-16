package com.msnake.cbd.controller;

import com.msnake.cbd.mapper.CbSurveyResultMapper;
import com.msnake.cbd.model.request.CbSurveyResultRequestDto;
import com.msnake.cbd.model.response.CbSurveyResultResponseDto;
import com.msnake.cbd.service.CbSurveyResultService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/cb/survey/results")
@RequiredArgsConstructor
public class CbSurveyResultController {

    private final CbSurveyResultService service;
    private final CbSurveyResultMapper mapper;

    @PostMapping
    public Mono<CbSurveyResultResponseDto> create(@RequestBody CbSurveyResultRequestDto requestDto) {
        return Mono.deferContextual(Mono::just)
                .map(ctx -> mapper.requestDtoToEntity(requestDto))
                .flatMap(service::create)
                .map(mapper::entityToResponseDto);
    }

    @PutMapping("/{id}")
    public Mono<CbSurveyResultResponseDto> update(@PathVariable UUID id, @RequestBody CbSurveyResultRequestDto requestDto) {
        return Mono.deferContextual(Mono::just)
                .map(ctx -> mapper.requestDtoToEntity(requestDto, id))
                .flatMap(service::update)
                .map(mapper::entityToResponseDto);
    }

    @GetMapping("/{id}")
    public Mono<CbSurveyResultResponseDto> getById(@PathVariable UUID id) {
        return Mono.deferContextual(Mono::just)
                .flatMap(ctx -> service.findById(id))
                .map(mapper::entityToResponseDto);
    }
}
