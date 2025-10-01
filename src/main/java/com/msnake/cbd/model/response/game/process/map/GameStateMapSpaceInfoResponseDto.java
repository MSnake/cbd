package com.msnake.cbd.model.response.game.process.map;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class GameStateMapSpaceInfoResponseDto {
    private Integer width;
    private Integer height;
    private Integer rank;
    private Integer stage;
    private Integer areaIndex;
    private Integer unitsCount;
    private Boolean ordering;
}
