package com.example.decision;

import com.example.decision.model.Alternative;
import com.example.decision.service.DecisionService;

import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Alternative> alternatives = List.of(
                new Alternative("A1", new double[]{3, 7, 2, 9}),
                new Alternative("A2", new double[]{8, 3, 6, 7}),
                new Alternative("A3", new double[]{4, 8, 3, 5}),
                new Alternative("A4", new double[]{9, 6, 5, 4})
        );

        double[] weights = {8, 9, 6, 7};

        DecisionService service = new DecisionService();

        double[] normalized = service.normalizeWeights(weights);

        System.out.println("Нормированные веса:");
        System.out.println(Arrays.toString(normalized));

        System.out.println("\nОценки альтернатив:");
        for (Alternative alt : alternatives) {
            double score = service.calculateScore(alt, normalized);
            System.out.printf("%s: %.4f%n", alt.getName(), score);
        }

        Alternative best = service.findBest(alternatives, normalized);

        System.out.println("\nЛучшая альтернатива: " + best.getName());
    }
}