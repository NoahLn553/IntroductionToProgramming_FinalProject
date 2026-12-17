package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import util.Util;

import java.util.ArrayList;

/**
 * Class of Student
 * @author Noah Legon-Nolet
 */
@EqualsAndHashCode
@Setter
@Getter
public class Student {
    private String studentId;
    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;
    private ArrayList<Course> registeredCourses;

    private static int nextId = 1;

    public enum Gender {
        MALE, FEMALE
    }

    public Student(String studentName, Gender gender, Address address, Department department) {
        this.studentId = String.format("S%06d", nextId++);
        this.registeredCourses = new ArrayList<>();
        this.department = department;
        this.studentName = Util.toTitleCase(studentName);
        this.gender = gender;
        this.address = address;
    }

    /**
     * registers a course to a student and adds the student to the registered student courses while giving all assignments null
     * @param course the course received
     * @return true or false based on if the registration worked
     */
    public boolean registerCourse(Course course) {
        if (course == null || registeredCourses.contains(course)) {
            return false;
        }
        registeredCourses.add(course);
        course.getRegisteredStudents().add(this);
        for (Assignment assignment : course.getAssignments()) {
            assignment.getScores().add(null);
        }

        return true;
    }

    /**
     * registers a course to a student and adds the student to the registered student courses while giving all assignments null
     * @param course the course received
     * @return true or false based on if the registration worked
     */
    public boolean dropCourse(Course course) {
        if (course == null || !registeredCourses.contains(course)) {
            return false;
        }

        int studentIndex = course.getRegisteredStudents().indexOf(this);
        registeredCourses.remove(course);
        course.getRegisteredStudents().remove(this);
        for (Assignment assignment : course.getAssignments()) {
            ArrayList<Integer> scores = assignment.getScores();
            if (scores != null && studentIndex < scores.size()) {
                scores.remove(studentIndex);
            }
        }

        return true;
    }

    /**
     * simplifies the toString()
     * @return a simplified toString()
     */
    public String toSimplifiedString() {
        return "Student{" +
                "student id='" + studentId + '\'' +
                ",student name='" + studentName + '\'' +
                ",department='" + department.getDepartmentName() + '\'' +
                '}';
    }

    @Override
    public String toString() {
        String message = "Student{" +
                "student id='" + studentId + '\'' +
                ",student name='" + studentName + '\'' +
                ",gender='" + gender + '\'' +
                ",address='" + address + '\'' +
                ",department='" + department.getDepartmentName() + '\'' +
                ", registered courses=[";

        for (Course course : registeredCourses) {
            message += String.format("%s, %s, %s",course.getCourseId(), course.getCourseName(), course.getDepartment().getDepartmentName());
        }

        message += ']}';

        return message;
    }
}
