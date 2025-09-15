package com.msnake.cbd.service.dsl;

import com.msnake.cbd.dao.jooq.model.SeasonsDaoDto;
import com.msnake.cbd.dao.jooq.repository.dsl.SeasonDSLRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.reactive.TransactionalOperator;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Service
public class SeasonDSLService extends BaseDSLService<SeasonsDaoDto, UUID> {

    private final SeasonDSLRepository repository;
    private final TransactionalOperator transactionalOperator;
    private final TestDSLService testDSLService;

    public SeasonDSLService(SeasonDSLRepository repository, TransactionalOperator transactionalOperator, TestDSLService testDSLService) {
        super(repository);
        this.repository = repository;
        this.transactionalOperator = transactionalOperator;
        this.testDSLService = testDSLService;
    }

    public Mono<SeasonsDaoDto> createWithRollBack(SeasonsDaoDto entity) {
        return transactionalOperator.execute(status -> {
            return create(entity)
                    .flatMap(testDSLService::createTheSameTx);
            //.doOnNext(data-> data.getCreateUser().length())
//                .flatMap(data -> {
//                    if (data.getCreateUser() == null) {
//                        return Mono.error(new RuntimeException("CreateUser cannot be null"));
//                    }
//                    return Mono.just(data);
//                })
        }).next();
    }

    /**
     * Получение всех активных сезонов
     */
    public Flux<SeasonsDaoDto> getActiveSeasons() {
        return repository.findByActive(true);
    }

    /**
     * Поиск сезонов по имени
     */
    public Flux<SeasonsDaoDto> getSeasonsByName(String name) {
        return repository.findByName(name);
    }

    /**
     * Поиск сезонов по части имени (case insensitive)
     */
    public Flux<SeasonsDaoDto> searchSeasonsByName(String name) {
        return repository.findByNameContaining(name);
    }
}
