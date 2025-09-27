package com.msnake.cbd.service.entity;

import com.msnake.cbd.dao.model.entity.GameUnitEntity;
import com.msnake.cbd.dao.repository.GameUnitR2dbcRepository;
import com.msnake.cbd.exception.NotFoundException;
import com.msnake.cbd.mapper.entity.GameUnitEntityMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Slf4j
@Service
public class GameUnitService extends BaseEntityService<GameUnitEntity, UUID> {

    private final GameUnitR2dbcRepository repository;

    public GameUnitService(GameUnitR2dbcRepository repository, GameUnitEntityMapper entityMapper) {
        super(repository, entityMapper);
        this.repository = repository;
    }

    public Mono<GameUnitEntity> getGameUnitBySeason(UUID id, UUID seasonId) {
        return Mono.deferContextual(Mono::just)
                .flatMap(ctx -> repository.findByIdAndSeasonId(id, seasonId))
                .switchIfEmpty(Mono.error(new NotFoundException("Not found game unit with id = " + id + " and seasonId = " + seasonId,
                        "Игровая единица с заданным идентификатором игровой единицы и идентификатором сезона не найдена")))
                .doOnSuccess(it -> log.debug("Успешное получение игровой единицы из БД по идентификатору {} и идентификатору сезона {}", id, seasonId))
                .doOnError(it -> log.debug("Произошла ошибка при поиске игровой единицы в БД по идентификатору {} и идентификатору сезона {}", id, seasonId, it));
    }

    public Flux<GameUnitEntity> findBySeasonId(UUID seasonId) {
        return Mono.deferContextual(Mono::just)
                .flatMapMany(ctx -> repository.findBySeasonId(seasonId))
                .doOnNext(it -> log.debug("Получена игровая единица c идентификатором {} из БД по идентификатору сезона {}", it.getId(), seasonId))
                .doOnComplete(() -> log.debug("Завершено получение игровых единиц по сезону {}", seasonId))
                .doOnError(it -> log.debug("Произошла ошибка при поиске игровых единиц в БД по идентификатору сезона {}", seasonId, it));
    }
}
