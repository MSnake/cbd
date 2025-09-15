package com.msnake.cbd.dao.jooq.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public abstract class BaseDaoDto {

    /**
     * Поле БД - id
     */
    private UUID id;
    /**
     * Поле БД - create_time
     */
    private Instant createTime;
    /**
     * Поле БД - create_user
     */
    private String createUser;
    /**
     * Поле БД - last_modify_time
     */
    private Instant lastModifyTime;
    /**
     * Поле БД - last_modify_user
     */
    private String lastModifyUser;
}
