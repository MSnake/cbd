package com.msnake.cbd.dao.model.type;

import lombok.Getter;

@Getter
public enum NotificationResultStatusType {
    NOT_READY("Оповещение не готово"),
    WAITING_FOR("Ожидает оповещения"),
    NOTIFIED("Оповещен");

    private final String description;

    NotificationResultStatusType(String description) {
        this.description = description;
    }
}
