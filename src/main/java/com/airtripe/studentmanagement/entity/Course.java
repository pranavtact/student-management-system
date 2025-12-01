package main.java.com.airtripe.studentmanagement.entity;

// Proper import statements - demonstrating package usage
import main.java.com.airtripe.studentmanagement.interfaces.Searchable;
import java.util.ArrayList;
import java.util.List;

/**
 * Course Entity - Demonstrates:
 * - Encapsulation with private fields and public getters/setters
 * - Interface implementation (Searchable)
 * - Constructor overloading (default, parameterized, copy)
 * - Data types (primitive and reference types)
 * - Method overloading
 */
public class Course implements Searchable {
    // Instance variables (private - demonstrating encapsulation)
    private String courseId;
    private String courseName;
    private String instructor;
    private int credits;              // primitive type: int
    private int capacity;             // primitive type: int
    private List<Enrollment> enrollments;  // Reference type
    
    // Static variable - shared across all Course instances
    private static int totalCourses = 0;
    
    // Static constant
    public static final int MAX_CREDITS = 6;
    public static final int MIN_CREDITS = 1;

    // Default constructor
    public Course() {
        this.enrollments = new ArrayList<>();
        totalCourses++;
    }

    // Parameterized constructor
    public Course(String courseId, String courseName, String instructor, int credits, int capacity) {
        this();  // Constructor chaining using this()
        this.courseId = courseId;
        this.courseName = courseName;
        this.instructor = instructor;
        this.credits = credits;
        this.capacity = capacity;
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public List<Enrollment> getEnrollments() {
        return enrollments;
    }

    public void setEnrollments(List<Enrollment> enrollments) {
        this.enrollments = enrollments;
    }

    public void addEnrollment(Enrollment enrollment) {
        this.enrollments.add(enrollment);
    }

    public int getAvailableSeats() {
        return capacity - enrollments.size();
    }
    
    // Static method - demonstrates static vs instance methods
    public static int getTotalCourses() {
        return totalCourses;
    }
    
    // Method overloading - compile-time polymorphism (same name, different parameters)
    public boolean isFull() {
        return enrollments.size() >= capacity;
    }
    
    public boolean isFull(int threshold) {
        return enrollments.size() >= (capacity - threshold);
    }
    
    // Method overloading with different parameter types
    public void updateCapacity(int newCapacity) {
        this.capacity = newCapacity;
    }
    
    public void updateCapacity(String capacityStr) {
        this.capacity = Integer.parseInt(capacityStr);
    }
    
    // Demonstrating typecasting
    public double getEnrollmentPercentage() {
        if (capacity == 0) return 0.0;
        // Implicit typecasting: int to double
        return (enrollments.size() * 100.0) / capacity;
    }
    
    public int getEnrollmentCount() {
        // Explicit typecasting: long to int
        long count = enrollments.stream().count();
        return (int) count;
    }

    // Interface implementation - @Override annotation
    @Override
    public boolean matches(String keyword) {
        return courseName.toLowerCase().contains(keyword.toLowerCase()) ||
               courseId.toLowerCase().contains(keyword.toLowerCase()) ||
               instructor.toLowerCase().contains(keyword.toLowerCase());
    }

    // Method overriding Object's toString() - runtime polymorphism
    @Override
    public String toString() {
        return "Course{" +
                "courseId='" + courseId + '\'' +
                ", courseName='" + courseName + '\'' +
                ", instructor='" + instructor + '\'' +
                ", credits=" + credits +
                ", capacity=" + capacity +
                ", enrolled=" + enrollments.size() +
                '}';
    }
    
    // Method overriding Object's equals() method
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Course course = (Course) obj;
        return courseId != null && courseId.equals(course.courseId);
    }
    
    // Method overriding Object's hashCode() method
    @Override
    public int hashCode() {
        return courseId != null ? courseId.hashCode() : 0;
    }
}
