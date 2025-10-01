package com.msnake.cbd.model.response.game.process.map;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class GameStateMapInfoResponseDto {
    /**
     * Количество зон на карте(начинается с 1)
     */
    private Integer areasCount;
    /**
     * Информация об игровых пространствах
     */
    private List<GameStateMapSpaceInfoResponseDto> spaces;
}
