package test.java;

import main.java.com.airtripe.studentmanagement.entity.Student;
import main.java.com.airtripe.studentmanagement.exception.InvalidDataException;
import main.java.com.airtripe.studentmanagement.exception.StudentNotFoundException;
import main.java.com.airtripe.studentmanagement.service.StudentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StudentServiceTest {
    
    private StudentService studentService;
    private Student testStudent;

    @BeforeEach
    public void setUp() {
        studentService = new StudentService();
        testStudent = new Student("1", "John Doe", "john@example.com", "1234567890",
                "STU001", "Computer Science", 2, 3.5);
    }

    @Test
    public void testAddStudent() throws InvalidDataException {
        studentService.addStudent(testStudent);
        assertEquals(1, studentService.getAllStudents().size());
    }

    @Test
    public void testAddStudentWithInvalidEmail() {
        testStudent.setEmail("invalid-email");
        assertThrows(InvalidDataException.class, () -> {
            studentService.addStudent(testStudent);
        });
    }

    @Test
    public void testGetStudentById() throws InvalidDataException, StudentNotFoundException {
        studentService.addStudent(testStudent);
        Student found = studentService.getStudentById("STU001");
        assertNotNull(found);
        assertEquals("John Doe", found.getName());
    }

    @Test
    public void testGetStudentByIdNotFound() {
        assertThrows(StudentNotFoundException.class, () -> {
            studentService.getStudentById("NONEXISTENT");
        });
    }

    @Test
    public void testUpdateStudent() throws InvalidDataException, StudentNotFoundException {
        studentService.addStudent(testStudent);
        testStudent.setName("Jane Doe");
        studentService.updateStudent(testStudent);
        
        Student updated = studentService.getStudentById("STU001");
        assertEquals("Jane Doe", updated.getName());
    }

    @Test
    public void testDeleteStudent() throws InvalidDataException, StudentNotFoundException {
        studentService.addStudent(testStudent);
        studentService.deleteStudent("STU001");
        assertEquals(0, studentService.getAllStudents().size());
    }

    @Test
    public void testSearchStudents() throws InvalidDataException {
        studentService.addStudent(testStudent);
        Student student2 = new Student("2", "Jane Smith", "jane@example.com", "0987654321",
                "STU002", "Mathematics", 3, 3.8);
        studentService.addStudent(student2);

        var results = studentService.searchStudents("John");
        assertEquals(1, results.size());
        assertEquals("John Doe", results.get(0).getName());
    }

    @Test
    public void testCalculateAverageGPA() throws InvalidDataException {
        studentService.addStudent(testStudent);
        Student student2 = new Student("2", "Jane Smith", "jane@example.com", "0987654321",
                "STU002", "Mathematics", 3, 3.5);
        studentService.addStudent(student2);

        double avgGPA = studentService.calculateAverageGPA();
        assertEquals(3.5, avgGPA, 0.01);
    }
}
