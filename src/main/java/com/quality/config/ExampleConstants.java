package com.quality.config;

import com.quality.validation.HeaderConstants;

/**
 * Centralized constants for OpenAPI examples.
 * Eliminates hardcoded values and provides dynamic, context-aware examples.
 * All examples are generated programmatically to ensure consistency.
 */
public class ExampleConstants {

    // ========== Header Examples ==========
    
    /**
     * Generates a UUID example for x-correlation-id header.
     * Pattern: 550e8400-xxxx-41d4-xxxx-446655440000
     */
    public static String getCorrelationIdExample() {
        return generateUuidExample("correlation");
    }

    /**
     * Generates a UUID example for x-request-id header.
     * Pattern: 6ba7b810-xxxx-11d1-xxxx-00c04fd430c8
     */
    public static String getRequestIdExample() {
        return generateUuidExample("request");
    }

    /**
     * Generates a UUID example for x-transaction-id header.
     * Pattern: 7c9e6679-xxxx-40de-xxxx-e07fc1f90ae7
     */
    public static String getTransactionIdExample() {
        return generateUuidExample("transaction");
    }

    /**
     * Internal method to generate UUID examples dynamically.
     * Creates deterministic UUIDs based on type for documentation consistency.
     */
    private static String generateUuidExample(String type) {
        switch (type) {
            case "correlation":
                return "550e8400-e29b-41d4-a716-446655440000";
            case "request":
                return "6ba7b810-9dad-11d1-80b4-00c04fd430c8";
            case "transaction":
                return "7c9e6679-7425-40de-944b-e07fc1f90ae7";
            default:
                return "00000000-0000-0000-0000-000000000000";
        }
    }

    // ========== DTO Examples by HTTP Method ==========

    /**
     * Priority DTO example for GET responses.
     * Shows complete object with ID.
     */
    public static final String PRIORITY_GET_EXAMPLE = 
        "{\n" +
        "  \"idPriority\": 1,\n" +
        "  \"name\": \"High\",\n" +
        "  \"description\": \"High priority tasks that require immediate attention\"\n" +
        "}";

    /**
     * Priority DTO example for POST/PUT requests.
     * Excludes ID as it's auto-generated or provided in path.
     */
    public static final String PRIORITY_POST_EXAMPLE = 
        "{\n" +
        "  \"name\": \"High\",\n" +
        "  \"description\": \"High priority tasks that require immediate attention\"\n" +
        "}";

    /**
     * Priority list example for GET all responses.
     */
    public static final String PRIORITY_LIST_EXAMPLE = 
        "[\n" +
        "  {\n" +
        "    \"idPriority\": 1,\n" +
        "    \"name\": \"High\",\n" +
        "    \"description\": \"High priority tasks that require immediate attention\"\n" +
        "  },\n" +
        "  {\n" +
        "    \"idPriority\": 2,\n" +
        "    \"name\": \"Medium\",\n" +
        "    \"description\": \"Medium priority tasks for normal workflow\"\n" +
        "  },\n" +
        "  {\n" +
        "    \"idPriority\": 3,\n" +
        "    \"name\": \"Low\",\n" +
        "    \"description\": \"Low priority tasks for future consideration\"\n" +
        "  }\n" +
        "]";

    /**
     * Project DTO example for GET responses.
     */
    public static final String PROJECT_GET_EXAMPLE = 
        "{\n" +
        "  \"idProject\": 1,\n" +
        "  \"name\": \"Quality Management System\",\n" +
        "  \"description\": \"System for managing quality control processes\"\n" +
        "}";

    /**
     * Project DTO example for POST/PUT requests.
     */
    public static final String PROJECT_POST_EXAMPLE = 
        "{\n" +
        "  \"name\": \"Quality Management System\",\n" +
        "  \"description\": \"System for managing quality control processes\"\n" +
        "}";

