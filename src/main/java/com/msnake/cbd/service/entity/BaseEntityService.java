package com.msnake.cbd.service.entity;

import com.msnake.cbd.dao.model.entity.BaseEntity;
import com.msnake.cbd.exception.BadRequestException;
import com.msnake.cbd.exception.NotFoundException;
import com.msnake.cbd.mapper.entity.BaseEntityMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Objects;

/**
 * Базовый сервис для работы с сущностями.
 *
 * @param <T>  DTO
 * @param <ID> тип первичного ключа
 */
@Slf4j
public abstract class BaseEntityService<T extends BaseEntity, ID> {

    protected final R2dbcRepository<T, ID> repository;
    protected final BaseEntityMapper<T> mapper;

    protected BaseEntityService(R2dbcRepository<T, ID> repository, BaseEntityMapper<T> mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    // CREATE с транзакцией
    @Transactional
    public Mono<T> create(T entity) {
        return repository.save(entity);
    }

    // UPDATE с транзакцией
    @Transactional
    public Mono<T> update(T entity) {
        if (Objects.isNull(entity.getId())) {
            return Mono.error(new BadRequestException("Entity id cannot be null", "Не задан идентификатор сущности"));
        }
        return findById((ID) entity.getId())
                .flatMap(foundedForUpdate -> {
                    mapper.updateEntity(entity, foundedForUpdate, null);
                    return repository.save(foundedForUpdate);
                })
                .doOnSuccess(saved -> log.debug("Успешное обновление сущности в БД с идентификатором: {}", entity.getId()));
    }

    // FIND BY ID
    public Mono<T> findById(ID id) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new NotFoundException(
                        "Entity not found with id: " + id,
                        "Не удалось найти сущность с заданным идентификатором"
                )))
                .doOnError(NotFoundException.class, error -> log.debug("Не удалось найти сущность с идентификатором: {}", id));
    }

    // FIND ALL
    public Flux<T> findAll() {
        return repository.findAll();
    }
}