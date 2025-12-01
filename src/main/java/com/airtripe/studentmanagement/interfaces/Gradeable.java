package main.java.com.airtripe.studentmanagement.interfaces;

/**
 * Interface for entities that can be graded
 * Demonstrates:
 * - Multiple abstract methods
 * - Default methods (Java 8+)
 * - Static utility methods
 */
public interface Gradeable {
    
    /**
     * Assign a grade to the entity
     * @param grade the grade to assign
     */
    void assignGrade(String grade);
    
    /**
     * Calculate the grade point value
     * @return the grade point (0.0 - 4.0 scale)
     */
    double calculateGradePoint();
    
    /**
     * Default method - provides default implementation
     */
    default boolean isPassing() {
        return calculateGradePoint() >= 2.0;
    }
    
    /**
     * Default method for checking honor status
     */
    default boolean isHonors() {
        return calculateGradePoint() >= 3.5;
    }
    
    /**
     * Default method to get letter grade
     */
    default String getLetterGrade() {
        double gradePoint = calculateGradePoint();
        if (gradePoint >= 4.0) return "A";
        else if (gradePoint >= 3.7) return "A-";
        else if (gradePoint >= 3.3) return "B+";
        else if (gradePoint >= 3.0) return "B";
        else if (gradePoint >= 2.7) return "B-";
        else if (gradePoint >= 2.3) return "C+";
        else if (gradePoint >= 2.0) return "C";
        else if (gradePoint >= 1.7) return "C-";
        else if (gradePoint >= 1.0) return "D";
        else return "F";
    }
    
    /**
     * Static method in interface - utility for grade validation
     */
    static boolean isValidGrade(String grade) {
        if (grade == null) return false;
        String[] validGrades = {"A", "A-", "B+", "B", "B-", "C+", "C", "C-", "D", "F"};
        for (String validGrade : validGrades) {
            if (validGrade.equalsIgnoreCase(grade)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Static method to convert letter grade to grade point
     */
    static double gradeToPoint(String grade) {
        if (grade == null) return 0.0;
        switch (grade.toUpperCase()) {
            case "A": return 4.0;
            case "A-": return 3.7;
            case "B+": return 3.3;
            case "B": return 3.0;
            case "B-": return 2.7;
            case "C+": return 2.3;
            case "C": return 2.0;
            case "C-": return 1.7;
            case "D": return 1.0;
            case "F": return 0.0;
            default: return 0.0;
        }
    }
}
