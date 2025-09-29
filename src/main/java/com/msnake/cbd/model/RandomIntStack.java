package com.msnake.cbd.model;

import com.msnake.cbd.exception.CbdException;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Random;

/**
 * Структура данных на базе Deque для хранения объектов Integer
 * При создании указываются значения параметров min и max
 * Входные параметры являются ограничениями для значений объектов Integer хранящихся в структуре данных
 * При создании структура данных случайно заполняется числами Integer из диапазона [min; max].
 * После создания можно осуществлять получение объектов Integer из структуры данных
 * После получения объекта Integer полученный объект из структуры пропадает
 * Пример:
 * - Создаем структуру данных Integer в диапазоне от 1(min) до 6(max), => получаем структуру данных c Integer значениями 2, 6, 3, 1, 2, 5, 4
 */
public class RandomIntStack {

    private final Deque<Integer> stack = new ArrayDeque<>();
    private final Random random = new Random();

    /**
     * Создаем структуру данных со случайными числами в диапазоне [min, max]
     *
     * @param min  минимальное значение для чисел в структуре данных
     * @param max  максимальное значение для чисел в структуре данных
     * @param size размер структуры данных
     */
    public RandomIntStack(int min, int max, int size) {
        if (min > max) {
            throw new CbdException("Failed to create RandomIntStack cause min param value must be less than max param",
                    "В процессе создания RandomIntStack произошла ошибка. Значение входного параметра min не может быть больше значения параметра max");
        }
        if (size <= 0) {
            throw new CbdException("Failed to create RandomIntStack cause size param value must be more than 0",
                    "В процессе создания RandomIntStack произошла ошибка. Значение входного параметра size должно быть больше 0");
        }

        for (int i = 0; i < size; i++) {
            stack.push(random.nextInt(max - min + 1) + min);
        }
    }

    /**
     * Вытаскиваем элемент (и удаляем его из стека)
     *
     * @return числовое значение элемента
     */
    public Integer pop() {
        return stack.poll();
    }

    /**
     * Подсмотреть верхний элемент без удаления
     *
     * @return числовое значение элемента
     */
    public Integer peek() {
        return stack.peek();
    }

    /**
     * Проверка пустоты
     *
     * @return true - пусто, иначе - false
     */
    public boolean isEmpty() {
        return stack.isEmpty();
    }

    /**
     * Размер
     *
     * @return числовое значение размера
     */
    public int size() {
        return stack.size();
    }

    @Override
    public String toString() {
        return stack.toString();
    }
}
