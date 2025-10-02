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
@Schema(description = "Информация о дополнительном параметре демонстративного игрового события")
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
