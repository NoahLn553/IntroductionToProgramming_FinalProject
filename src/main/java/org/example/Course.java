package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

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

    public String toSimplifiedString() {
        return "Course{" +
                "course id='" + courseId + '\'' +
                ",course name='" + courseName + '\'' +
                ",credits='" + credits + '\'' +
                ",department='" + department + '\'' +
                '}';
    }
}
