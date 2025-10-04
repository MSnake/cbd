package com.msnake.cbd.dao.model.type;

import lombok.Getter;

@Getter
public enum ChangeDirectionType {
    INCREASED("Увеличение"),
    DECREASED("Снижение"),
    UNCHANGED("Без изменений"),
    UNKNOWN("Не известно");

    private final String description;

    ChangeDirectionType(String description) {
        this.description = description;
    }
}
