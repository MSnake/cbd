package com.msnake.cbd.dao.model.entity;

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
@Table("game_units")
public class GameUnitEntity extends BaseEntity {

    /**
     * Поле БД - code
     */
    @Column("code")
    private String code;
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
     * Поле БД - info_text
     */
    @Column("info_text")
    private String infoText;
    /**
     * Поле БД - season_id
     */
    @Column("season_id")
    private UUID seasonId;
    /**
     * Поле БД - placement_area
     */
    @Column("placement_area")
    private Integer placementArea;
    /**
     * Поле БД - rank
     */
    @Column("rank")
    private Integer rank;
    /**
     * Поле БД - line_ordering
     */
    @Column("line_ordering")
    private Integer lineOrdering;
    /**
     * Поле БД - base_cost
     */
    @Column("base_cost")
    private Long baseCost;
    /**
     * Поле БД - upgrade_cost_rate
     */
    @Column("upgrade_cost_rate")
    private Integer upgradeCostRate;
    /**
     * Поле БД - base_upgrade_cool_down
     */
    @Column("base_upgrade_cool_down")
    private Integer baseUpgradeCoolDown;
    /**
     * Поле БД - upgrade_cool_down_rate
     */
    @Column("upgrade_cool_down_rate")
    private Integer upgradeCoolDownRate;
    /**
     * Поле БД - base_income
     */
    @Column("base_income")
    private Long baseIncome;
    /**
     * Поле БД - income_rate
     */
    @Column("income_rate")
    private Integer incomeRate;
    /**
     * Поле БД - base_income_cool_down
     */
    @Column("base_income_cool_down")
    private Integer baseIncomeCoolDown;
    /**
     * Поле БД - income_cool_down_rate
     */
    @Column("income_cool_down_rate")
    private Integer incomeCoolDownRate;
}
