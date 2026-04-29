package com.example.decision.service; // пакет сервиса (логика)

import com.example.decision.model.Alternative; // импорт нашей модели

import java.util.Arrays;      // для работы со stream и массивами
import java.util.Comparator;  // для поиска max
import java.util.List;        // список альтернатив

/**
 * Сервис — содержит бизнес-логику расчёта
 */
public class DecisionService {

    /**
     * Нормализация весов
     * Приводит веса к сумме = 1
     */
    public double[] normalizeWeights(double[] weights) {

        // считаем сумму всех весов
        double sum = Arrays.stream(weights).sum();

        // создаём новый массив, где каждый вес делим на сумму
        return Arrays.stream(weights)
                .map(w -> w / sum) // нормализация
                .toArray();        // преобразуем обратно в массив
    }

    /**
     * Расчёт итоговой оценки альтернативы
     */
    public double calculateScore(Alternative alt, double[] weights) {

        double sum = 0; // сюда будем накапливать результат

        // получаем оценки альтернативы
        double[] scores = alt.getScores();

        // проходим по каждому критерию
        for (int i = 0; i < weights.length; i++) {

            // умножаем значение на вес и прибавляем
            sum += scores[i] * weights[i];
        }

        // возвращаем итоговую оценку
        return sum;
    }

    /**
     * Поиск лучшей альтернативы
     */
    public Alternative findBest(List<Alternative> alternatives, double[] weights) {

        // stream — поток элементов списка
        return alternatives.stream()

                // берём максимум по значению score
                .max(Comparator.comparing(a -> calculateScore(a, weights)))

                // если список пуст — кидаем ошибку
                .orElseThrow(() -> new RuntimeException("No alternatives found"));
    }
}