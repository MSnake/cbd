package com.msnake.cbd.model;

import com.msnake.cbd.dao.model.entity.GameUnitEntity;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Queue;
import java.util.TreeMap;

/**
 * Структура данных для хранения объектов GameUnitEntity
 * Объекты GameUnitEntity располагаются в отсортированном порядке по полю lineOrdering
 * После создания можно осуществлять получение объектов GameUnitEntity из структуры данных
 * Правила вытаскивания:
 * - данные можно вытаскивать по заданному значению поля lineOrdering
 * - данные можно вытаскивать без указания lineOrdering, но тогда вытаскивается GameUnitEntity с наименьшим lineOrdering
 * После получения объекта GameUnitEntity полученный объект из структуры пропадает
 */
public class GameUnitStackMulti {
    private final NavigableMap<Integer, Queue<GameUnitEntity>> units;

    public GameUnitStackMulti(List<GameUnitEntity> gameUnits) {
        this.units = new TreeMap<>();
        for (GameUnitEntity unit : gameUnits) {
            units.computeIfAbsent(unit.getLineOrdering(), k -> new LinkedList<>())
                    .add(unit);
        }
    }

    /**
     * Вытаскиваем игровую единицу с минимальным значением lineOrdering
     *
     * @return игровая единица с минимальным значением lineOrdering
     */
    public GameUnitEntity pop() {
        if (units.isEmpty()) return null;

        Map.Entry<Integer, Queue<GameUnitEntity>> entry = units.firstEntry();
        GameUnitEntity unit = entry.getValue().poll();

        if (entry.getValue().isEmpty()) {
            units.remove(entry.getKey());
        }

        return unit;
    }

    /**
     * Вытаскиваем игровую единицу по конкретному значению lineOrdering
     *
     * @param lineOrdering значение позиции
     * @return игровая единица с конкретным значением lineOrdering
     */
    public GameUnitEntity pop(int lineOrdering) {
        Queue<GameUnitEntity> queue = units.get(lineOrdering);
        if (queue == null || queue.isEmpty()) return null;

        GameUnitEntity unit = queue.poll();

        if (queue.isEmpty()) {
            units.remove(lineOrdering);
        }

        return unit;
    }

    /**
     * Посмотреть игровую единицу с минимальным значением lineOrdering, не вытаскивая
     *
     * @return игровая единица с минимальным значением lineOrdering
     */
    public GameUnitEntity peek() {
        return units.isEmpty() ? null : units.firstEntry().getValue().peek();
    }

    /**
     * Посмотреть по lineOrdering, не вытаскивая
     *
     * @param lineOrdering значение позиции
     * @return игровая единица с заданным lineOrdering
     */
    public GameUnitEntity peek(int lineOrdering) {
        Queue<GameUnitEntity> queue = units.get(lineOrdering);
        return (queue == null || queue.isEmpty()) ? null : queue.peek();
    }

    /**
     * Забрать всех игровые единицы с заданным lineOrdering
     *
     * @param lineOrdering значение позиции
     * @return список игровых единиц с заданным lineOrdering
     */
    public List<GameUnitEntity> popAll(int lineOrdering) {
        Queue<GameUnitEntity> queue = units.remove(lineOrdering);
        return queue == null ? List.of() : new ArrayList<>(queue);
    }

    public boolean isEmpty() {
        return units.isEmpty();
    }

    public int size() {
        return units.values().stream().mapToInt(Queue::size).sum();
    }
}
