package com.msnake.cbd.dao.jooq.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.Instant;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class SeasonsDaoDto extends BaseDaoDto {

    /**
     * Поле БД - name
     */
    private String name;
    /**
     * Поле БД - description
     */
    private String description;
    /**
     * Поле БД - active
     */
    private Boolean active;
    /**
     * Поле БД - start_time
     */
    private Instant startTime;
    /**
     * Поле БД - end_time
     */
    private Instant endTime;
}
