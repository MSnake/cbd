package com.msnake.cbd.dao.model.json.game.event;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class DefaultEventData {
    private String stringEventValue;
    private Integer integerEventValue;
    private Float floatEventValue;
    private Boolean isBooleanValue;
    private LocalDate dateEventValue;
    private Instant dateTimeEventValue;
    private List<String> arrayStringEventValue;
    private List<Integer> arrayIntegerEventValue;
    private List<Float> arrayFloatEventValue;
    private List<Boolean> arrayBooleanEventValue;
    private List<LocalDate> arrayDateEventValue;
    private List<Instant> arrayDateTimeEventValue;
    private DefaultEventObjectData objectEventValue;
    private List<DefaultEventObjectData> arrayOfObjectEventValue;
}
