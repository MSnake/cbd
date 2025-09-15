package com.msnake.cbd.service.dsl;

import com.msnake.cbd.dao.jooq.model.SeasonsDaoDto;
import com.msnake.cbd.dao.jooq.repository.dsl.SeasonDSLRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.reactive.TransactionalOperator;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Service
public class TestDSLService extends BaseDSLService<SeasonsDaoDto, UUID> {

    private final SeasonDSLRepository repository;
    private final TransactionalOperator transactionalOperator;

    public TestDSLService(SeasonDSLRepository repository, TransactionalOperator transactionalOperator) {
        super(repository);
        this.repository = repository;
        this.transactionalOperator = transactionalOperator;
    }

    public Mono<SeasonsDaoDto> createTheSame(SeasonsDaoDto entity) {
        return Mono.deferContextual(Mono::just)
                .flatMap(ctx -> {
                    entity.setId(UUID.randomUUID());
                    entity.setCreateTime(null);
                    return repository.create(entity);
                })
                .doOnNext(data-> data.getCreateUser().length());
    }

    public Mono<SeasonsDaoDto> createTheSameTx(SeasonsDaoDto entity) {
        entity.setName("22222");
        return Mono.deferContextual(Mono::just)
                .flatMap(ctx -> repository.create(entity));
    }
}
