package com.msnake.cbd.dao.model.json.game;


import lombok.Getter;

@Getter
public enum ActivityStatus {
    ACTIVE("Активно"),
    DISABLE("Не активно"),
    BLOCKED("Заблокировано");

    private final String description;

    ActivityStatus(String description) {
        this.description = description;
    }
}
