package com.example.studentmanagement.util;

import java.util.regex.Pattern;

/**
 * Utility class for validation operations
 * Provides methods for validating student data
 */
public class ValidationUtil {
    
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
        "^[A-Za-z0-9+_.-]+@(.+)$"
    );
    
    private static final int MIN_NAME_LENGTH = 2;
    private static final int MAX_NAME_LENGTH = 255;
    private static final int MIN_COURSE_LENGTH = 2;
    private static final int MAX_COURSE_LENGTH = 255;

    /**
     * Validates email format
     * @param email Email to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email).matches();
    }

    /**
     * Validates name field
     * @param name Name to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidName(String name) {
        if (name == null) {
            return false;
        }
        String trimmed = name.trim();
        return trimmed.length() >= MIN_NAME_LENGTH && trimmed.length() <= MAX_NAME_LENGTH;
    }

    /**
     * Validates course field
     * @param course Course to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidCourse(String course) {
        if (course == null) {
            return false;
        }
        String trimmed = course.trim();
        return trimmed.length() >= MIN_COURSE_LENGTH && trimmed.length() <= MAX_COURSE_LENGTH;
    }

    /**
     * Trims and normalizes string input
     * @param input String to normalize
     * @return Normalized string
     */
    public static String normalize(String input) {
        if (input == null) {
            return "";
        }
        return input.trim();
    }

    /**
     * Checks if string is null or empty
     * @param str String to check
     * @return true if null or empty, false otherwise
     */
    public static boolean isEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }
}
