package com.msnake.cbd.dao.model.entity;

import com.msnake.cbd.dao.model.json.game.state.GameStateData;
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
@Table("game_state")
public class GameStateEntity extends BaseEntity {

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
     * Поле БД - balance
     */
    @Column("balance")
    private Long balance;
    /**
     * Поле БД - json_data
     */
    @Column("json_data")
    private GameStateData jsonData;
}
