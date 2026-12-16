package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@EqualsAndHashCode
@Getter
@Setter
public class Course {
    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private ArrayList<Assignment> assignments;
    private ArrayList<Student> registeredStudents;
    private ArrayList<Integer> finalScores;

    private static int nextId = 1;

    /**
     * Checks if the assignment weight is valid
     * @return true or false
     */
    private boolean isAssignmentWeightValid() {
        if (assignments == null || assignments.isEmpty()) {
            return false;
        }

        double weightSum = 0;

        for (Assignment assignment : assignments) {
           weightSum += assignment.getWeight();
        }

        if (weightSum != 100) {
            return false;
        } else {
            return true;
        }
    }

    /**
     * Registers a student to the course class and registers the course to that student and makes assignments grades equal to null
     * @param student the student registering
     * @return true or false based on if the registration worked
     */
    public boolean registerStudent(Student student) {
        if (student == null || registeredStudents.contains(student)) {
            return false;
        }

        registeredStudents.add(student);
        student.getRegisteredCourses().add(this);

        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }
        finalScores.add(null);

        return true;
    }

    /**
     * Adds assignment to the course
     * @param assignmentName assignment name
     * @param weight assignment weight
     * @return true
     */
    public boolean addAssignment(String assignmentName, double weight) {
        Assignment assignment = new Assignment(assignmentName, weight);
        assignments.add(assignment);
        return true;
    }

    /**
     * Calculates the weighted average score of a student
     * @return the average
     */
    public int[] calcStudentsAverage() {
        int[] averages = new int[registeredStudents.size()];
        for (int i = 0; i < registeredStudents.size(); i++) {
            double sum = 0;
            for (Assignment assignment : assignments) {
                ArrayList<Integer> scores = assignment.getScores();
                if (scores == null || i >= scores.size()) {
                    continue;
                }
                int score = scores.get(i);
                if (score >= 0) {
                    sum += score * (assignment.getWeight() / 100);
                }
            }
            averages[i] = (int) Math.round(sum);
        }
        return averages;
    }

    /**
     * Generates a random score for each assignment and calculates the final score for each student
     */
    public void generateScores() {
        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }
        int[] avgs = calcStudentsAverage();
        for (int avg : avgs) {
            finalScores.add(avg);
        }
    }

    public String toSimplifiedString() {
        return "Course{" +
                "course id='" + courseId + '\'' +
                ",course name='" + courseName + '\'' +
                ",credits='" + credits + '\'' +
                ",department='" + department + '\'' +
                '}';
    }
}
