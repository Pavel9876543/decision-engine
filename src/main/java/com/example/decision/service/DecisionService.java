package com.example.decision.service;

import com.example.decision.model.Alternative;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class DecisionService {

    public double[] normalizeWeights(double[] weights) {
        double sum = Arrays.stream(weights).sum();
        return Arrays.stream(weights)
                .map(w -> w / sum)
                .toArray();
    }

    public double calculateScore(Alternative alt, double[] weights) {
        double sum = 0;
        double[] scores = alt.getScores();

        for (int i = 0; i < weights.length; i++) {
            sum += scores[i] * weights[i];
        }

        return sum;
    }

    public Alternative findBest(List<Alternative> alternatives, double[] weights) {
        return alternatives.stream()
                .max(Comparator.comparing(a -> calculateScore(a, weights)))
                .orElseThrow(() -> new RuntimeException("No alternatives found"));
    }
}