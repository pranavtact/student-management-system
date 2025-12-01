package main.java.com.airtripe.studentmanagement;

// Demonstrating proper import statements and package usage
import main.java.com.airtripe.studentmanagement.entity.*;
import main.java.com.airtripe.studentmanagement.service.*;
import main.java.com.airtripe.studentmanagement.exception.*;
import main.java.com.airtripe.studentmanagement.interfaces.*;

import java.util.Scanner;
import java.util.List;

/**
 * Main Application Class - Demonstrates:
 * - Package structure and imports
 * - All primitive data types
 * - Variable scope (local, instance, static)
 * - Typecasting
 * - Dynamic method dispatch (runtime polymorphism)
 * - Menu-driven console interface
 * - CRUD operations
 * - Exception handling
 */
public class Main {
    // Static variables - class level, shared across all instances
    private static StudentService studentService = new StudentService();
    private static CourseService courseService = new CourseService();
    private static EnrollmentService enrollmentService = new EnrollmentService();
    private static Scanner scanner = new Scanner(System.in);
    
    // Static constants
    private static final String APP_NAME = "Student Management System";
    private static final String VERSION = "1.0";

    public static void main(String[] args) {
        System.out.println("=" .repeat(60));
        System.out.println(APP_NAME + " v" + VERSION);
        System.out.println("=" .repeat(60));
        
        // Demonstrating all primitive data types with examples
        demonstratePrimitiveDataTypes();
        
        // Demonstrating typecasting scenarios
        demonstrateTypeCasting();
        
        // Demonstrating polymorphism
        demonstratePolymorphism();
        
        // Initialize sample data
        initializeSampleData();
        
        // Start main menu
        mainMenu();
    }
    
    /**
     * Demonstrates all 8 primitive data types in Java
     */
    private static void demonstratePrimitiveDataTypes() {
        System.out.println("\n--- Demonstrating Primitive Data Types ---");
        
        // byte: 8-bit signed integer (-128 to 127)
        byte studentAge = 20;
        System.out.println("byte - Student Age: " + studentAge);
        
        // short: 16-bit signed integer (-32,768 to 32,767)
        short courseCapacity = 300;
        System.out.println("short - Course Capacity: " + courseCapacity);
        
        // int: 32-bit signed integer
        int enrollmentCount = 1500;
        System.out.println("int - Total Enrollments: " + enrollmentCount);
        
        // long: 64-bit signed integer
        long universityId = 123456789L;
        System.out.println("long - University ID: " + universityId);
        
        // float: 32-bit floating point
        float tuitionFee = 15000.50f;
        System.out.println("float - Tuition Fee: $" + tuitionFee);
        
        // double: 64-bit floating point (most common for decimal numbers)
        double gpa = 3.75;
        System.out.println("double - GPA: " + gpa);
        
        // char: 16-bit Unicode character
        char grade = 'A';
        System.out.println("char - Grade: " + grade);
        
        // boolean: true or false
        boolean isEnrolled = true;
        System.out.println("boolean - Is Enrolled: " + isEnrolled);
        
        System.out.println("-------------------------------------------\n");
    }
    
    /**
     * Demonstrates implicit and explicit typecasting
     */
    private static void demonstrateTypeCasting() {
        System.out.println("--- Demonstrating Type Casting ---");
        
        // Implicit casting (Widening) - smaller to larger type
        int studentCount = 100;
        long studentCountLong = studentCount;  // int to long (implicit)
        System.out.println("Implicit cast (int to long): " + studentCountLong);
        
        float gpaFloat = 3.5f;
        double gpaDouble = gpaFloat;  // float to double (implicit)
        System.out.println("Implicit cast (float to double): " + gpaDouble);
        
        // Explicit casting (Narrowing) - larger to smaller type
        double averageGPA = 3.789;
        int truncatedGPA = (int) averageGPA;  // double to int (explicit)
        System.out.println("Explicit cast (double to int): " + truncatedGPA);
        
        long largeNumber = 500L;
        int smallerNumber = (int) largeNumber;  // long to int (explicit)
        System.out.println("Explicit cast (long to int): " + smallerNumber);
        
        // Casting with expressions
        int credits1 = 3, credits2 = 4;
        double averageCredits = (double) (credits1 + credits2) / 2;
        System.out.println("Cast in expression: " + averageCredits);
        
        System.out.println("-----------------------------------\n");
    }
    
