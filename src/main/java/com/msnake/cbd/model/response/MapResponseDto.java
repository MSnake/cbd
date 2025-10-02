package com.msnake.cbd.model.response;

import com.msnake.cbd.model.response.json.map.MapDataResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Информация о карте сезона")
public class MapResponseDto implements ResponseEntity {
    /**
     * Идентификатор записи
     */
    private UUID id;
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
    private MapDataResponseDto jsonData;
    /**
     * Дата/Время создания записи в UTC
     */
    private Instant createTime;
    /**
     * Идентификатор пользователя, который создал запись
     */
    private String createUser;
    /**
     * Дата/Время последнего изменения записи в UTC
     */
    private Instant lastModifyTime;
    /**
     * Идентификатор пользователя, осуществившего последнее изменение записи
     */
    private String lastModifyUser;
}
