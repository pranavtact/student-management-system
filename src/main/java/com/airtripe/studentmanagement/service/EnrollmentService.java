package main.java.com.airtripe.studentmanagement.service;

import main.java.com.airtripe.studentmanagement.entity.Course;
import main.java.com.airtripe.studentmanagement.entity.Enrollment;
import main.java.com.airtripe.studentmanagement.entity.Student;
import main.java.com.airtripe.studentmanagement.exception.InvalidDataException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class EnrollmentService {
    private List<Enrollment> enrollments;

    public EnrollmentService() {
        this.enrollments = new ArrayList<>();
    }

    public Enrollment enrollStudent(Student student, Course course) throws InvalidDataException {
        if (course.getAvailableSeats() <= 0) {
            throw new InvalidDataException("Course is full");
        }

        // Check if already enrolled
        boolean alreadyEnrolled = enrollments.stream()
                .anyMatch(e -> e.getStudent().getStudentId().equals(student.getStudentId()) &&
                              e.getCourse().getCourseId().equals(course.getCourseId()) &&
                              "ACTIVE".equals(e.getStatus()));

        if (alreadyEnrolled) {
            throw new InvalidDataException("Student is already enrolled in this course");
        }

        String enrollmentId = UUID.randomUUID().toString();
        Enrollment enrollment = new Enrollment(enrollmentId, student, course, LocalDate.now());
        
        enrollments.add(enrollment);
        student.addEnrollment(enrollment);
        course.addEnrollment(enrollment);

        return enrollment;
    }

    public void dropEnrollment(String enrollmentId) throws InvalidDataException {
        Enrollment enrollment = getEnrollmentById(enrollmentId);
        enrollment.setStatus("DROPPED");
    }

    public void assignGrade(String enrollmentId, String grade) throws InvalidDataException {
        Enrollment enrollment = getEnrollmentById(enrollmentId);
        enrollment.assignGrade(grade);
        enrollment.setStatus("COMPLETED");
    }

    public Enrollment getEnrollmentById(String enrollmentId) throws InvalidDataException {
        return enrollments.stream()
                .filter(e -> e.getEnrollmentId().equals(enrollmentId))
                .findFirst()
                .orElseThrow(() -> new InvalidDataException("Enrollment with ID " + enrollmentId + " not found"));
    }

    public List<Enrollment> getEnrollmentsByStudent(String studentId) {
        return enrollments.stream()
                .filter(e -> e.getStudent().getStudentId().equals(studentId))
                .collect(Collectors.toList());
    }

    public List<Enrollment> getEnrollmentsByCourse(String courseId) {
        return enrollments.stream()
                .filter(e -> e.getCourse().getCourseId().equals(courseId))
                .collect(Collectors.toList());
    }

    public List<Enrollment> getAllEnrollments() {
        return new ArrayList<>(enrollments);
    }

    public double calculateStudentGPA(String studentId) {
        List<Enrollment> studentEnrollments = getEnrollmentsByStudent(studentId);
        
        double totalPoints = 0.0;
        int totalCredits = 0;

        for (Enrollment enrollment : studentEnrollments) {
            if ("COMPLETED".equals(enrollment.getStatus()) && enrollment.getGrade() != null) {
                double gradePoint = enrollment.calculateGradePoint();
                int credits = enrollment.getCourse().getCredits();
                totalPoints += gradePoint * credits;
                totalCredits += credits;
            }
        }

        return totalCredits > 0 ? totalPoints / totalCredits : 0.0;
    }
}
