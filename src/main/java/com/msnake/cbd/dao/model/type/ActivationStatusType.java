package com.msnake.cbd.dao.model.type;

import lombok.Getter;

@Getter
public enum ActivationStatusType {
    ACTIVE("Активно/доступно"),
    DISABLE("Не активно/не доступно"),
    BLOCKED("Заблокировано");

    private final String description;

    ActivationStatusType(String description) {
        this.description = description;
    }
}
