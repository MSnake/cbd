package com.msnake.cbd.model.request;

import com.msnake.cbd.model.request.json.map.MapDataRequestDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Schema(description = "Информация о карте сезона")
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