    /**
     * Demonstrates runtime polymorphism and dynamic method dispatch
     */
    private static void demonstratePolymorphism() {
        System.out.println("--- Demonstrating Polymorphism ---");
        
        // Dynamic method dispatch - parent reference to child object
        Person person1 = new Student("1", "Pranav", "pranav@test.com", "546456",
                "STU1", "Computer Science", 2, 3.8);
        Person person2 = new GraduateStudent("2", "Bob", "kumar@test.com", "987654321",
                "STU2", "AI Research", 5, 3.9, "Machine Learning", "Dr. Elon", "AI is furture");
        
        // Runtime polymorphism - method called based on actual object type
        System.out.println("Person 1 Role: " + person1.getRole());  // Calls Student's getRole()
        System.out.println("Person 2 Role: " + person2.getRole());  // Calls GraduateStudent's getRole()
        
        person1.displayInfo();  // Calls Student's displayInfo()
        System.out.println();
        person2.displayInfo();  // Calls GraduateStudent's displayInfo()
        
        // Interface reference - polymorphism with interfaces
        Searchable searchable1 = (Student) person1;
        Searchable searchable2 = (GraduateStudent) person2;
        
        System.out.println("\nSearching 'Pranav': " + searchable1.matches("Pranav"));
        System.out.println("Searching 'Machine': " + searchable2.matches("Machine"));
        
        System.out.println("-----------------------------------\n");
    }
    
    /**
     * Initialize sample data for demonstration
     */
    private static void initializeSampleData() {
        try {
            // Add sample courses
            courseService.addCourse(new Course("CS101", "Introduction to Programming", "Dr. Smith", 3, 30));
            courseService.addCourse(new Course("CS102", "Data Structures", "Dr. Johnson", 4, 25));
            courseService.addCourse(new Course("MATH201", "Calculus II", "Dr. Williams", 4, 35));
            
            // Add sample students
            Student student1 = new Student("1", "Pranav KS", "pranavks@example.com", "1234567890",
                    "STU1", "Computer Science", 2, 3.5);
            Student student2 = new Student("2", "Kumar", "kumar@example.com", "0987654321",
                    "STU2", "Mathematics", 3, 3.8);
            
            studentService.addStudent(student1);
            studentService.addStudent(student2);
            
            System.out.println("Sample data initialized successfully!\n");
        } catch (InvalidDataException e) {
            System.out.println("Error initializing data: " + e.getMessage());
        }
    }
    
