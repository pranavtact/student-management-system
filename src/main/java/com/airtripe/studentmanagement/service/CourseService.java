package main.java.com.airtripe.studentmanagement.service;

import main.java.com.airtripe.studentmanagement.entity.Course;
import main.java.com.airtripe.studentmanagement.exception.InvalidDataException;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class CourseService {
    private List<Course> courses;

    public CourseService() {
        this.courses = new ArrayList<>();
    }

    public void addCourse(Course course) throws InvalidDataException {
        if (course.getCourseId() == null || course.getCourseId().isEmpty()) {
            throw new InvalidDataException("Course ID cannot be empty");
        }
        if (course.getCredits() <= 0) {
            throw new InvalidDataException("Credits must be positive");
        }
        courses.add(course);
    }

    public Course getCourseById(String courseId) throws InvalidDataException {
        return courses.stream()
                .filter(c -> c.getCourseId().equals(courseId))
                .findFirst()
                .orElseThrow(() -> new InvalidDataException("Course with ID " + courseId + " not found"));
    }

    public void updateCourse(Course course) throws InvalidDataException {
        Course existing = getCourseById(course.getCourseId());
        int index = courses.indexOf(existing);
        courses.set(index, course);
    }

    public void deleteCourse(String courseId) throws InvalidDataException {
        Course course = getCourseById(courseId);
        courses.remove(course);
    }

    public List<Course> getAllCourses() {
        return new ArrayList<>(courses);
    }

    public List<Course> searchCourses(String keyword) {
        return courses.stream()
                .filter(c -> c.matches(keyword))
                .collect(Collectors.toList());
    }

    public List<Course> getAvailableCourses() {
        return courses.stream()
                .filter(c -> c.getAvailableSeats() > 0)
                .collect(Collectors.toList());
    }

    public List<Course> getCoursesByInstructor(String instructor) {
        return courses.stream()
                .filter(c -> c.getInstructor().equalsIgnoreCase(instructor))
                .collect(Collectors.toList());
    }
}
