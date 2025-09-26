package com.msnake.cbd.controller;

import com.msnake.cbd.dao.model.entity.SeasonEntity;
import com.msnake.cbd.mapper.entity.SeasonEntityMapperImpl;
import com.msnake.cbd.service.entity.SeasonService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Instant;
import java.util.UUID;

@DisplayName("Класс SeasonController")
@WebFluxTest(SeasonController.class)
@ContextConfiguration(classes = {SeasonController.class, SeasonEntityMapperImpl.class})
public class SeasonControllerTest {

    @Autowired
    private WebTestClient webTestClient;

    @MockitoBean
    private SeasonService service;

    private static final String ACCEPT_VALUE = "application/json";
    private static final String BASE_PATH = "/api/v1";

    @Nested
    @DisplayName("Создание информации о новом сезоне")
    class Create {

        @Test
        void testOk() {

            SeasonEntity requestDto = createTestRequestDto();

            SeasonEntity responseDto = createTestResponseDto();
            Mockito.when(service.create(Mockito.any())).thenReturn(Mono.just(responseDto));

            mockMvc().post().uri(requestUrl())
                    .bodyValue(requestDto)
                    .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                    .header(HttpHeaders.ACCEPT, ACCEPT_VALUE)
                    .exchange()
                    .expectStatus().isOk()
                    .expectBody()
                    .jsonPath("$.id").isNotEmpty();
        }

        public WebTestClient mockMvc() {
            return webTestClient;
        }

        public String requestUrl() {
            return BASE_PATH + "/season";
        }
    }

    @Nested
    @DisplayName("Обновление сезона (PUT)")
    class Update {

        private UUID id = UUID.randomUUID();

        @Test
        void testOk() {
            SeasonEntity requestDto = createTestRequestDto();
            SeasonEntity responseDto = createTestResponseDto();
            responseDto.setId(id);

            Mockito.when(service.update(Mockito.any())).thenReturn(Mono.just(responseDto));

            mockMvc().put().uri(requestUrl())
                    .bodyValue(requestDto)
                    .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                    .header(HttpHeaders.ACCEPT, ACCEPT_VALUE)
                    .exchange()
                    .expectStatus().isOk()
                    .expectBody()
                    .jsonPath("$.id").isEqualTo(id.toString());
        }

        public WebTestClient mockMvc() {
            return webTestClient;
        }

        public String requestUrl() {
            return BASE_PATH + "/season/" + id;
        }
    }

    @Nested
    @DisplayName("Получение сезона по ID")
    class GetById {

        private UUID id = UUID.randomUUID();

        @Test
        void testOk() {
            SeasonEntity responseDto = createTestResponseDto();
            responseDto.setId(id);

            Mockito.when(service.findById(id)).thenReturn(Mono.just(responseDto));

            mockMvc().get().uri(requestUrl())
                    .header(HttpHeaders.ACCEPT, ACCEPT_VALUE)
                    .exchange()
                    .expectStatus().isOk()
                    .expectBody()
                    .jsonPath("$.id").isEqualTo(id.toString());
        }

        public WebTestClient mockMvc() {
            return webTestClient;
        }

        public String requestUrl() {
            return BASE_PATH + "/season/" + id;
        }
    }

    @Nested
    @DisplayName("Получение всех активных сезонов")
    class GetAllActive {

        @Test
        void testOk() {
            SeasonEntity dto1 = createTestResponseDto();
            SeasonEntity dto2 = createTestResponseDto();
            Mockito.when(service.findAllActive()).thenReturn(Flux.just(dto1, dto2));

            mockMvc().get().uri(requestUrl())
                    .header(HttpHeaders.ACCEPT, ACCEPT_VALUE)
                    .exchange()
                    .expectStatus().isOk()
                    .expectBody()
                    .jsonPath("$.length()").isEqualTo(2);
        }

        public WebTestClient mockMvc() {
            return webTestClient;
        }

        public String requestUrl() {
            return BASE_PATH + "/season/active";
        }
    }


    private SeasonEntity createTestRequestDto() {
        return SeasonEntity.builder()
                .name("testName")
                .description("testDescription")
                .startTime(Instant.now())
                .endTime(Instant.now().plusSeconds(1000000))
                .active(true)
                .build();
    }

    private SeasonEntity createTestResponseDto() {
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
