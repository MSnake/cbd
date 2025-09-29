package com.msnake.cbd.service.generator;

import com.msnake.cbd.dao.model.entity.GameStateEntity;
import com.msnake.cbd.dao.model.entity.GameUnitEntity;
import com.msnake.cbd.dao.model.entity.MapEntity;
import com.msnake.cbd.dao.model.json.game.ActivityStatus;
import com.msnake.cbd.dao.model.json.game.state.GameStateData;
import com.msnake.cbd.dao.model.json.game.state.GameStateDepartmentInfo;
import com.msnake.cbd.dao.model.json.game.state.GameStateFloorInfo;
import com.msnake.cbd.dao.model.json.map.MapData;
import com.msnake.cbd.dao.model.json.map.MapFloorInfo;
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
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Component
@RequiredArgsConstructor
public class GameStateGenerator {

    private static final Long START_BALANCE = 200000L;

    /**
     * Формирование сущности объекта игрового состояния типа GameStateEntity
     *
     * @param playerId  идентификатор игрока
     * @param seasonId  идентификатор сезона
     * @param mapEntity объект с информацией о карте типа MapEntity
     * @param gameUnits список объектов игровых единиц типа GameUnitEntity
     * @return сущность объекта игрового состояния типа GameStateEntity
     */
    public GameStateEntity generate(String playerId, UUID seasonId, MapEntity mapEntity, List<GameUnitEntity> gameUnits) {
        GameStateEntity result = new GameStateEntity();
        result.setPlayerId(playerId);
        result.setSeasonId(seasonId);
        // Подумать где хранить стартовый баланс в сезоне, карте(в json или в поле бд)? пока задается статик полем
        result.setBalance(START_BALANCE);
        result.setJsonData(generateGameStateData(mapEntity.getJsonData(), gameUnits));
        return result;
    }

    /**
     * Формирование объекта игрового состояния типа GameStateData
     *
     * @param mapData   объект с информацией о карте типа MapData
     * @param gameUnits список объектов игровых единиц типа GameUnitEntity
     * @return объект игрового состояния типа GameStateData
     */
    private GameStateData generateGameStateData(MapData mapData, List<GameUnitEntity> gameUnits) {
        GameStateData result = new GameStateData();
        // Ключ - значение поля rank, значение - список MapFloorInfo у которых rank = значению ключа
        Map<Integer, List<MapFloorInfo>> groupedByRankFloors = convertFloorsToSortingGroup(mapData.getFloors());
        // Ключ - значение поля rank, значение - список GameUnitEntity у которых rank = значению ключа
        Map<Integer, List<GameUnitEntity>> groupedByRankGameUnits = convertGameUnitsToSortingGroup(gameUnits);
        // Проходим по этажам и формируем информацию о game state(поэтажно)
        List<GameStateFloorInfo> gameStateFloors = groupedByRankFloors.keySet().stream()
                .map(rank -> createGameStateFloorsInfoWithSameRank(groupedByRankFloors.get(rank), groupedByRankGameUnits.get(rank)))
                .flatMap(List::stream)
                .sorted(Comparator.comparing(GameStateFloorInfo::getStage))
                .toList();
        result.setFloors(gameStateFloors);
        return result;
    }

    /**
     * Конвертер из списка в структуру ключ-значение, где
     * ключ - значение поля rank,
     * значение - список объектов карт этажей типа MapFloorInfo, у которых поле rank равно значению ключа rank.
     * Ключи выходной структуры данных отсортированы по значению rank от меньшего к большему
     * Содержимое списка значения так же отсортировано по полю stage от меньшего к большему
     *
     * @param floors список объектов карт этажей типа MapFloorInfo
     * @return структура ключ-значение, где ключ - значение поля rank, значением является список объектов карт этажей типа MapFloorInfo
     */
    private Map<Integer, List<MapFloorInfo>> convertFloorsToSortingGroup(List<MapFloorInfo> floors) {
        return floors.stream()
                .collect(Collectors.groupingBy(
                        MapFloorInfo::getRank,
                        TreeMap::new, // ключи сортируются по возрастанию rank
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list -> {
                                    list.sort(Comparator.comparing(MapFloorInfo::getStage));
                                    return list;
                                }
                        )
                ));
    }

    /**
     * Конвертер из списка в структуру ключ-значение, где
     * ключ - значение поля rank
     * значение - список объектов игровых единиц типа GameUnitEntity, у которых поле rank равно значению ключа rank.
     * Ключи выходной структуры данных отсортированы по значению rank от меньшего к большему
     * Содержимое списка значения так же отсортировано по полю lineOrdering от меньшего к большему
     *
     * @param gameUnits список объектов игровых единиц типа GameUnitEntity
     * @return структура ключ-значение, где ключ - значение поля rank, значением является список объектов игровых единиц типа GameUnitEntity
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
     * Формирование списка объектов игрового состояния с информацией об этажах типа GameStateFloorInfo
     *
     * @param floors    список объектов карт этажей типа MapFloorInfo с одним и тем же значением поля rank
     * @param gameUnits список объектов игровых единиц типа GameUnitEntity с одним и тем же значением поля rank
     * @return список объектов игрового состояния с информацией об этажах типа GameStateFloorInfo
     */
    private List<GameStateFloorInfo> createGameStateFloorsInfoWithSameRank(List<MapFloorInfo> floors, List<GameUnitEntity> gameUnits) {
        GameUnitStackMulti gameUnitStackMulti = new GameUnitStackMulti(gameUnits);
        return floors.stream()
                .map(floor -> createGameStateFloorInfo(floor, gameUnitStackMulti))
                .toList();
    }

    /**
     * Создание объекта игрового состояния с информацией об этаже типа GameStateFloorInfo на основе карты этажа и доступных игровых единицах
     *
     * @param mapFloorInfo       объекта с информацией о карте этажа типа MapFloorInfo
     * @param gameUnitStackMulti объект с информацией о доступных игровых единицах типа GameUnitStackMulti
     * @return объект игрового состояния с информацией об этаже типа GameStateFloorInfo
     */
    private GameStateFloorInfo createGameStateFloorInfo(MapFloorInfo mapFloorInfo, GameUnitStackMulti gameUnitStackMulti) {
        GameStateFloorInfo result = new GameStateFloorInfo();
        result.setAreaIndex(mapFloorInfo.getAreaIndex());
        result.setRank(mapFloorInfo.getRank());
        result.setStage(mapFloorInfo.getStage());
        List<GameStateDepartmentInfo> departments = new ArrayList<>();
        boolean ordering = Objects.nonNull(mapFloorInfo.getOrdering()) ? mapFloorInfo.getOrdering() : true;
        int maxInt = mapFloorInfo.getUnitsCount() <= gameUnitStackMulti.size() ? mapFloorInfo.getUnitsCount() : gameUnitStackMulti.size();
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
     * Создание объекта игрового состояния с информацией об отделе типа GameStateDepartmentInfo на основе игровой единицы
     *
     * @param gameUnit   объект с информацией об игровой единице типа GameUnitEntity
     * @param positionId позиция на игровой карте
     * @return объект игрового состояния с информацией об отделе типа GameStateDepartmentInfo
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
