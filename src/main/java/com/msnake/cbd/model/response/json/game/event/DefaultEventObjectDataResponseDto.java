package com.msnake.cbd.model.response.json.game.event;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class DefaultEventObjectDataResponseDto {
    private String innerStringEventValue;
    private Integer innerIntegerEventValue;
    private Float innerFloatEventValue;
    private Boolean innerIsBooleanValue;
    private LocalDate innerDateEventValue;
    private Instant innerDateTimeEventValue;
    private List<String> innerArrayStringEventValue;
    private List<Integer> innerArrayIntegerEventValue;
    private List<Float> innerArrayFloatEventValue;
    private List<Boolean> innerArrayBooleanEventValue;
    private List<LocalDate> innerArrayDateEventValue;
    private List<Instant> innerArrayDateTimeEventValue;
}
