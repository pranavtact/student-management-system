package main.java.com.airtripe.studentmanagement.interfaces;

/**
 * Interface for entities that can be searched
 * Demonstrates:
 * - Interface with abstract methods
 * - Java 8+ default methods in interfaces
 * - Static methods in interfaces
 */
public interface Searchable {
    
    /**
     * Check if the entity matches the given keyword
     * @param keyword the search keyword
     * @return true if matches, false otherwise
     */
    boolean matches(String keyword);
    
    /**
     * Default method (Java 8+ feature) - provides default implementation
     * This method can be overridden by implementing classes
     */
    default boolean matchesIgnoreCase(String keyword) {
        return matches(keyword.toLowerCase());
    }
    
    /**
     * Default method for partial matching
     */
    default boolean containsKeyword(String keyword) {
        if (keyword == null || keyword.isEmpty()) {
            return false;
        }
        return matches(keyword);
    }
    
    /**
     * Default method for matching multiple keywords
     */
    default boolean matchesAny(String... keywords) {
        for (String keyword : keywords) {
            if (matches(keyword)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Static method in interface (Java 8+ feature)
     * Utility method for validating search keywords
     */
    static boolean isValidKeyword(String keyword) {
        return keyword != null && !keyword.trim().isEmpty() && keyword.length() >= 2;
    }
    
    /**
     * Static utility method
     */
    static String normalizeKeyword(String keyword) {
        return keyword != null ? keyword.trim().toLowerCase() : "";
    }
}
