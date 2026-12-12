package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Random;

@Getter
@Setter
@EqualsAndHashCode
/**
 * Class of Assignment
 * @author Noah Legon-Nolet
 */
public class Assignment {
    Random random = new Random();

    private String assignmentId;
    private String assignmentName;
    private double weight;
    private ArrayList<Integer> scores;

    private static int nextId = 1;

    /**
     * calculates the assignments average between all students
     * @return the assignments average
     */
    public double calcAssignmentAvg() {
        double assignmentAvg = 0;

        for (int score : scores) {
            assignmentAvg += score;
        }

        return (assignmentAvg / scores.size());
    }
}
