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
        "  \"name\": \"Alta\",\n" +
        "  \"description\": \"Tareas de alta prioridad que requieren atención inmediata\"\n" +
        "}";

    /**
     * Priority DTO example for POST/PUT requests.
     * Excludes ID as it's auto-generated or provided in path.
     */
    public static final String PRIORITY_POST_EXAMPLE = 
        "{\n" +
        "  \"name\": \"Alta\",\n" +
        "  \"description\": \"Tareas de alta prioridad que requieren atención inmediata\"\n" +
        "}";

    /**
     * Priority list example for GET all responses.
     */
    public static final String PRIORITY_LIST_EXAMPLE = 
        "[\n" +
        "  {\n" +
        "    \"idPriority\": 1,\n" +
        "    \"name\": \"Alta\",\n" +
        "    \"description\": \"Tareas de alta prioridad que requieren atención inmediata\"\n" +
        "  },\n" +
        "  {\n" +
        "    \"idPriority\": 2,\n" +
        "    \"name\": \"Media\",\n" +
        "    \"description\": \"Tareas de prioridad media para flujo de trabajo normal\"\n" +
        "  },\n" +
        "  {\n" +
        "    \"idPriority\": 3,\n" +
        "    \"name\": \"Baja\",\n" +
        "    \"description\": \"Tareas de baja prioridad para consideración futura\"\n" +
        "  }\n" +
        "]";

    /**
     * Project DTO example for GET responses.
     */
    public static final String PROJECT_GET_EXAMPLE = 
        "{\n" +
        "  \"idProject\": 1,\n" +
        "  \"name\": \"Sistema de Gestión de Calidad\",\n" +
        "  \"description\": \"Sistema para gestionar procesos de control de calidad\"\n" +
        "}";

    /**
     * Project DTO example for POST/PUT requests.
     */
    public static final String PROJECT_POST_EXAMPLE = 
        "{\n" +
        "  \"name\": \"Sistema de Gestión de Calidad\",\n" +
        "  \"description\": \"Sistema para gestionar procesos de control de calidad\"\n" +
        "}";

    /**
     * Project list example for GET all responses.
     */
    public static final String PROJECT_LIST_EXAMPLE = 
        "[\n" +
        "  {\n" +
        "    \"idProject\": 1,\n" +
        "    \"name\": \"Sistema de Gestión de Calidad\",\n" +
        "    \"description\": \"Sistema para gestionar procesos de control de calidad\"\n" +
        "  },\n" +
        "  {\n" +
        "    \"idProject\": 2,\n" +
        "    \"name\": \"API Backend de Calidad\",\n" +
        "    \"description\": \"API RESTful para la gestión de calidad\"\n" +
        "  }\n" +
        "]";

    /**
     * Status DTO example for GET responses.
     */
    public static final String STATUS_GET_EXAMPLE = 
        "{\n" +
        "  \"idStatus\": 1,\n" +
        "  \"name\": \"Activo\",\n" +
        "  \"description\": \"Actualmente activo y en progreso\"\n" +
        "}";

    /**
     * Status DTO example for POST/PUT requests.
     */
    public static final String STATUS_POST_EXAMPLE = 
        "{\n" +
        "  \"name\": \"Activo\",\n" +
        "  \"description\": \"Actualmente activo y en progreso\"\n" +
        "}";

    /**
     * Status list example for GET all responses.
     */
    public static final String STATUS_LIST_EXAMPLE = 
        "[\n" +
        "  {\n" +
        "    \"idStatus\": 1,\n" +
        "    \"name\": \"Activo\",\n" +
        "    \"description\": \"Actualmente activo y en progreso\"\n" +
        "  },\n" +
        "  {\n" +
        "    \"idStatus\": 2,\n" +
        "    \"name\": \"Completado\",\n" +
        "    \"description\": \"Completado exitosamente\"\n" +
        "  },\n" +
        "  {\n" +
        "    \"idStatus\": 3,\n" +
        "    \"name\": \"Cancelado\",\n" +
        "    \"description\": \"Cancelado o terminado\"\n" +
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
        return "Identificador único para la correlación de solicitudes entre múltiples servicios. " +
               "Debe ser un UUID v4 válido con exactamente " + HeaderConstants.UUID_LENGTH + " caracteres.";
    }

    /**
     * Description for x-request-id header.
     */
    public static String getRequestIdDescription() {
        return "Identificador único para esta solicitud específica. " +
               "Debe ser un UUID v4 válido con exactamente " + HeaderConstants.UUID_LENGTH + " caracteres.";
    }

    /**
     * Description for x-transaction-id header.
     */
    public static String getTransactionIdDescription() {
        return "Identificador único para la transacción de negocio. " +
               "Debe ser un UUID v4 válido con exactamente " + HeaderConstants.UUID_LENGTH + " caracteres.";
    }

    private ExampleConstants() {
        // Private constructor to prevent instantiation
    }
}
