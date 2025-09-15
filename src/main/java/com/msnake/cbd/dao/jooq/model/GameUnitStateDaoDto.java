package com.msnake.cbd.dao.jooq.model;

import com.msnake.cbd.dao.model.type.ActivationStatusTypeDao;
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
public class GameUnitStateDaoDto extends BaseDaoDto {

    /**
     * Поле БД - player_id
     */
    private String playerId;
    /**
     * Поле БД - season_id
     */
    private UUID seasonId;
    /**
     * Поле БД - game_unit_id
     */
    private UUID gameUnitId;
    /**
     * Поле БД - level
     */
    private Integer level;
    /**
     * Поле БД - amount
     */
    private Long amount;
    /**
     * Поле БД - earning
     */
    private Long earning;
    /**
     * Поле БД - level_up_time
     */
    private Instant levelUpTime;
    /**
     * Поле БД - status
     */
    private ActivationStatusTypeDao status;
}
