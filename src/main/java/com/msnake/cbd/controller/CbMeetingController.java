package com.msnake.cbd.controller;

import com.msnake.cbd.mapper.entity.CbMeetingEntityMapper;
import com.msnake.cbd.model.request.CbMeetingRequestDto;
import com.msnake.cbd.model.response.CbMeetingResponseDto;
import com.msnake.cbd.service.entity.CbMeetingService;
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
@RequestMapping("/api/v1/cb/meeting")
@RequiredArgsConstructor
public class CbMeetingController {

    private final CbMeetingService service;
    private final CbMeetingEntityMapper mapper;

    @PostMapping
    public Mono<CbMeetingResponseDto> create(@RequestBody CbMeetingRequestDto requestDto) {
        return Mono.deferContextual(Mono::just)
                .map(ctx -> mapper.requestDtoToEntity(requestDto))
                .flatMap(service::create)
                .map(mapper::entityToResponseDto);
    }

    @PutMapping("/{id}")
    public Mono<CbMeetingResponseDto> update(@PathVariable UUID id, @RequestBody CbMeetingRequestDto requestDto) {
        return Mono.deferContextual(Mono::just)
                .map(ctx -> mapper.requestDtoToEntity(requestDto, id))
                .flatMap(service::update)
                .map(mapper::entityToResponseDto);
    }

    @GetMapping("/{id}")
    public Mono<CbMeetingResponseDto> getById(@PathVariable UUID id) {
        return Mono.deferContextual(Mono::just)
                .flatMap(ctx -> service.findById(id))
                .map(mapper::entityToResponseDto);
    }
}
