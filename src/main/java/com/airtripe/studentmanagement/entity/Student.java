package main.java.com.airtripe.studentmanagement.entity;

// Import from interface package - demonstrating FQCN and proper imports
import main.java.com.airtripe.studentmanagement.interfaces.Searchable;
import java.util.ArrayList;
import java.util.List;

/**
 * Student class - Demonstrates:
 * - Single inheritance (extends Person)
 * - Interface implementation (Searchable)
 * - Method overriding
 * - Constructor chaining with super()
 * - this and super keywords
 */
public class Student extends Person implements Searchable {
    // Private instance variables
    private String studentId;
    private String major;
    private int year;              // primitive: int
    private double gpa;            // primitive: double
    private List<Enrollment> enrollments;  // Reference type
    
    // Static variable - shared across all Student instances
    private static int totalStudents = 0;
    
    // Static constant
    public static final double MAX_GPA = 4.0;
    public static final double MIN_GPA = 0.0;

    // Default constructor
    public Student() {
        super();  // Call parent constructor - demonstrates super keyword
        this.enrollments = new ArrayList<>();
        totalStudents++;
    }

    // Parameterized constructor - demonstrates constructor chaining
    public Student(String id, String name, String email, String phoneNumber, 
                   String studentId, String major, int year, double gpa) {
        super(id, name, email, phoneNumber);  // Call parent parameterized constructor
        this.studentId = studentId;
        this.major = major;
        this.year = year;
        this.gpa = gpa;
        this.enrollments = new ArrayList<>();
        totalStudents++;
    }
    
    
    // Implementing abstract method from Person class
    @Override
    public String getRole() {
        return "Student";
    }
    
    // Implementing abstract method from Person class
    @Override
    public void displayInfo() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + getName());
        System.out.println("Major: " + major);
        System.out.println("Year: " + year);
        System.out.println("GPA: " + gpa);
    }

    // Getter and Setter methods - demonstrating encapsulation
    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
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
    
    // Static method
    public static int getTotalStudents() {
        return totalStudents;
    }
    
    // Method overloading - compile-time polymorphism
    public void updateGPA(double newGpa) {
        this.gpa = newGpa;
    }
    
    public void updateGPA(String gradePoint) {
        this.gpa = Double.parseDouble(gradePoint);
    }
    
    public void updateGPA(int enrollmentCount, double totalPoints) {
        if (enrollmentCount > 0) {
            this.gpa = totalPoints / enrollmentCount;
        }
    }
    
    // Demonstrating typecasting
    public int getYearAsInt() {
        return year;
    }
    
    public byte getYearAsByte() {
        // Explicit typecasting: int to byte
        return (byte) year;
    }
    
    public String getYearAsString() {
        // Implicit typecasting in concatenation
        return "Year " + year;
    }
    
    // Method using protected member from parent class
    public void activate() {
        this.isActive = true;  // Accessing protected field from Person
    }
    
    public void deactivate() {
        this.isActive = false;
    }

    // Implementing interface method - @Override annotation
    @Override
    public boolean matches(String keyword) {
        return getName().toLowerCase().contains(keyword.toLowerCase()) ||
               studentId.toLowerCase().contains(keyword.toLowerCase()) ||
               major.toLowerCase().contains(keyword.toLowerCase());
    }

    // Method overriding - runtime polymorphism
    @Override
    public String toString() {
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", name='" + getName() + '\'' +
                ", major='" + major + '\'' +
                ", year=" + year +
                ", gpa=" + gpa +
                ", active=" + isActive +
                '}';
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Student student = (Student) obj;
        return studentId != null && studentId.equals(student.studentId);
    }
    
    @Override
    public int hashCode() {
        return studentId != null ? studentId.hashCode() : 0;
    }
}
