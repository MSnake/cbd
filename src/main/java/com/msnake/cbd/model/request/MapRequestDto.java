package com.msnake.cbd.model.request;

import com.msnake.cbd.model.request.json.map.MapDataRequestDto;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
public class MapRequestDto implements RequestEntity {
    /**
     * Название карты
     */
    private String name;
    /**
     * Описание карты
     */
    private String description;
    /**
     * Идентификатор записи сезона
     */
    private UUID seasonId;
    /**
     * Количество зон на карте(начинается с 1)
     */
    private Integer areasCount;
    /**
     * Данные карты в json формате
     */
    private MapDataRequestDto jsonData;
}
