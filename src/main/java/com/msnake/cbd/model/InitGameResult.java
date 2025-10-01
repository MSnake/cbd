package com.msnake.cbd.model;

import com.msnake.cbd.dao.model.entity.GameStateEntity;
import com.msnake.cbd.dao.model.entity.GameUnitStateEntity;
import com.msnake.cbd.dao.model.entity.MapEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InitGameResult {
    private MapEntity mapEntity;
    private GameStateEntity gameStateEntity;
    private List<GameUnitStateEntity> gameUnitStateEntityList;
}
