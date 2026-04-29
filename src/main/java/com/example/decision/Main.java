package com.example.decision; // главный пакет

import com.example.decision.model.Alternative;     // импорт модели
import com.example.decision.service.DecisionService; // импорт сервиса

import java.util.Arrays; // для вывода массива
import java.util.List;   // список альтернатив

/**
 * Точка входа в программу
 */
public class Main {

    public static void main(String[] args) {

        // создаём список альтернатив
        List<Alternative> alternatives = List.of(

                // каждая альтернатива = имя + массив значений
                new Alternative("A1", new double[]{3, 7, 2, 9}),
                new Alternative("A2", new double[]{8, 3, 6, 7}),
                new Alternative("A3", new double[]{4, 8, 3, 5}),
                new Alternative("A4", new double[]{9, 6, 5, 4})
        );

        // веса критериев (важность)
        double[] weights = {8, 9, 6, 7};

        // создаём сервис (логика)
        DecisionService service = new DecisionService();

        // нормализуем веса (чтобы сумма = 1)
        double[] normalized = service.normalizeWeights(weights);

        // выводим нормализованные веса
        System.out.println("Нормированные веса:");
        System.out.println(Arrays.toString(normalized));

        System.out.println("\nОценки альтернатив:");

        // проходим по всем альтернативам
        for (Alternative alt : alternatives) {

            // считаем итоговую оценку
            double score = service.calculateScore(alt, normalized);

            // выводим результат
            System.out.printf("%s: %.4f%n", alt.getName(), score);
        }

        // находим лучшую альтернативу
        Alternative best = service.findBest(alternatives, normalized);

        // выводим победителя
        System.out.println("\nЛучшая альтернатива: " + best.getName());
    }
}