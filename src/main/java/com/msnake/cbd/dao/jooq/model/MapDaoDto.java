package com.msnake.cbd.dao.jooq.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class MapDaoDto extends BaseDaoDto {

    /**
     * Поле БД - name
     */
    private String name;
    /**
     * Поле БД - description
     */
    private String description;
    /**
     * Поле БД - season_id
     */
    private UUID seasonId;
    /**
     * Поле БД - areas_count
     */
    private Integer areasCount;
    /**
     * Поле БД - json_data
     */
    private String jsonData;
}