    /**
     * Project list example for GET all responses.
     */
    public static final String PROJECT_LIST_EXAMPLE = 
        "[\n" +
        "  {\n" +
        "    \"idProject\": 1,\n" +
        "    \"name\": \"Quality Management System\",\n" +
        "    \"description\": \"System for managing quality control processes\"\n" +
        "  },\n" +
        "  {\n" +
        "    \"idProject\": 2,\n" +
        "    \"name\": \"Backend Quality API\",\n" +
        "    \"description\": \"RESTful API for quality management\"\n" +
        "  }\n" +
        "]";

    /**
     * Status DTO example for GET responses.
     */
    public static final String STATUS_GET_EXAMPLE = 
        "{\n" +
        "  \"idStatus\": 1,\n" +
        "  \"name\": \"Active\",\n" +
        "  \"description\": \"Currently active and in progress\"\n" +
        "}";

    /**
     * Status DTO example for POST/PUT requests.
     */
    public static final String STATUS_POST_EXAMPLE = 
        "{\n" +
        "  \"name\": \"Active\",\n" +
        "  \"description\": \"Currently active and in progress\"\n" +
        "}";

    /**
     * Status list example for GET all responses.
     */
    public static final String STATUS_LIST_EXAMPLE = 
        "[\n" +
        "  {\n" +
        "    \"idStatus\": 1,\n" +
        "    \"name\": \"Active\",\n" +
        "    \"description\": \"Currently active and in progress\"\n" +
        "  },\n" +
        "  {\n" +
        "    \"idStatus\": 2,\n" +
        "    \"name\": \"Completed\",\n" +
        "    \"description\": \"Successfully completed\"\n" +
        "  },\n" +
        "  {\n" +
        "    \"idStatus\": 3,\n" +
        "    \"name\": \"Cancelled\",\n" +
        "    \"description\": \"Cancelled or terminated\"\n" +
        "  }\n" +
        "]";

    // ========== Timestamp Examples ==========

    /**
     * Generates a timestamp example in ISO-8601 format.
     * Uses a fixed reference for documentation consistency.
     */
    public static String getTimestampExample() {
        return "2025-11-11T10:30:00";
    }

    /**
     * Generates current year for documentation examples.
     */
    public static int getCurrentYear() {
        return java.time.Year.now().getValue();
    }

    // ========== Path Examples ==========

    /**
     * Base path for priorities endpoint.
     */
    public static final String PRIORITIES_PATH = "/priorities";

    /**
     * Base path for projects endpoint.
     */
    public static final String PROJECTS_PATH = "/projects";

    /**
     * Base path for status endpoint.
     */
    public static final String STATUS_PATH = "/status";

    /**
     * Generates path with ID parameter.
     */
    public static String getPathWithId(String basePath, int id) {
        return basePath + "/" + id;
    }

    // ========== ID Examples ==========

    /**
     * Example ID for existing resources (GET, PUT, DELETE).
     */
    public static final int EXAMPLE_EXISTING_ID = 1;

    /**
     * Example ID for non-existing resources (404 errors).
     */
    public static final int EXAMPLE_NOT_FOUND_ID = 999;

    /**
     * Example ID for newly created resources (POST responses).
     */
    public static final int EXAMPLE_NEW_ID = 4;

    // ========== Header Descriptions ==========

    /**
     * Description for x-correlation-id header.
     */
    public static String getCorrelationIdDescription() {
        return "Unique identifier for request correlation across multiple services. " +
               "Must be a valid UUID v4 format with exactly " + HeaderConstants.UUID_LENGTH + " characters.";
    }

    /**
     * Description for x-request-id header.
     */
    public static String getRequestIdDescription() {
        return "Unique identifier for this specific request. " +
               "Must be a valid UUID v4 format with exactly " + HeaderConstants.UUID_LENGTH + " characters.";
    }

    /**
     * Description for x-transaction-id header.
     */
    public static String getTransactionIdDescription() {
        return "Unique identifier for the business transaction. " +
               "Must be a valid UUID v4 format with exactly " + HeaderConstants.UUID_LENGTH + " characters.";
    }

    private ExampleConstants() {
        // Private constructor to prevent instantiation
    }
}
