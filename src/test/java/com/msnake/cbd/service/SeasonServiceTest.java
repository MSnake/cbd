package com.msnake.cbd.service;

import com.msnake.cbd.dao.model.entity.SeasonEntity;
import com.msnake.cbd.dao.repository.SeasonR2dbcRepository;
import com.msnake.cbd.mapper.entity.SeasonEntityMapperImpl;
import com.msnake.cbd.service.entity.SeasonService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;
import org.springframework.transaction.reactive.TransactionalOperator;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.time.Instant;
import java.util.UUID;

@DisplayName("Класс SeasonService")
@SpringJUnitConfig(classes = {SeasonService.class, SeasonEntityMapperImpl.class})
public class SeasonServiceTest {

    @Autowired
    private SeasonService service;

    @MockitoBean
    private SeasonR2dbcRepository repository;
    @MockitoBean
    private TransactionalOperator tx;

    @BeforeEach
    void setup() {
        Mockito.when(tx.transactional(Mockito.any(Mono.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
        Mockito.when(tx.transactional(Mockito.any(Flux.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
    }

    @Test
    void testCreate() {
        SeasonEntity inputDto = createTestInputDto();
        SeasonEntity outputDto = createTestOutputDto();
        Mockito.when(repository.save(inputDto)).thenReturn(Mono.just(outputDto));

        Mono<SeasonEntity> result = service.create(inputDto);

        StepVerifier.create(result)
                .expectNext(outputDto)
                .verifyComplete();
    }

    @Test
    void testFindById() {
        SeasonEntity dto = createTestOutputDto();
        Mockito.when(repository.findById(dto.getId())).thenReturn(Mono.just(dto));

        Mono<SeasonEntity> result = service.findById(dto.getId());

        StepVerifier.create(result)
                .expectNext(dto)
                .verifyComplete();
    }

    @Test
    void testFindAll() {
        SeasonEntity dto = createTestOutputDto();
        Mockito.when(repository.findAll()).thenReturn(Flux.just(dto));

        Flux<SeasonEntity> result = service.findAll();

        StepVerifier.create(result)
                .expectNext(dto)
                .verifyComplete();
    }

    private SeasonEntity createTestInputDto() {
        return SeasonEntity.builder()
                .name("testName")
                .description("testDescription")
                .startTime(Instant.now())
                .active(true)
                .endTime(Instant.now().plusSeconds(1000000))
                .build();
    }

    private SeasonEntity createTestOutputDto() {
        return SeasonEntity.builder()
                .name("testName")
                .description("testDescription")
                .startTime(Instant.now())
                .endTime(Instant.now().plusSeconds(1000000))
                .active(true)
                .id(UUID.randomUUID())
                .createTime(Instant.now())
                .lastModifyTime(Instant.now())
                .createUser("createUser")
                .lastModifyUser("lastModifyUser")
                .build();
    }
}
