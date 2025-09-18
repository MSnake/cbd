package com.msnake.cbd.dao.model.entity;

import com.msnake.cbd.dao.model.type.ActivationStatusType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Table("game_units_state")
public class GameUnitStateEntity extends BaseEntity {

    /**
     * Поле БД - player_id
     */
    @Column("player_id")
    private String playerId;
    /**
     * Поле БД - season_id
     */
    @Column("season_id")
    private UUID seasonId;
    /**
     * Поле БД - game_unit_id
     */
    @Column("game_unit_id")
    private UUID gameUnitId;
    /**
     * Поле БД - level
     */
    @Column("level")
    private Integer level;
    /**
     * Поле БД - amount
     */
    @Column("amount")
    private Long amount;
    /**
     * Поле БД - earning
     */
    @Column("earning")
    private Long earning;
    /**
     * Поле БД - earning_cool_down
     */
    @Column("earning_cool_down")
    private Integer earningCoolDown;
    /**
     * Поле БД - earning_time
     */
    @Column("earning_time")
    private Instant earningTime;
    /**
     * Поле БД - level_up_cost
     */
    @Column("level_up_cost")
    private Long levelUpCost;
    /**
     * Поле БД - level_up_cool_down
     */
    @Column("level_up_cool_down")
    private Integer levelUpCoolDown;
    /**
     * Поле БД - level_up_time
     */
    @Column("level_up_time")
    private Instant levelUpTime;
    /**
     * Поле БД - status
     */
    @Column("status")
    private ActivationStatusType status;
}
