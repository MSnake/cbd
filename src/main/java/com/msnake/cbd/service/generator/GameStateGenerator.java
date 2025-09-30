package com.msnake.cbd.service.generator;

import com.msnake.cbd.dao.model.entity.GameStateEntity;
import com.msnake.cbd.dao.model.entity.GameUnitEntity;
import com.msnake.cbd.dao.model.entity.MapEntity;
import com.msnake.cbd.dao.model.entity.SeasonEntity;
import com.msnake.cbd.dao.model.json.game.ActivityStatus;
import com.msnake.cbd.dao.model.json.game.state.GameStateData;
import com.msnake.cbd.dao.model.json.game.state.GameStateDepartmentInfo;
import com.msnake.cbd.dao.model.json.game.state.GameStateSpaceInfo;
import com.msnake.cbd.dao.model.json.map.MapData;
import com.msnake.cbd.dao.model.json.map.MapSpaceInfo;
import com.msnake.cbd.model.GameUnitStackMulti;
import com.msnake.cbd.model.UniqueRandomIntStack;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.stream.Collectors;


/**
 * Генератор игрового состояния
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class GameStateGenerator {

    /**
     * Формирование сущности объекта игрового состояния типа {@link com.msnake.cbd.dao.model.entity.GameStateEntity}
     *
     * @param playerId     идентификатор игрока
     * @param seasonEntity объект с информацией о сезоне типа {@link com.msnake.cbd.dao.model.entity.SeasonEntity}
     * @param mapEntity    объект с информацией о карте типа {@link com.msnake.cbd.dao.model.entity.MapEntity}
     * @param gameUnits    список объектов игровых единиц типа {@link com.msnake.cbd.dao.model.entity.GameUnitEntity}
     * @return сущность объекта игрового состояния типа {@link com.msnake.cbd.dao.model.entity.GameStateEntity}
     */
    public GameStateEntity generate(String playerId, SeasonEntity seasonEntity, MapEntity mapEntity, List<GameUnitEntity> gameUnits) {
        GameStateEntity result = new GameStateEntity();
        result.setPlayerId(playerId);
        result.setSeasonId(seasonEntity.getId());
        result.setBalance(seasonEntity.getStartBalance());
        result.setJsonData(generateGameStateData(mapEntity.getJsonData(), gameUnits));
        return result;
    }

    /**
     * Формирование объекта игрового состояния типа {@link com.msnake.cbd.dao.model.json.game.state.GameStateData}
     *
     * @param mapData   объект с информацией о карте типа {@link com.msnake.cbd.dao.model.json.map.MapData}
     * @param gameUnits список объектов игровых единиц типа {@link com.msnake.cbd.dao.model.entity.GameUnitEntity}
     * @return объект игрового состояния типа {@link com.msnake.cbd.dao.model.json.game.state.GameStateData}
     */
    private GameStateData generateGameStateData(MapData mapData, List<GameUnitEntity> gameUnits) {
        GameStateData result = new GameStateData();
        // Ключ - значение поля rank, значение - список MapSpaceInfo у которых rank = значению ключа
        Map<Integer, List<MapSpaceInfo>> groupedByRankSpaces = convertSpacesToSortingGroup(mapData.getSpaces());
        // Ключ - значение поля rank, значение - список GameUnitEntity у которых rank = значению ключа
        Map<Integer, List<GameUnitEntity>> groupedByRankGameUnits = convertGameUnitsToSortingGroup(gameUnits);
        // Проходим по пространствам и формируем информацию о game state(по пространственно)
        List<GameStateSpaceInfo> gameStateSpaces = groupedByRankSpaces.keySet().stream()
                .map(rank -> createGameStateSpacesInfoWithSameRank(groupedByRankSpaces.get(rank), groupedByRankGameUnits.get(rank)))
                .flatMap(List::stream)
                .sorted(Comparator.comparing(GameStateSpaceInfo::getStage))
                .toList();
        result.setSpaces(gameStateSpaces);
        return result;
    }

    /**
     * Конвертер из списка в структуру ключ-значение, где
     * ключ - значение поля rank,
     * значение - список объектов карт пространств типа {@link com.msnake.cbd.dao.model.json.map.MapSpaceInfo}, у которых поле rank равно значению ключа rank.
     * Ключи выходной структуры данных отсортированы по значению rank от меньшего к большему
     * Содержимое списка значения так же отсортировано по полю stage от меньшего к большему
     *
     * @param spaces список объектов карт пространств типа {@link com.msnake.cbd.dao.model.json.map.MapSpaceInfo}
     * @return структура ключ-значение, где ключ - значение поля rank, значением является список объектов карт пространств типа {@link com.msnake.cbd.dao.model.json.map.MapSpaceInfo}
     */
    private Map<Integer, List<MapSpaceInfo>> convertSpacesToSortingGroup(List<MapSpaceInfo> spaces) {
        return spaces.stream()
                .collect(Collectors.groupingBy(
                        MapSpaceInfo::getRank,
                        TreeMap::new, // ключи сортируются по возрастанию rank
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list -> {
                                    list.sort(Comparator.comparing(MapSpaceInfo::getStage));
                                    return list;
                                }
                        )
                ));
    }

    /**
     * Конвертер из списка в структуру ключ-значение, где
     * ключ - значение поля rank
     * значение - список объектов игровых единиц типа {@link com.msnake.cbd.dao.model.entity.GameUnitEntity}, у которых поле rank равно значению ключа rank.
     * Ключи выходной структуры данных отсортированы по значению rank от меньшего к большему
     * Содержимое списка значения так же отсортировано по полю lineOrdering от меньшего к большему
     *
     * @param gameUnits список объектов игровых единиц типа {@link com.msnake.cbd.dao.model.entity.GameUnitEntity}
     * @return структура ключ-значение, где ключ - значение поля rank, значением является список объектов игровых единиц типа {@link com.msnake.cbd.dao.model.entity.GameUnitEntity}
     */
    private Map<Integer, List<GameUnitEntity>> convertGameUnitsToSortingGroup(List<GameUnitEntity> gameUnits) {
        return gameUnits.stream()
                .collect(Collectors.groupingBy(
                        GameUnitEntity::getRank,
                        TreeMap::new, // ключи сортируются по возрастанию rank
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list -> {
                                    list.sort(Comparator.comparing(GameUnitEntity::getLineOrdering));
                                    return list;
                                }
                        )
                ));
    }

    /**
     * Формирование списка объектов игрового состояния с информацией о пространствах типа {@link com.msnake.cbd.dao.model.json.game.state.GameStateSpaceInfo}
     *
     * @param spaces    список объектов карт пространств типа {@link com.msnake.cbd.dao.model.json.map.MapSpaceInfo} с одним и тем же значением поля rank
     * @param gameUnits список объектов игровых единиц типа {@link com.msnake.cbd.dao.model.entity.GameUnitEntity} с одним и тем же значением поля rank
     * @return список объектов игрового состояния с информацией о пространствах типа {@link com.msnake.cbd.dao.model.json.game.state.GameStateSpaceInfo}
     */
    private List<GameStateSpaceInfo> createGameStateSpacesInfoWithSameRank(List<MapSpaceInfo> spaces, List<GameUnitEntity> gameUnits) {
        GameUnitStackMulti gameUnitStackMulti = new GameUnitStackMulti(gameUnits);
        return spaces.stream()
                .map(space -> createGameStateSpaceInfo(space, gameUnitStackMulti))
                .toList();
    }

    /**
     * Создание объекта игрового состояния с информацией о пространстве типа {@link com.msnake.cbd.dao.model.json.game.state.GameStateSpaceInfo} на основе карты пространства и доступных игровых единицах
     *
     * @param mapSpaceInfo       объекта с информацией о карте пространства типа {@link com.msnake.cbd.dao.model.json.map.MapSpaceInfo}
     * @param gameUnitStackMulti объект с информацией о доступных игровых единицах типа {@link com.msnake.cbd.model.GameUnitStackMulti}
     * @return объект игрового состояния с информацией о пространстве типа {@link com.msnake.cbd.dao.model.json.game.state.GameStateSpaceInfo}
     */
    private GameStateSpaceInfo createGameStateSpaceInfo(MapSpaceInfo mapSpaceInfo, GameUnitStackMulti gameUnitStackMulti) {
        GameStateSpaceInfo result = new GameStateSpaceInfo();
        result.setAreaIndex(mapSpaceInfo.getAreaIndex());
        result.setRank(mapSpaceInfo.getRank());
        result.setStage(mapSpaceInfo.getStage());
        List<GameStateDepartmentInfo> departments = new ArrayList<>();
        boolean ordering = Objects.nonNull(mapSpaceInfo.getOrdering()) ? mapSpaceInfo.getOrdering() : true;
        int maxInt = mapSpaceInfo.getUnitsCount() <= gameUnitStackMulti.size() ? mapSpaceInfo.getUnitsCount() : gameUnitStackMulti.size();
        UniqueRandomIntStack positionStack = new UniqueRandomIntStack(1, maxInt);
        for (int i = 0; i < maxInt; i++) {
            GameStateDepartmentInfo department = ordering
                    ? createGameStateDepartmentInfo(gameUnitStackMulti.pop(), i + 1)
                    : createGameStateDepartmentInfo(gameUnitStackMulti.pop(i + 1), positionStack.pop());

            if (Objects.nonNull(department)) {
                departments.add(department);
            }
        }
        result.setDepartments(departments);
        return result;
    }

    /**
     * Создание объекта игрового состояния с информацией об отделе типа {@link com.msnake.cbd.dao.model.json.game.state.GameStateDepartmentInfo} на основе игровой единицы
     *
     * @param gameUnit   объект с информацией об игровой единице типа {@link com.msnake.cbd.dao.model.entity.GameUnitEntity}
     * @param positionId позиция на игровой карте
     * @return объект игрового состояния с информацией об отделе типа {@link com.msnake.cbd.dao.model.json.game.state.GameStateDepartmentInfo}
     */
    private GameStateDepartmentInfo createGameStateDepartmentInfo(GameUnitEntity gameUnit, Integer positionId) {
        if (Objects.isNull(gameUnit)) {
            return null;
        }

        GameStateDepartmentInfo result = new GameStateDepartmentInfo();
        result.setStatus(ActivityStatus.DISABLE);
        result.setUnitId(gameUnit.getId());
        result.setUnitCode(gameUnit.getCode());
        result.setPositionId(positionId);
        return result;
    }
}
