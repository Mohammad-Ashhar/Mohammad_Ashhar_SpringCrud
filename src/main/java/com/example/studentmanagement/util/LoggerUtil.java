package com.example.studentmanagement.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Centralized logging utility for the application
 * Provides convenient methods for logging operations
 */
public class LoggerUtil {
    
    private static final Logger logger = LoggerFactory.getLogger(LoggerUtil.class);

    /**
     * Logs student creation
     * @param studentName Name of created student
     * @param studentId ID of created student
     */
    public static void logStudentCreated(String studentName, Long studentId) {
        logger.info("Student created successfully - ID: {}, Name: {}", studentId, studentName);
    }

    /**
     * Logs student update
     * @param studentId ID of updated student
     * @param studentName Name of student
     */
    public static void logStudentUpdated(Long studentId, String studentName) {
        logger.info("Student updated successfully - ID: {}, Name: {}", studentId, studentName);
    }

    /**
     * Logs student deletion
     * @param studentId ID of deleted student
     */
    public static void logStudentDeleted(Long studentId) {
        logger.info("Student deleted successfully - ID: {}", studentId);
    }

    /**
     * Logs when student not found
     * @param studentId ID of student not found
     */
    public static void logStudentNotFound(Long studentId) {
        logger.warn("Student not found - ID: {}", studentId);
    }

    /**
     * Logs database error
     * @param operation Operation that failed
     * @param error Error message
     */
    public static void logDatabaseError(String operation, String error) {
        logger.error("Database error during {} - Error: {}", operation, error);
    }

    /**
     * Logs validation error
     * @param field Field that failed validation
     * @param reason Reason for failure
     */
    public static void logValidationError(String field, String reason) {
        logger.warn("Validation error - Field: {}, Reason: {}", field, reason);
    }

    /**
     * Logs fetching all students
     * @param count Number of students fetched
     */
    public static void logFetchedStudents(int count) {
        logger.info("Fetched all students - Count: {}", count);
    }
}
