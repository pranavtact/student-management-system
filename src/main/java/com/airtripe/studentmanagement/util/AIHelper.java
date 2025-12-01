package main.java.com.airtripe.studentmanagement.util;

import main.java.com.airtripe.studentmanagement.entity.Student;
import main.java.com.airtripe.studentmanagement.entity.Course;
import java.util.List;
import java.util.stream.Collectors;

/**
 * AI Helper class for intelligent recommendations and predictions
 * This is a bonus feature that provides smart suggestions
 */
public class AIHelper {

    /**
     * Recommends courses for a student based on their major and current year
     */
    public static List<Course> recommendCourses(Student student, List<Course> allCourses) {
        String major = student.getMajor().toLowerCase();
        int year = student.getYear();

        return allCourses.stream()
                .filter(course -> course.getAvailableSeats() > 0)
                .filter(course -> isCourseRelevant(course, major, year))
                .limit(5)
                .collect(Collectors.toList());
    }

    private static boolean isCourseRelevant(Course course, String major, int year) {
        String courseName = course.getCourseName().toLowerCase();
        
        // Basic logic to match courses with major
        if (courseName.contains(major)) {
            return true;
        }

        // Recommend foundational courses for early years
        if (year <= 2 && (courseName.contains("introduction") || 
                          courseName.contains("fundamentals") ||
                          courseName.contains("101"))) {
            return true;
        }

        // Recommend advanced courses for later years
        if (year >= 3 && (courseName.contains("advanced") || 
                          courseName.contains("senior") ||
                          courseName.contains("capstone"))) {
            return true;
        }

        return false;
    }

    /**
     * Predicts if a student is at risk based on GPA
     */
    public static boolean isAtRisk(Student student) {
        return student.getGpa() < 2.0;
    }

    /**
     * Provides performance feedback based on GPA
     */
    public static String getPerformanceFeedback(double gpa) {
        if (gpa >= 3.7) {
            return "Excellent! Keep up the outstanding work!";
        } else if (gpa >= 3.0) {
            return "Good performance. Continue your efforts!";
        } else if (gpa >= 2.5) {
            return "Satisfactory. Consider study groups or tutoring.";
        } else if (gpa >= 2.0) {
            return "Below average. Academic support recommended.";
        } else {
            return "At risk. Immediate intervention needed.";
        }
    }

    /**
     * Estimates workload for a student based on enrolled courses
     */
    public static String estimateWorkload(int totalCredits) {
        if (totalCredits < 12) {
            return "Light workload";
        } else if (totalCredits <= 15) {
            return "Normal workload";
        } else if (totalCredits <= 18) {
            return "Heavy workload";
        } else {
            return "Overloaded - consider reducing courses";
        }
    }

    /**
     * Suggests study time per week based on enrolled credits
     */
    public static int suggestStudyHours(int totalCredits) {
        // General rule: 2-3 hours of study per credit hour
        return totalCredits * 3;
    }
}
