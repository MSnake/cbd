package com.msnake.cbd.service.entity;

import com.msnake.cbd.dao.model.entity.MapEntity;
import com.msnake.cbd.dao.repository.MapsR2dbcRepository;
import com.msnake.cbd.exception.NotFoundException;
import com.msnake.cbd.mapper.entity.MapEntityMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Slf4j
@Service
public class MapService extends BaseEntityService<MapEntity, UUID> {

    private final MapsR2dbcRepository repository;

    public MapService(MapsR2dbcRepository repository, MapEntityMapper entityMapper) {
        super(repository, entityMapper);
        this.repository = repository;
    }

    public Mono<MapEntity> getMapBySeason(UUID seasonId) {
        return Mono.deferContextual(Mono::just)
                .flatMap(ctx -> repository.findBySeasonId(seasonId))
                .switchIfEmpty(Mono.error(new NotFoundException("Not found map for seasonId = " + seasonId, "Карта с заданным идентификатором сезона не найдена")))
                .doOnSuccess(it -> log.debug("Успешное получение карты из БД по идентификатору сезона {}", seasonId))
                .doOnError(it -> log.debug("Произошла ошибка при поиске карты в БД по идентификатору сезона {}", seasonId, it));
    }
}
