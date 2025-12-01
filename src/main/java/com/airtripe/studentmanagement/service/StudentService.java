package main.java.com.airtripe.studentmanagement.service;

import main.java.com.airtripe.studentmanagement.entity.Student;
import main.java.com.airtripe.studentmanagement.exception.InvalidDataException;
import main.java.com.airtripe.studentmanagement.exception.StudentNotFoundException;
import main.java.com.airtripe.studentmanagement.util.InputValidator;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class StudentService {
    private List<Student> students;

    public StudentService() {
        this.students = new ArrayList<>();
    }

    public void addStudent(Student student) throws InvalidDataException {
        if (!InputValidator.isValidEmail(student.getEmail())) {
            throw new InvalidDataException("Invalid email format");
        }
        if (!InputValidator.isValidStudentId(student.getStudentId())) {
            throw new InvalidDataException("Invalid student ID format");
        }
        students.add(student);
    }

    public Student getStudentById(String studentId) throws StudentNotFoundException {
        return students.stream()
                .filter(s -> s.getStudentId().equals(studentId))
                .findFirst()
                .orElseThrow(() -> new StudentNotFoundException("Student with ID " + studentId + " not found"));
    }

    public void updateStudent(Student student) throws StudentNotFoundException {
        Student existing = getStudentById(student.getStudentId());
        int index = students.indexOf(existing);
        students.set(index, student);
    }

    public void deleteStudent(String studentId) throws StudentNotFoundException {
        Student student = getStudentById(studentId);
        students.remove(student);
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    public List<Student> searchStudents(String keyword) {
        return students.stream()
                .filter(s -> s.matches(keyword))
                .collect(Collectors.toList());
    }

    public List<Student> getStudentsByMajor(String major) {
        return students.stream()
                .filter(s -> s.getMajor().equalsIgnoreCase(major))
                .collect(Collectors.toList());
    }

    public double calculateAverageGPA() {
        return students.stream()
                .mapToDouble(Student::getGpa)
                .average()
                .orElse(0.0);
    }
}
