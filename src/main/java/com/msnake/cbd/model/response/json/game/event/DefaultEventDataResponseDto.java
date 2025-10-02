package com.msnake.cbd.model.response.json.game.event;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Schema(description = "Информация о демонстративном игровом событии")
public class DefaultEventDataResponseDto {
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
    private DefaultEventObjectDataResponseDto objectEventValue;
    private List<DefaultEventObjectDataResponseDto> arrayOfObjectEventValue;
}
