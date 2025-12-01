package test.java;

import main.java.com.airtripe.studentmanagement.entity.Course;
import main.java.com.airtripe.studentmanagement.entity.Enrollment;
import main.java.com.airtripe.studentmanagement.entity.Student;
import main.java.com.airtripe.studentmanagement.exception.InvalidDataException;
import main.java.com.airtripe.studentmanagement.exception.StudentNotFoundException;
import main.java.com.airtripe.studentmanagement.service.CourseService;
import main.java.com.airtripe.studentmanagement.service.EnrollmentService;
import main.java.com.airtripe.studentmanagement.service.StudentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class IntegrationTest {
    
    private StudentService studentService;
    private CourseService courseService;
    private EnrollmentService enrollmentService;
    
    private Student student;
    private Course course;

    @BeforeEach
    public void setUp() throws InvalidDataException {
        studentService = new StudentService();
        courseService = new CourseService();
        enrollmentService = new EnrollmentService();

        // Create test student
        student = new Student("1", "Alice Johnson", "alice@example.com", "1234567890",
                "STU001", "Computer Science", 2, 3.7);
        studentService.addStudent(student);

        // Create test course
        course = new Course("CS101", "Introduction to Programming", "Dr. Smith", 3, 30);
        courseService.addCourse(course);
    }

    @Test
    public void testCompleteEnrollmentWorkflow() throws InvalidDataException, StudentNotFoundException {
        // Step 1: Enroll student in course
        Enrollment enrollment = enrollmentService.enrollStudent(student, course);
        assertNotNull(enrollment);
        assertEquals("ACTIVE", enrollment.getStatus());
        assertEquals(29, course.getAvailableSeats());

        // Step 2: Verify enrollment was added
        var enrollments = enrollmentService.getEnrollmentsByStudent("STU001");
        assertEquals(1, enrollments.size());

        // Step 3: Assign grade
        enrollmentService.assignGrade(enrollment.getEnrollmentId(), "A");
        assertEquals("A", enrollment.getGrade());
        assertEquals("COMPLETED", enrollment.getStatus());

        // Step 4: Calculate GPA
        double gpa = enrollmentService.calculateStudentGPA("STU001");
        assertEquals(4.0, gpa, 0.01);
    }

    @Test
    public void testEnrollmentInFullCourse() throws InvalidDataException {
        // Create a course with capacity 1
        Course smallCourse = new Course("CS102", "Data Structures", "Dr. Jones", 3, 1);
        courseService.addCourse(smallCourse);

        // Enroll first student
        Student student2 = new Student("2", "Bob Smith", "bob@example.com", "0987654321",
                "STU002", "Computer Science", 2, 3.5);
        studentService.addStudent(student2);
        enrollmentService.enrollStudent(student2, smallCourse);

        // Try to enroll second student - should fail
        assertThrows(InvalidDataException.class, () -> {
            enrollmentService.enrollStudent(student, smallCourse);
        });
    }

    @Test
    public void testDuplicateEnrollment() throws InvalidDataException {
        enrollmentService.enrollStudent(student, course);
        
        // Try to enroll same student in same course again
        assertThrows(InvalidDataException.class, () -> {
            enrollmentService.enrollStudent(student, course);
        });
    }

    @Test
    public void testDropEnrollment() throws InvalidDataException {
        Enrollment enrollment = enrollmentService.enrollStudent(student, course);
        enrollmentService.dropEnrollment(enrollment.getEnrollmentId());
        
        assertEquals("DROPPED", enrollment.getStatus());
    }

    @Test
    public void testMultipleCourseGPACalculation() throws InvalidDataException {
        // Enroll in first course and assign grade
        Enrollment enrollment1 = enrollmentService.enrollStudent(student, course);
        enrollmentService.assignGrade(enrollment1.getEnrollmentId(), "A"); // 4.0

        // Create and enroll in second course
        Course course2 = new Course("CS102", "Data Structures", "Dr. Brown", 4, 30);
        courseService.addCourse(course2);
        Enrollment enrollment2 = enrollmentService.enrollStudent(student, course2);
        enrollmentService.assignGrade(enrollment2.getEnrollmentId(), "B"); // 3.0

        // Calculate GPA: (4.0*3 + 3.0*4) / (3+4) = 24/7 = 3.43
        double gpa = enrollmentService.calculateStudentGPA("STU001");
        assertEquals(3.43, gpa, 0.01);
    }
}
