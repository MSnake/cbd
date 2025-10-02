package com.msnake.cbd.model.response.json.map;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Schema(description = "Информация об игровых пространствах карты")
public class MapSpaceInfoResponseDto {
    private Integer width;
    private Integer height;
    private Integer rank;
    private Integer stage;
    private Integer areaIndex;
    private Integer unitsCount;
    private Boolean ordering;
}
