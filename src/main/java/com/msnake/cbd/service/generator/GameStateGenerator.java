package com.msnake.cbd.service.generator;

import com.msnake.cbd.dao.model.entity.GameStateEntity;
import com.msnake.cbd.dao.model.entity.MapEntity;
import com.msnake.cbd.dao.model.json.game.state.GameStateData;
import com.msnake.cbd.dao.model.json.map.MapData;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class GameStateGenerator {

    private static final Long START_BALANCE = 200000L;

    public GameStateEntity generate(String playerId, UUID seasonId, MapEntity mapEntity) {
        GameStateEntity result = new GameStateEntity();
        result.setPlayerId(playerId);
        result.setSeasonId(seasonId);
        // Подумать где хранить стартовый баланс в сезоне, карте(в json или в поле бд)? пока задается статик полем
        result.setBalance(START_BALANCE);
        //result.setJsonData(generateGameStateData(mapEntity.getJsonData()));
        return result;
    }

    private GameStateData generateGameStateData(MapData mapData) {
        GameStateData result = new GameStateData();
        // TODO Доделать генерацию позже
        return result;
    }
}
