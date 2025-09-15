package com.msnake.cbd.service;

import com.msnake.cbd.dao.model.entity.BaseEntity;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

/**
 * Базовый сервис для работы с сущностями.
 *
 * @param <T>  DTO
 * @param <ID> тип первичного ключа
 */
public abstract class BaseService<T extends BaseEntity, ID> {

    protected final R2dbcRepository<T, ID> repository;

    protected BaseService(R2dbcRepository<T, ID> repository) {
        this.repository = repository;
    }

    // CREATE с транзакцией
    @Transactional
    public Mono<T> create(T entity) {
        entity.setId(UUID.randomUUID());
        return repository.save(entity);
    }

    // UPDATE с транзакцией
    @Transactional
    public Mono<T> update(T entity) {
        return repository.save(entity);
    }

    // FIND BY ID
    public Mono<T> findById(ID id) {
        return repository.findById(id);
    }

    // FIND ALL
    public Flux<T> findAll() {
        return repository.findAll();
    }
}