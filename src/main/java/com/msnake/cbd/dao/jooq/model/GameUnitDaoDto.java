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
public class GameUnitDaoDto extends BaseDaoDto {

    /**
     * Поле БД - name
     */
    private String name;
    /**
     * Поле БД - description
     */
    private String description;
    /**
     * Поле БД - season_id
     */
    private UUID seasonId;
    /**
     * Поле БД - placement_area
     */
    private Integer placementArea;
    /**
     * Поле БД - rank
     */
    private Integer rank;
    /**
     * Поле БД - line_ordering
     */
    private Integer lineOrdering;
    /**
     * Поле БД - base_cost
     */
    private Long baseCost;
    /**
     * Поле БД - upgrade_cost_rate
     */
    private Integer upgradeCostRate;
    /**
     * Поле БД - base_upgrade_cool_down
     */
    private Integer baseUpgradeCoolDown;
    /**
     * Поле БД - upgrade_cool_down_rate
     */
    private Integer upgradeCoolDownRate;
    /**
     * Поле БД - base_income
     */
    private Long baseIncome;
    /**
     * Поле БД - income_rate
     */
    private Integer incomeRate;
    /**
     * Поле БД - base_income_cool_down
     */
    private Integer baseIncomeCoolDown;
    /**
     * Поле БД - income_cool_down_rate
     */
    private Integer incomeCoolDownRate;
}
