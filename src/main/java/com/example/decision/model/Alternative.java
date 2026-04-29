package com.example.decision.model;

public class Alternative {

    private final String name;
    private final double[] scores;

    public Alternative(String name, double[] scores) {
        this.name = name;
        this.scores = scores;
    }

    public String getName() {
        return name;
    }

    public double[] getScores() {
        return scores;
    }
}