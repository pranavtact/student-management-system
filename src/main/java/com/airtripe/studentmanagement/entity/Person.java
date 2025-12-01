package main.java.com.airtripe.studentmanagement.entity;

/**
 * Abstract class Person - Demonstrates:
 * - Abstraction using abstract class
 * - Protected access modifier for inheritance
 * - Abstract methods for subclass implementation
 * - Common functionality for all Person types
 */
public abstract class Person {
    // Private instance variables - demonstrating encapsulation
    private String id;
    private String name;
    private String email;
    private String phoneNumber;
    
    // Protected variable - accessible to subclasses (demonstrates access modifiers)
    protected boolean isActive;
    
    // Package-private variable (default access) - accessible within same package
    long createdTimestamp;

    // Default constructor
    public Person() {
        this.isActive = true;
        this.createdTimestamp = System.currentTimeMillis();
    }

    // Parameterized constructor
    public Person(String id, String name, String email, String phoneNumber) {
        this();  // Call default constructor - constructor chaining
        this.id = id;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }
    
    // Abstract method - must be implemented by subclasses
    public abstract String getRole();
    
    // Abstract method for display
    public abstract void displayInfo();

    // Getter and Setter methods - demonstrating encapsulation
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    
    public boolean isActive() {
        return isActive;
    }
    
    public void setActive(boolean active) {
        this.isActive = active;
    }
    
    // Protected method - accessible to subclasses
    protected void validateContact() {
        if (email == null || email.isEmpty()) {
            throw new IllegalArgumentException("Email cannot be empty");
        }
    }

    @Override
    public String toString() {
        return "Person{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", isActive=" + isActive +
                '}';
    }
}
