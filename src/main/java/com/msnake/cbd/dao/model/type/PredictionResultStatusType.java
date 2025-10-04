package com.msnake.cbd.dao.model.type;

import lombok.Getter;

@Getter
public enum PredictionResultStatusType {
    FAILED("Ошибка предсказания"),
    RIGHT("Верный прогноз"),
    UNKNOWN("Не известно");

    private final String description;

    PredictionResultStatusType(String description) {
        this.description = description;
    }
}
