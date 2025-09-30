package com.msnake.cbd.dao.model.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.Instant;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Table("seasons")
public class SeasonEntity extends BaseEntity {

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
     * Поле БД - start_balance
     */
    @Column("start_balance")
    private Long startBalance;
    /**
     * Поле БД - active
     */
    @Column("active")
    private Boolean active;
    /**
     * Поле БД - start_time
     */
    @Column("start_time")
    private Instant startTime;
    /**
     * Поле БД - end_time
     */
    @Column("end_time")
    private Instant endTime;
}
