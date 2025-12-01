package main.java.com.airtripe.studentmanagement.entity;

/**
 * GraduateStudent class - Demonstrates:
 * - Multilevel inheritance (Person → Student → GraduateStudent)
 * - Constructor chaining through inheritance hierarchy
 * - Method overriding at multiple levels
 * - super keyword usage
 * - this keyword for constructor chaining
 */
public class GraduateStudent extends Student {
    // Private instance variables specific to GraduateStudent
    private String researchArea;
    private String advisor;
    private String thesisTitle;
    private boolean thesisSubmitted;  // primitive: boolean
    
    // Static variable
    private static int totalGraduateStudents = 0;

    // Default constructor - demonstrates multilevel constructor chaining
    public GraduateStudent() {
        super();  // Calls Student's default constructor, which calls Person's
        this.thesisSubmitted = false;
        totalGraduateStudents++;
    }

    // Parameterized constructor with constructor chaining
    public GraduateStudent(String id, String name, String email, String phoneNumber,
                          String studentId, String major, int year, double gpa,
                          String researchArea, String advisor, String thesisTitle) {
        super(id, name, email, phoneNumber, studentId, major, year, gpa);
        this.researchArea = researchArea;
        this.advisor = advisor;
        this.thesisTitle = thesisTitle;
        this.thesisSubmitted = false;
        totalGraduateStudents++;
    }
    
    // Overloaded constructor
    public GraduateStudent(String id, String name, String email, String phoneNumber,
                          String studentId, String major, int year, double gpa,
                          String researchArea) {
        this(id, name, email, phoneNumber, studentId, major, year, gpa, 
             researchArea, null, null);  // Constructor chaining using this()
    }

    // Getter and Setter methods
    public String getResearchArea() {
        return researchArea;
    }

    public void setResearchArea(String researchArea) {
        this.researchArea = researchArea;
    }

    public String getAdvisor() {
        return advisor;
    }

    public void setAdvisor(String advisor) {
        this.advisor = advisor;
    }

    public String getThesisTitle() {
        return thesisTitle;
    }

    public void setThesisTitle(String thesisTitle) {
        this.thesisTitle = thesisTitle;
    }
    
    public boolean isThesisSubmitted() {
        return thesisSubmitted;
    }
    
    public void setThesisSubmitted(boolean thesisSubmitted) {
        this.thesisSubmitted = thesisSubmitted;
    }
    
    public static int getTotalGraduateStudents() {
        return totalGraduateStudents;
    }
    
    // Method overriding - overrides Student's getRole() which overrides Person's
    @Override
    public String getRole() {
        return "Graduate Student";
    }
    
    // Method overriding - provides specific implementation for graduate students
    @Override
    public void displayInfo() {
        // Calling parent's displayInfo using super
        super.displayInfo();
        System.out.println("Research Area: " + researchArea);
        System.out.println("Advisor: " + advisor);
        System.out.println("Thesis: " + thesisTitle);
        System.out.println("Thesis Submitted: " + thesisSubmitted);
    }
    
    // Method overloading
    public void submitThesis() {
        this.thesisSubmitted = true;
    }
    
    public void submitThesis(String thesisTitle) {
        this.thesisTitle = thesisTitle;
        this.thesisSubmitted = true;
    }
    
    public void submitThesis(String thesisTitle, boolean approved) {
        this.thesisTitle = thesisTitle;
        this.thesisSubmitted = approved;
    }
    
    // Method demonstrating access to protected members from grandparent class
    public void validateGraduateStudent() {
        super.validateContact();  // Calling protected method from Person class
        if (researchArea == null || researchArea.isEmpty()) {
            throw new IllegalArgumentException("Research area is required for graduate students");
        }
    }
    
    // Overriding matches() from Searchable interface (via Student)
    @Override
    public boolean matches(String keyword) {
        // Call parent implementation and add additional search criteria
        return super.matches(keyword) || 
               (researchArea != null && researchArea.toLowerCase().contains(keyword.toLowerCase())) ||
               (advisor != null && advisor.toLowerCase().contains(keyword.toLowerCase()));
    }

    // Method overriding - runtime polymorphism at multiple levels
    @Override
    public String toString() {
        return "GraduateStudent{" +
                "studentId='" + getStudentId() + '\'' +
                ", name='" + getName() + '\'' +
                ", major='" + getMajor() + '\'' +
                ", year=" + getYear() +
                ", gpa=" + getGpa() +
                ", researchArea='" + researchArea + '\'' +
                ", advisor='" + advisor + '\'' +
                ", thesisTitle='" + thesisTitle + '\'' +
                ", thesisSubmitted=" + thesisSubmitted +
                ", active=" + isActive +
                '}';
    }
}
