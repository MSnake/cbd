package com.msnake.cbd.dao.model.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Table("players_info")
public class PlayerInfoEntity extends BaseEntity {

    /**
     * Поле БД - player_id
     */
    @Column("player_id")
    private String playerId;
    /**
     * Поле БД - first_name
     */
    @Column("first_name")
    private String firstName;
    /**
     * Поле БД - last_name
     */
    @Column("last_name")
    private String lastName;
    /**
     * Поле БД - middle_name
     */
    @Column("middle_name")
    private String middleName;
    /**
     * Поле БД - full_name
     */
    @Column("full_name")
    private String fullName;
    /**
     * Поле БД - nickname
     */
    @Column("nickname")
    private String nickname;
    /**
     * Поле БД - email
     */
    @Column("email")
    private String email;
}
