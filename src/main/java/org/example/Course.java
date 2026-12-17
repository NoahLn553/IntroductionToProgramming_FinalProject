package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import util.Util;

import java.util.ArrayList;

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

    public Course (String courseName, double credits, Department department) {
        this.courseId = String.format("C-%s-%02d", department.getDepartmentId(), nextId++);
        this.courseName = Util.toTitleCase(courseName);
        this.credits = credits;
        this.department = department;
        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
        this.finalScores = new ArrayList<>();
    }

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
                Integer score = scores.get(i);
                if (score != null && score >= 0) {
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

        while (finalScores.size() < registeredStudents.size()) {
            finalScores.add(null);
        }
        for (int i = 0; i < avgs.length; i++) {
            finalScores.add(i, avgs[i]);
        }
    }

    /**
     * Displays the scores of each student and the assignment averages and their final scores
     */
    public void displayScores() {
        System.out.printf("Course: %s(%s)\n", courseName, courseId);

        System.out.printf("%-25s", "");
        for (Assignment assignment : assignments ) {
            System.out.printf("%15s", assignment.getAssignmentName());
        }
        System.out.printf("%15s\n", "Final Score");

        int[] averages = calcStudentsAverage();
        for (int i = 0; i < registeredStudents.size(); i++) {
            System.out.printf("%-25s", registeredStudents.get(i).getStudentName());
            for (Assignment assignment : assignments) {
                int score = -1;
                if (i < assignment.getScores().size() && assignment.getScores().get(i) !=  null) {
                    score = assignment.getScores().get(i);
                }

                if (score >= 0) {
                    System.out.printf("%15d", score);
                } else {
                    System.out.printf("%15s", "-");
                }
            }
            System.out.printf("%15d\n", averages[i]);
        }

        System.out.printf("%-25s", "Average");
        for (Assignment assignment : assignments) {
            System.out.printf("%15d", Math.round(assignment.calcAssignmentAvg()));
        }
        System.out.println();
    }

    /**
     * simplifies the toString()
     * @return a simplified toString()
     */
    public String toSimplifiedString() {
        return "Course{" +
                "course id='" + courseId + '\'' +
                ",course name='" + courseName + '\'' +
                ",credits='" + credits + '\'' +
                ",department='" + department.getDepartmentName() + '\'' +
                '}';
    }

    @Override
    public String toString() {
        String message = "Course{" +
                "courseid='" + courseId + '\'' +
                ",coursename='" + courseName + '\'' +
                ",departmentname='" + department.getDepartmentName() + '\'' +
                ",assignments='" + assignments + '\'' +
                "isAssignmentWeightValid='" + isAssignmentWeightValid() + '\'' +
                ", registeredstudents=[";

        for (Student student : registeredStudents) {
            message += String.format("%s, ", student.toSimplifiedString());
        }

        message += "]}";

        return message;
    }
}
