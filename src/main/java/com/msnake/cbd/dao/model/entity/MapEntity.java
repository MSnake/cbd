package com.msnake.cbd.dao.model.entity;

import com.msnake.cbd.dao.model.json.map.MapData;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.util.UUID;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Table("player_info")
public class MapEntity extends BaseEntity {

    /**
     * Поле БД - name
     */
    @Column("name")
    private String name;
    /**
     * Поле БД - description
     */
    @Column("description")
    private String description;
    /**
     * Поле БД - season_id
     */
    @Column("season_id")
    private UUID seasonId;
    /**
     * Поле БД - areas_count
     */
    @Column("areas_count")
    private Integer areasCount;
    /**
     * Поле БД - json_data
     */
    @Column("json_data")
    private MapData jsonData;
}
