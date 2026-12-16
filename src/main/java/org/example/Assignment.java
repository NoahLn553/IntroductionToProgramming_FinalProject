package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Random;

/**
 * Class of Assignment
 * @author Noah Legon-Nolet
 */
@Getter
@Setter
@EqualsAndHashCode
public class Assignment {
    Random random = new Random();

    private String assignmentId;
    private String assignmentName;
    private double weight;
    private ArrayList<Integer> scores;

    private static int nextId = 1;

    public Assignment (String assignmentName, double weight) {
        this.assignmentName = assignmentName;
        this.weight = weight;
        this.assignmentId = String.format("%04d", nextId++);
        this.scores = new ArrayList<>();
    }

    /**
     * calculates the assignments average between all students
     * @return the assignments average
     */
    public double calcAssignmentAvg() {
        if (scores == null || scores.isEmpty()) {
            return 0;
        }
        double assignmentAvg = 0;

        for (int score : scores) {
            assignmentAvg += score;
        }

        return (assignmentAvg / scores.size());
    }

    /**
     * Generates a random score for each assignment that is assigned to the array list
     */
    public void generateRandomScore() {
        for (int i = 0; i < scores.size(); i++) {
            int range = random.nextInt(11);
            int score = 0;
            if (range == 0) {
                score = random.nextInt(60);
            } else if (range <= 2) {
                score = random.nextInt(60, 70);
            } else if (range <= 4) {
                score = random.nextInt(70, 80);
            } else if (range <= 8) {
                score = random.nextInt(80, 90);
            } else {
                score = random.nextInt(90, 100);
            }

            scores.set(i,score);
        }
    }

    @Override
    public String toString() {
        return "Assignment{" +
                "assignment id='" + assignmentId + '\'' +
                ",assignment name='" + assignmentName + '\'' +
                ",weight='" + weight + '\'' +
                '}';
    }
}
