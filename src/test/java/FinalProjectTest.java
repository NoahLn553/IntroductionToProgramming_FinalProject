import org.example.Address;
import org.example.Course;
import org.example.Department;
import org.example.Student;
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
}
