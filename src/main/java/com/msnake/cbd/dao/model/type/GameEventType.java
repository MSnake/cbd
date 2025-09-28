package com.msnake.cbd.dao.model.type;

import com.msnake.cbd.dao.model.json.game.event.DefaultEventData;
import lombok.Getter;

import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

@Getter
public enum GameEventType {
    DEFAULT("Событие по-умолчанию. Для отладки и тестирования", DefaultEventData.class);

    private final String description;
    private final Class<?> jsonDataObjectClass;

    // Кэш для быстрого поиска
    private static final Map<String, GameEventType> LOOKUP = new ConcurrentHashMap<>();

    static {
        Arrays.stream(values()).forEach(type -> LOOKUP.put(type.name(), type));
    }

    GameEventType(String description, Class<?> jsonDataObjectClass) {
        this.description = description;
        this.jsonDataObjectClass = jsonDataObjectClass;
    }

    public static GameEventType fromString(String value) {
        return Objects.nonNull(value) ? LOOKUP.get(value.toUpperCase()) : null;
    }
}
