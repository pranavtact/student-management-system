# Student Management System

A comprehensive Java application demonstrating Object-Oriented Programming (OOP) concepts including encapsulation, inheritance, polymorphism, and abstraction.

## 📋 Project Overview

This Student Management System is a console-based application built with Java that manages students, courses, and enrollments. It demonstrates all core OOP principles and advanced Java features including:

- ✅ Complete package structure (`com.airtripe.studentmanagement`)
- ✅ All 8 primitive data types with examples
- ✅ Encapsulation with private fields and public getters/setters
- ✅ Multilevel inheritance (Person → Student → GraduateStudent)
- ✅ Method overloading and overriding
- ✅ Abstract classes and interfaces
- ✅ Java 8+ default and static methods in interfaces
- ✅ Constructor chaining with `super()` and `this()`
- ✅ Exception handling with custom exceptions
- ✅ CRUD operations with ArrayList
- ✅ Comprehensive unit and integration tests (JUnit 5)

## 🏗️ Architecture

```
src/main/java/com/airtripe/studentmanagement/
├── Main.java                    # Entry point with menu-driven interface
├── entity/                      # Domain models
│   ├── Person.java             # Abstract base class
│   ├── Student.java            # Student entity
│   ├── GraduateStudent.java    # Extends Student
│   ├── Course.java             # Course entity
│   └── Enrollment.java         # Links students and courses
├── service/                     # Business logic layer
│   ├── StudentService.java     # Student CRUD operations
│   ├── CourseService.java      # Course management
│   └── EnrollmentService.java  # Enrollment & GPA calculation
├── util/                        # Utility classes
│   ├── InputValidator.java     # Input validation
│   ├── DateUtil.java           # Date operations
│   └── AIHelper.java           # AI-based recommendations
├── exception/                   # Custom exceptions
│   ├── StudentNotFoundException.java
│   └── InvalidDataException.java
└── interfaces/                  # Java interfaces
    ├── Searchable.java         # Search contract
    └── Gradeable.java          # Grading contract
```

## 🚀 Features

### Student Management
- Add, view, update, and delete students
- Support for undergraduate and graduate students
- Search by ID, name, or major
- Track GPA and enrollments

### Course Management
- Create and manage courses
- Set instructor, credits, and capacity
- View available courses
- Search functionality

### Enrollment System
- Enroll students in courses
- Assign grades
- Calculate student GPA
- Track enrollment status (Active, Completed, Dropped)
- Prevent duplicate enrollments
- Check course capacity



## 🛠️ Technologies

- **Language**: Java 8+
- **Testing**: JUnit 5 (Jupiter)
- **IDE**: VS Code with Java Extension Pack
- **Build**: Manual compilation (no build tool required)

## 📦 Installation

### Prerequisites
- Java JDK 8 or higher
- VS Code with Java Extension Pack (or any Java IDE)
- Git (for version control)

### Setup Steps

1. **Clone the repository**
   ```bash
   git clone https://github.com/pranavtact/student-management-system.git
   cd student-management-system
   ```

2. **Verify JUnit dependencies**
   JUnit JAR files are included in the `lib/` folder.

3. **Open in VS Code**
   ```bash
   code .
   ```

4. **Run the application**
   - Open `Main.java`
   - Click "Run" or press F5
   - Or use terminal:
     ```bash
     javac -d bin src/main/java/com/airtripe/studentmanagement/**/*.java
     java -cp bin main.java.com.airtripe.studentmanagement.Main
     ```

## 🧪 Running Tests

### In VS Code
1. Open any test file in `src/test/java/`
2. Click "Run Test" above test methods
3. View results in Test Explorer

### Command Line
```bash
# Compile tests
javac -d bin -cp "bin;lib/*" src/test/java/*.java

# Run tests (requires JUnit Console Launcher)
java -jar lib/junit-platform-console-standalone-1.10.1.jar --class-path bin --scan-class-path
```

For detailed testing instructions, see [TESTING.md](docs/TESTING.md)

##  Documentation

- **[JVM Architecture Report](docs/JVM_Architecture_Report.md)** - Understanding JVM internals

##  OOP Concepts Demonstrated

### Encapsulation
- Private fields with public getters/setters in all entity classes
- Data hiding and controlled access

### Inheritance
```
Person (abstract)
  ↓
Student
  ↓
GraduateStudent
```
- Multilevel inheritance hierarchy
- Constructor chaining with `super()`
- Protected members accessible to subclasses

### Polymorphism
- **Compile-time**: Method overloading in Course, Student classes
- **Runtime**: Method overriding with dynamic dispatch
- Interface-based polymorphism with Searchable and Gradeable

### Abstraction
- Abstract class: `Person` with abstract methods
- Interfaces: `Searchable`, `Gradeable` with default and static methods
- Clear separation between contract and implementation

## 💡 Usage Example

```java
// Create services
StudentService studentService = new StudentService();
CourseService courseService = new CourseService();
EnrollmentService enrollmentService = new EnrollmentService();

// Add a student
Student student = new Student("1", "Pranav", "pranav@mail.com", 
    "38383", "STU10", "Computer Science", 2,4.5);
studentService.addStudent(student);

// Add a course
Course course = new Course("CS101", "Introduction to  artificial intellienge", 
    "Dr. Smith", 3, 30);
courseService.addCourse(course);

// Enroll student in course
Enrollment enrollment = enrollmentService.enrollStudent(student, course);

// Assign grade
enrollmentService.assignGrade(enrollment.getEnrollmentId(), "B");

// Calculate GPA
double gpa = enrollmentService.calculateStudentGPA("STU10");
```

## Folder Structure

The workspace contains two folders by default, where:

- `src`: the folder to maintain sources
- `lib`: the folder to maintain dependencies

Meanwhile, the compiled output files will be generated in the `bin` folder by default.

> If you want to customize the folder structure, open `.vscode/settings.json` and update the related settings there.

## Dependency Management

The `JAVA PROJECTS` view allows you to manage your dependencies. More details can be found [here](https://github.com/microsoft/vscode-java-dependency#manage-dependencies).
