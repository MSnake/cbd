package com.msnake.cbd.service.dsl;

import com.msnake.cbd.dao.jooq.model.BaseDaoDto;
import com.msnake.cbd.dao.jooq.repository.dsl.BaseDSLRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Базовый сервис для работы с сущностями.
 *
 * @param <T>  DTO
 * @param <ID> тип первичного ключа
 */
public abstract class BaseDSLService<T extends BaseDaoDto, ID> {

    protected final BaseDSLRepository<?, T, ID> repository;

    public BaseDSLService(BaseDSLRepository<?, T, ID> repository) {
        this.repository = repository;
    }

    /**
     * Создание новой сущности
     */
    public Mono<T> create(T source) {
        return repository.create(source);
    }

    /**
     * Полное обновление сущности
     */
    public Mono<T> update(T source) {
        return repository.findById((ID) source.getId())
                .switchIfEmpty(Mono.error(new RuntimeException("Season not found with id: " + source.getId())))
                .flatMap(existingSeason -> repository.update(source));
    }

    /**
     * Получение сущности по ID
     */
    public Mono<T> getById(ID id) {
        return repository.findById(id);
    }

    /**
     * Получение всех сущности
     */
    public Flux<T> findAll() {
        return repository.findAll();
    }

    /**
     * Удаление сезона по ID
     */
    public Mono<Void> remove(ID id) {
        return repository.deleteById(id)
                .then();
    }

}