    /**
     * Main menu - demonstrating menu-driven interface
     */
    private static void mainMenu() {
        while (true) {
            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Student Management");
            System.out.println("2. Course Management");
            System.out.println("3. Enrollment Management");
            System.out.println("4. Reports & Statistics");
            System.out.println("5. Demonstrate OOP Concepts");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    studentMenu();
                    break;
                case 2:
                    courseMenu();
                    break;
                case 3:
                    enrollmentMenu();
                    break;
                case 4:
                    reportsMenu();
                    break;
                case 5:
                    demonstrateOOPConcepts();
                    break;
                case 6:
                    System.out.println("Thank you for using " + APP_NAME);
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
    
    /**
     * Student management submenu - demonstrates CRUD operations
     */
    private static void studentMenu() {
        while (true) {
            System.out.println("\n--- Student Management ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Add Graduate Student");
            System.out.println("7. Back to Main Menu");
            System.out.print("Enter your choice: ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewAllStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    addGraduateStudent();
                    break;
                case 7:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
    
    /**
     * Course management submenu
     */
    private static void courseMenu() {
        while (true) {
            System.out.println("\n--- Course Management ---");
            System.out.println("1. Add Course");
            System.out.println("2. View All Courses");
            System.out.println("3. Search Course");
            System.out.println("4. View Available Courses");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter your choice: ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    addCourse();
                    break;
                case 2:
                    viewAllCourses();
                    break;
                case 3:
                    searchCourse();
                    break;
                case 4:
                    viewAvailableCourses();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
    
    /**
     * Enrollment management submenu
     */
    private static void enrollmentMenu() {
        System.out.println("\n--- Enrollment Management ---");
        System.out.println("1. Enroll Student in Course");
        System.out.println("2. View Student Enrollments");
        System.out.println("3. Assign Grade");
        System.out.println("4. Back to Main Menu");
        System.out.print("Enter your choice: ");
        
        int choice = getIntInput();
        
        switch (choice) {
            case 1:
                enrollStudentInCourse();
                break;
            case 2:
                viewStudentEnrollments();
                break;
            case 3:
                assignGrade();
                break;
            case 4:
                return;
            default:
                System.out.println("Invalid choice!");
        }
    }
    
    // CRUD Operations Implementation
    
    private static void addStudent() {
        System.out.println("\n--- Add New Student ---");
        scanner.nextLine(); // consume newline
        
        System.out.print("Enter ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        System.out.print("Enter Phone: ");
        String phone = scanner.nextLine();
        System.out.print("Enter Student ID: ");
        String studentId = scanner.nextLine();
        System.out.print("Enter Major: ");
        String major = scanner.nextLine();
        System.out.print("Enter Year: ");
        int year = getIntInput();
        System.out.print("Enter GPA: ");
        double gpa = getDoubleInput();
        
        try {
            Student student = new Student(id, name, email, phone, studentId, major, year, gpa);
            studentService.addStudent(student);
            System.out.println("Student added successfully!");
        } catch (InvalidDataException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private static void addGraduateStudent() {
        System.out.println("\n--- Add Graduate Student ---");
        scanner.nextLine();
        
        System.out.print("Enter ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        System.out.print("Enter Phone: ");
        String phone = scanner.nextLine();
        System.out.print("Enter Student ID: ");
        String studentId = scanner.nextLine();
        System.out.print("Enter Major: ");
        String major = scanner.nextLine();
        System.out.print("Enter Year: ");
        int year = getIntInput();
        System.out.print("Enter GPA: ");
        double gpa = getDoubleInput();
        scanner.nextLine();
        System.out.print("Enter Research Area: ");
        String researchArea = scanner.nextLine();
        System.out.print("Enter Advisor: ");
        String advisor = scanner.nextLine();
        System.out.print("Enter Thesis Title: ");
        String thesis = scanner.nextLine();
        
        try {
            GraduateStudent gradStudent = new GraduateStudent(id, name, email, phone, 
                    studentId, major, year, gpa, researchArea, advisor, thesis);
            studentService.addStudent(gradStudent);
            System.out.println("Graduate student added successfully!");
        } catch (InvalidDataException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private static void viewAllStudents() {
        List<Student> students = studentService.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }
        
        System.out.println("\n--- All Students ---");
        for (Student student : students) {
            System.out.println(student);
        }
        System.out.println("Total Students: " + Student.getTotalStudents());
    }
    
    private static void searchStudent() {
        scanner.nextLine();
        System.out.print("Enter search keyword: ");
        String keyword = scanner.nextLine();
        
        List<Student> results = studentService.searchStudents(keyword);
        if (results.isEmpty()) {
            System.out.println("No students found matching: " + keyword);
        } else {
            System.out.println("\n--- Search Results ---");
            for (Student student : results) {
                System.out.println(student);
            }
        }
    }
    
    private static void updateStudent() {
        scanner.nextLine();
        System.out.print("Enter Student ID to update: ");
        String studentId = scanner.nextLine();
        
        try {
            Student student = studentService.getStudentById(studentId);
            System.out.println("Current details: " + student);
            
            System.out.print("Enter new GPA: ");
            double newGpa = getDoubleInput();
            student.setGpa(newGpa);
            
            studentService.updateStudent(student);
            System.out.println("Student updated successfully!");
        } catch (StudentNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private static void deleteStudent() {
        scanner.nextLine();
        System.out.print("Enter Student ID to delete: ");
        String studentId = scanner.nextLine();
        
        try {
            studentService.deleteStudent(studentId);
            System.out.println("Student deleted successfully!");
        } catch (StudentNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private static void addCourse() {
        System.out.println("\n--- Add New Course ---");
        scanner.nextLine();
        
        System.out.print("Enter Course ID: ");
        String courseId = scanner.nextLine();
        System.out.print("Enter Course Name: ");
        String courseName = scanner.nextLine();
        System.out.print("Enter Instructor: ");
        String instructor = scanner.nextLine();
        System.out.print("Enter Credits: ");
        int credits = getIntInput();
        System.out.print("Enter Capacity: ");
        int capacity = getIntInput();
        
        try {
            Course course = new Course(courseId, courseName, instructor, credits, capacity);
            courseService.addCourse(course);
            System.out.println("Course added successfully!");
        } catch (InvalidDataException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private static void viewAllCourses() {
        List<Course> courses = courseService.getAllCourses();
        if (courses.isEmpty()) {
            System.out.println("No courses found!");
            return;
        }
        
        System.out.println("\n--- All Courses ---");
        for (Course course : courses) {
            System.out.println(course);
        }
        System.out.println("Total Courses: " + Course.getTotalCourses());
    }
    
    private static void searchCourse() {
        scanner.nextLine();
        System.out.print("Enter search keyword: ");
        String keyword = scanner.nextLine();
        
        List<Course> results = courseService.searchCourses(keyword);
        if (results.isEmpty()) {
            System.out.println("No courses found matching: " + keyword);
        } else {
            System.out.println("\n--- Search Results ---");
            for (Course course : results) {
                System.out.println(course);
            }
        }
    }
    
    private static void viewAvailableCourses() {
        List<Course> available = courseService.getAvailableCourses();
        System.out.println("\n--- Available Courses ---");
        for (Course course : available) {
            System.out.println(course + " [Available: " + course.getAvailableSeats() + " seats]");
        }
    }
    
    private static void enrollStudentInCourse() {
        scanner.nextLine();
        System.out.print("Enter Student ID: ");
        String studentId = scanner.nextLine();
        System.out.print("Enter Course ID: ");
        String courseId = scanner.nextLine();
        
        try {
            Student student = studentService.getStudentById(studentId);
            Course course = courseService.getCourseById(courseId);
            
            Enrollment enrollment = enrollmentService.enrollStudent(student, course);
            System.out.println("Enrollment successful! ID: " + enrollment.getEnrollmentId());
        } catch (StudentNotFoundException | InvalidDataException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private static void viewStudentEnrollments() {
        scanner.nextLine();
        System.out.print("Enter Student ID: ");
        String studentId = scanner.nextLine();
        
        List<Enrollment> enrollments = enrollmentService.getEnrollmentsByStudent(studentId);
        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found!");
        } else {
            System.out.println("\n--- Student Enrollments ---");
            for (Enrollment e : enrollments) {
                System.out.println(e);
            }
        }
    }
    
    private static void assignGrade() {
        scanner.nextLine();
        System.out.print("Enter Enrollment ID: ");
        String enrollmentId = scanner.nextLine();
        System.out.print("Enter Grade (A, A-, B+, B, etc.): ");
        String grade = scanner.nextLine();
        
        try {
            enrollmentService.assignGrade(enrollmentId, grade);
            System.out.println("Grade assigned successfully!");
        } catch (InvalidDataException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private static void reportsMenu() {
        System.out.println("\n--- Reports & Statistics ---");
        System.out.println("Average GPA of all students: " + 
                String.format("%.2f", studentService.calculateAverageGPA()));
        System.out.println("Total Students: " + Student.getTotalStudents());
        System.out.println("Total Graduate Students: " + GraduateStudent.getTotalGraduateStudents());
        System.out.println("Total Courses: " + Course.getTotalCourses());
    }
    
    private static void demonstrateOOPConcepts() {
        System.out.println("\n========== OOP CONCEPTS DEMONSTRATION ==========");
        System.out.println("1. Encapsulation - Private fields with public getters/setters");
        System.out.println("2. Inheritance - Person -> Student -> GraduateStudent");
        System.out.println("3. Polymorphism - Method overloading & overriding");
        System.out.println("4. Abstraction - Abstract Person class, Searchable & Gradeable interfaces");
        System.out.println("5. All concepts are demonstrated throughout the application!");
        System.out.println("================================================\n");
    }
    
    // Utility methods
    private static int getIntInput() {
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input! Please enter a number: ");
            scanner.next();
        }
        return scanner.nextInt();
    }
    
    private static double getDoubleInput() {
        while (!scanner.hasNextDouble()) {
            System.out.print("Invalid input! Please enter a number: ");
            scanner.next();
        }
        return scanner.nextDouble();
    }
}
