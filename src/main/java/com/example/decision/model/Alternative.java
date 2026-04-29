package com.example.decision.model; // объявляем пакет (обязательно совпадает с папкой)

/**
 * Модель (DTO) альтернативы
 * Хранит имя и значения по критериям
 */
public class Alternative {

    // имя альтернативы (например: A1)
    private final String name;

    // массив значений по критериям (K1, K2, K3, K4)
    private final double[] scores;

    /**
     * Конструктор — создаёт объект альтернативы
     * @param name имя альтернативы
     * @param scores значения по критериям
     */
    public Alternative(String name, double[] scores) {
        this.name = name;     // присваиваем имя
        this.scores = scores; // присваиваем массив оценок
    }

    /**
     * Геттер для имени
     * @return имя альтернативы
     */
    public String getName() {
        return name; // возвращаем имя
    }

    /**
     * Геттер для массива оценок
     * @return массив значений по критериям
     */
    public double[] getScores() {
        return scores; // возвращаем оценки
    }
}