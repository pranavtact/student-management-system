# JVM Architecture Report

## Introduction

This document provides an overview of the Java Virtual Machine (JVM) architecture

## JVM Architecture Components

### 1. Class Loader Subsystem

The Class Loader is responsible for loading class files into memory. It performs three main activities:

- **Loading**: Reads `.class` files and loads them into memory
- **Linking**: Verifies bytecode, prepares memory for static variables, and resolves symbolic references
- **Initialization**: Initializes static variables and executes static blocks

In our Student Management System, classes like `Student`, `Course`, and `Enrollment` are loaded by the class loader when the application starts.

### 2. Runtime Data Areas

#### Method Area
- Stores class-level data including metadata, constant pool, field and method data
- Shared among all threads
- Contains information about classes like `Person`, `Student`, `GraduateStudent`

#### Heap
- Runtime data area where objects are allocated
- All instances of `Student`, `Course`, `Enrollment` objects are stored here
- Garbage collector operates on this area
- Shared among all threads

#### Stack
- Each thread has its own stack
- Stores local variables and method call information
- When `StudentService.addStudent()` is called, a new frame is created on the stack
- LIFO (Last In First Out) structure

#### Program Counter (PC) Register
- Contains address of current instruction being executed
- Each thread has its own PC register

#### Native Method Stack
- Contains native method information
- Used for native code execution (C/C++)

### 3. Execution Engine

#### Interpreter
- Reads bytecode and executes instructions one by one
- Slower for repeated method calls

#### Just-In-Time (JIT) Compiler
- Compiles frequently executed bytecode to native machine code
- Improves performance significantly
- Methods like `calculateGradePoint()` that are called frequently benefit from JIT compilation

#### Garbage Collector
- Automatically manages memory by removing unused objects
- Different GC algorithms:
  - **Serial GC**: Single-threaded, suitable for small applications
  - **Parallel GC**: Multi-threaded, better for throughput
  - **G1 GC**: Balanced approach for large heaps
  - **ZGC**: Low-latency garbage collector

### 4. Java Native Interface (JNI)

- Allows Java code to interact with native applications and libraries
- Bridge between JVM and native method libraries

## Memory Management in Student Management System

### Object Creation
```java
Student student = new Student("STU001", "John Doe", ...);
```
- `student` reference is stored on the stack
- Actual `Student` object is created on the heap

### Garbage Collection Eligibility
When a student is removed from the `StudentService` list and no other references exist, the object becomes eligible for garbage collection.

### Memory Leaks Prevention
- Avoid keeping unnecessary references to objects
- Use weak references where appropriate
- Clear collections when no longer needed

## Performance Considerations

### JVM Tuning Parameters

```bash
# Heap size settings
-Xms512m     # Initial heap size
-Xmx2g       # Maximum heap size

# Garbage Collector selection
-XX:+UseG1GC # Use G1 Garbage Collector

# GC logging
-Xlog:gc*    # Enable GC logging
```

### Best Practices for Our Application

1. **Object Pooling**: Reuse objects where possible
2. **Lazy Initialization**: Load data only when needed
3. **Efficient Collections**: Use appropriate collection types
4. **Avoid String Concatenation in Loops**: Use `StringBuilder`
5. **Close Resources**: Use try-with-resources for streams

## Class Loading in Student Management System

### Loading Order
1. Bootstrap classes (Java core classes)
2. Extension classes (Java extensions)
3. Application classes (our custom classes)

### Example Class Loading Hierarchy
```
java.lang.Object
    └── Person (abstract)
        └── Student
            └── GraduateStudent
```

## Thread Management

### Thread Safety Considerations
- `StudentService`, `CourseService`, and `EnrollmentService` are not thread-safe by default
- Consider using:
  - `synchronized` methods
  - `ConcurrentHashMap` for storing data
  - `CopyOnWriteArrayList` for lists

### Thread-Safe Implementation Example
```java
public synchronized void addStudent(Student student) throws InvalidDataException {
    // Implementation
}
```

## Exception Handling in JVM

When an exception is thrown:
1. JVM creates an exception object
2. Searches for appropriate catch block in current method
3. If not found, propagates to calling method
4. Continues until exception is caught or reaches main method

Our custom exceptions:
- `StudentNotFoundException`
- `InvalidDataException`

## Bytecode Verification

JVM verifies bytecode for:
- Valid instructions
- Type safety
- Access permissions
- Stack overflow/underflow prevention

## Conclusion

Understanding JVM architecture helps in:
- Writing efficient code
- Debugging memory issues
- Performance optimization
- Better application design

The Student Management System leverages JVM's capabilities for:
- Automatic memory management
- Type safety
- Exception handling
- Platform independence

## References

1. Oracle Java Documentation
2. Java Virtual Machine Specification
3. Effective Java by Joshua Bloch
4. Java Performance: The Definitive Guide

---

*Last Updated: November 30, 2025*
