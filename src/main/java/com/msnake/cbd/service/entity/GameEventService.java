package com.msnake.cbd.service.entity;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.msnake.cbd.dao.model.entity.GameEventEntity;
import com.msnake.cbd.dao.model.json.game.event.DefaultEventData;
import com.msnake.cbd.dao.model.type.GameEventType;
import com.msnake.cbd.dao.repository.GameEventR2dbcRepository;
import com.msnake.cbd.exception.BadRequestException;
import com.msnake.cbd.mapper.entity.GameEventEntityMapper;
import com.msnake.cbd.utils.JsonObjectDataUtils;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Service
public class GameEventService extends BaseEntityService<GameEventEntity, UUID> {

    private final ObjectMapper objectMapper;

    public GameEventService(GameEventR2dbcRepository repository, GameEventEntityMapper entityMapper, ObjectMapper objectMapper) {
        super(repository, entityMapper);
        this.objectMapper = objectMapper;
    }

    public Mono<DefaultEventData> getDefaultEventById(UUID id) {
        return getTypedEventData(id, GameEventType.DEFAULT);
    }

    @SuppressWarnings(value = "unchecked")
    public <T> Mono<T> getTypedEventData(UUID id, GameEventType expectedType) {
        Class<T> targetType = (Class<T>) expectedType.getJsonDataObjectClass();
        return Mono.deferContextual(Mono::just)
                .flatMap(ctx -> findById(id))
                .filter(entity -> expectedType.equals(entity.getEventType()))
                .switchIfEmpty(Mono.error(new BadRequestException(
                        "Game event with id = " + id + " have event type different from " + expectedType,
                        "Игровое событие с заданными идентификатором не соответствует выбранному типу поиска")))
                .mapNotNull(entity -> JsonObjectDataUtils.jsonNodeAsTargetObject(entity.getJsonData().getData(), targetType, objectMapper));
    }
}
