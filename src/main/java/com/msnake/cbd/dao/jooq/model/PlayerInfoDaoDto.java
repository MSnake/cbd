package com.msnake.cbd.dao.jooq.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class PlayerInfoDaoDto extends BaseDaoDto {

    /**
     * Поле БД - player_id
     */
    private String playerId;
    /**
     * Поле БД - first_name
     */
    private String firstName;
    /**
     * Поле БД - last_name
     */
    private String lastName;
    /**
     * Поле БД - middle_name
     */
    private String middleName;
    /**
     * Поле БД - full_name
     */
    private String fullName;
    /**
     * Поле БД - nickname
     */
    private String nickname;
    /**
     * Поле БД - email
     */
    private String email;
}
