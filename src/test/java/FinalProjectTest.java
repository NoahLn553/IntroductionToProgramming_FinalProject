import org.example.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import util.Util;

public class FinalProjectTest {

    @Test
    void toTitleCase_FullString() {
        String input = "introduction to programming";
        String expectation = "Introduction To Programming ";
        String result = Util.toTitleCase(input);

        Assertions.assertEquals(expectation, result);
    }

    @Test
    void toTitleCase_EmptyString() {
        String input = "";
        String expectation = "";
        String result = Util.toTitleCase(input);

        Assertions.assertEquals(expectation, result);
    }

    @Test
    void registerCourse_isValid() {
        Department department = new Department("Mathematics");
        Address address = new Address(99, "Main Street", "Montreal", Address.Province.QC, "A1B2C3");
        Student student = new Student("Bob", Student.Gender.MALE, address, department);
        Course course = new Course("Calculus", 3.0, department);

        boolean expectation = true;
        boolean result = student.registerCourse(course);

        Assertions.assertEquals(expectation, result);
    }

    @Test
    void registerCourse_isInvalid() {
        Department department = new Department("Mathematics");
        Address address = new Address(99, "Main Street", "Montreal", Address.Province.QC, "A1B2C3");
        Student student = new Student("Bob", Student.Gender.MALE, address, department);
        Course course = new Course("Calculus", 3.0, department);
        student.registerCourse(course);

        boolean expectation = false;
        boolean result = student.registerCourse(course);

        Assertions.assertEquals(expectation, result);
    }

    @Test
    void registerDropCourse_isValid() {
        Department department = new Department("Mathematics");
        Address address = new Address(99, "Main Street", "Montreal", Address.Province.QC, "A1B2C3");
        Student student = new Student("Bob", Student.Gender.MALE, address, department);
        Course course = new Course("Calculus", 3.0, department);
        student.registerCourse(course);

        boolean expectation = true;
        boolean result = student.dropCourse(course);

        Assertions.assertEquals(expectation, result);
    }

    @Test
    void registerDropCourse_isInvalid() {
        Department department = new Department("Mathematics");
        Address address = new Address(99, "Main Street", "Montreal", Address.Province.QC, "A1B2C3");
        Student student = new Student("Bob", Student.Gender.MALE, address, department);
        Course course = new Course("Calculus", 3.0, department);
        student.registerCourse(course);
        student.dropCourse(course);

        boolean expectation = false;
        boolean result = student.dropCourse(course);

        Assertions.assertEquals(expectation, result);
    }

    @Test
    void calcAssignmentAvg_Test() {
        Assignment assignment = new Assignment("Final Exam", 50);
        assignment.getScores().add(80);
        assignment.getScores().add(60);
        assignment.getScores().add(100);

        double expectation = 80;
        double result = assignment.calcAssignmentAvg();

        Assertions.assertEquals(expectation, result);
    }

    @Test
    void calcAssignmentAvg_EmptyTest() {
        Assignment assignment = new Assignment("Final Exam", 50);

        double expectation = 0;
        double result = assignment.calcAssignmentAvg();

        Assertions.assertEquals(expectation, result);
    }

    @Test
    void generateRandomScore_Test() {
        Assignment assignment = new Assignment("Final Exam", 50);
        assignment.getScores().add(null);
        assignment.generateRandomScore();

        int score = assignment.getScores().get(0);
        boolean expectation = true;
        boolean result = (score >= 0 && score <= 100);

        Assertions.assertEquals(expectation, result);
    }

    @Test
    void registerStudent_IsValid() {
        Department department = new Department("Mathematics");
        Address address = new Address(99, "Main Street", "Montreal", Address.Province.QC, "A1B2C3");
        Student student = new Student("Bob", Student.Gender.MALE, address, department);
        Course course = new Course("Calculus", 3.0, department);

        boolean expectation = true;
        boolean result = course.registerStudent(student);

        Assertions.assertEquals(expectation, result);
    }

    @Test
    void registerStudent_IsInvalid() {
        Department department = new Department("Mathematics");
        Address address = new Address(99, "Main Street", "Montreal", Address.Province.QC, "A1B2C3");
        Student student = new Student("Bob", Student.Gender.MALE, address, department);
        Course course = new Course("Calculus", 3.0, department);
        course.registerStudent(student);

        boolean expectation = false;
        boolean result = course.registerStudent(student);

        Assertions.assertEquals(expectation, result);
    }

    @Test
    void addAssignment_Test() {
        Department department = new Department("Mathematics");
        Course course = new Course("Calculus", 3.0, department);

        boolean expectation = true;
        boolean result = course.addAssignment("Quiz 1", 10);

        Assertions.assertEquals(expectation, result);
    }

    @Test
    void calcStudentAverage_Test() {
        Department department = new Department("Mathematics");
        Address address = new Address(99, "Main Street", "Montreal", Address.Province.QC, "A1B2C3");
        Student student = new Student("Bob", Student.Gender.MALE, address, department);

        Course course = new Course("Calculus", 3.0, department);
        course.registerStudent(student);
        course.addAssignment("Assignment 1", 10);
        course.addAssignment("Final Exam", 90);
        course.getAssignments().get(0).getScores().add(80);
        course.getAssignments().get(1).getScores().add(100);

        int expectation = 98;
        int result = course.calcStudentsAverage()[0];

        Assertions.assertEquals(expectation, result);
    }

    @Test
    void generateScores() {
        Department department = new Department("Mathematics");
        Address address = new Address(99, "Main Street", "Montreal", Address.Province.QC, "A1B2C3");
        Student student = new Student("Bob", Student.Gender.MALE, address, department);

        Course course = new Course("Calculus", 3.0, department);
        course.addAssignment("Final Exam", 100);
        course.registerStudent(student);
        course.generateScores();

        int score = course.getAssignments().get(0).getScores().get(0);
        boolean expectation = true;
        boolean result = (score >= 0 && score <= 100);

        Assertions.assertEquals(expectation, result);
    }

    @Test
    void displayScores_Test() {
        Department department = new Department("Mathematics");
        Address address = new Address(99, "Main Street", "Montreal", Address.Province.QC, "A1B2C3");
        Student student = new Student("Bob", Student.Gender.MALE, address, department);
        Student student2 = new Student("Alice", Student.Gender.FEMALE, address, department);

        Course course = new Course("Calculus", 3.0, department);
        course.addAssignment("Final Exam", 100);
        course.registerStudent(student);
        course.registerStudent(student2);
        course.generateScores();

        course.displayScores();

        int expectation = 2;
        int result = course.getRegisteredStudents().size();

        Assertions.assertEquals(expectation, result);
    }
}
