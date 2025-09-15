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
public class GameStateDaoDto extends BaseDaoDto {

    /**
     * Поле БД - player_id
     */
    private String playerId;
    /**
     * Поле БД - season_id
     */
    private UUID seasonId;
    /**
     * Поле БД - balance
     */
    private Long balance;
    /**
     * Поле БД - json_data
     */
    private String jsonData;
}
