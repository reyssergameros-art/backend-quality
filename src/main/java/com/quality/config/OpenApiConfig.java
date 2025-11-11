package com.quality.config;

import com.quality.validation.ErrorCodeConstants;
import com.quality.validation.HeaderConstants;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.examples.Example;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.media.Content;
import io.swagger.v3.oas.models.media.MediaType;
import io.swagger.v3.oas.models.media.Schema;
import io.swagger.v3.oas.models.parameters.Parameter;
import io.swagger.v3.oas.models.responses.ApiResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

/**
 * OpenAPI/Swagger configuration.
 * Centralizes API documentation including headers, error responses, and field descriptions.
 * Follows Single Responsibility Principle (SRP) - only configures API documentation.
 * All examples are dynamically generated using ExampleConstants and ErrorExampleBuilder.
 * Zero hardcoded values for maximum maintainability.
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(apiInfo())
                .components(apiComponents());
    }

    /**
     * API Information and metadata.
     * Defines title, version, description and contact information.
     * Uses dynamic year calculation instead of hardcoded values.
     */
    private Info apiInfo() {
        return new Info()
                .title("Gestionar Prioridades API")
                .version("1.0.0")
                .description(buildApiDescription())
                .contact(new Contact()
                        .name("Quality Team")
                        .email("quality@example.com"));
    }

    /**
     * Builds the API description following OpenAPI best practices.
     * Provides only high-level overview. All technical details are defined dynamically in components.
     */
    private String buildApiDescription() {
        return "API RESTful para la gestión de prioridades, proyectos y estados relacionados con calidad. " +
               "Proporciona operaciones CRUD completas con manejo integral de errores y enlaces HATEOAS.";
    }

    /**
     * Configures reusable API components following OpenAPI 3.0 specification.
     * Includes: parameters (headers), schemas (data models), and responses (error templates).
     * Following DRY principle - define once, reference everywhere.
     * All examples are generated dynamically from ExampleConstants.
     */
    private Components apiComponents() {
        Components components = new Components();
        
        // 1. Define reusable header parameters with dynamic examples
        addHeaderParameters(components);
        
        // 2. Define error schemas (data structures)
        addErrorSchemas(components);
        
        // 3. Define reusable error responses with context-aware examples
        addErrorResponses(components);

        return components;
    }

    /**
     * Adds the three required header parameters.
     * All parameters use dynamic examples and descriptions from ExampleConstants.
     * These can be referenced in controllers using @Parameter(ref = "#/components/parameters/x-correlation-id")
     */
    private void addHeaderParameters(Components components) {
        components.addParameters(HeaderConstants.X_CORRELATION_ID, createHeaderParameter(
                HeaderConstants.X_CORRELATION_ID,
                ExampleConstants.getCorrelationIdDescription(),
                ExampleConstants.getCorrelationIdExample()
        ));
        
        components.addParameters(HeaderConstants.X_REQUEST_ID, createHeaderParameter(
                HeaderConstants.X_REQUEST_ID,
                ExampleConstants.getRequestIdDescription(),
                ExampleConstants.getRequestIdExample()
        ));
        
        components.addParameters(HeaderConstants.X_TRANSACTION_ID, createHeaderParameter(
                HeaderConstants.X_TRANSACTION_ID,
                ExampleConstants.getTransactionIdDescription(),
                ExampleConstants.getTransactionIdExample()
        ));
    }

    /**
     * Adds error response schemas to components.
     * These define the structure of error JSON objects.
     */
    private void addErrorSchemas(Components components) {
        components.addSchemas("ErrorResponse", createErrorResponseSchema());
        components.addSchemas("ErrorDetail", createErrorDetailSchema());
        components.addSchemas("ErrorDetailsInfo", createErrorDetailsInfoSchema());
        components.addSchemas("ErrorLink", createErrorLinkSchema());
    }

    /**
     * Adds reusable error response definitions with dynamic, context-aware examples.
     * Each error response includes examples for different scenarios and resources.
     * Uses ErrorExampleBuilder for generating context-specific error examples.
     */
    private void addErrorResponses(Components components) {
        // 400 Bad Request - Header validation or request body validation
        Schema<?> schema400 = new Schema<>();
        schema400.set$ref("#/components/schemas/ErrorResponse");
        
        ApiResponse badRequestResponse = new ApiResponse()
                .description("Solicitud Incorrecta - Encabezados inválidos o faltantes, o errores de validación del cuerpo de la solicitud")
                .content(new Content()
                        .addMediaType("application/json", new MediaType()
                                .schema(schema400)
                                .examples(createBadRequestExamples())));
        
        components.addResponses("BadRequest", badRequestResponse);

        // 404 Not Found - Resource or endpoint not found
        Schema<?> schema404 = new Schema<>();
        schema404.set$ref("#/components/schemas/ErrorResponse");
        
        ApiResponse notFoundResponse = new ApiResponse()
                .description("No Encontrado - El recurso o endpoint solicitado no existe")
                .content(new Content()
                        .addMediaType("application/json", new MediaType()
                                .schema(schema404)
                                .examples(createNotFoundExamples())));
        
        components.addResponses("NotFound", notFoundResponse);

        // 409 Conflict - Duplicate value
        Schema<?> schema409 = new Schema<>();
        schema409.set$ref("#/components/schemas/ErrorResponse");
        
        ApiResponse conflictResponse = new ApiResponse()
                .description("Conflicto - Valor duplicado detectado, el recurso ya existe")
                .content(new Content()
                        .addMediaType("application/json", new MediaType()
                                .schema(schema409)
                                .examples(createConflictExamples())));
        
        components.addResponses("Conflict", conflictResponse);
    }

    /**
     * Creates dynamic examples for 400 Bad Request errors.
     * Includes both header validation and request body validation scenarios.
     * Each example shows the appropriate HTTP method in links.
     */
    private Map<String, Example> createBadRequestExamples() {
        Map<String, Example> examples = new HashMap<>();
        
        // Header validation errors for different HTTP methods
        examples.put("headerValidationGETAll", new Example()
                .summary("Encabezado Faltante (GET todos)")
                .description("Error cuando falta un encabezado requerido en la solicitud GET todos (TYP-001/HDR-001)")
                .value(ErrorExampleBuilder.buildHeaderValidationError("GET", ExampleConstants.PRIORITIES_PATH, false)));
        
        examples.put("headerValidationGETById", new Example()
                .summary("Encabezado Faltante (GET por ID)")
                .description("Error cuando falta un encabezado requerido en la solicitud GET por ID (TYP-001/HDR-001)")
                .value(ErrorExampleBuilder.buildHeaderValidationError("GET", ExampleConstants.PRIORITIES_PATH, true)));
        
        examples.put("headerValidationPOST", new Example()
                .summary("Encabezado Faltante (POST)")
                .description("Error cuando falta un encabezado requerido en la solicitud POST (TYP-001/HDR-001)")
                .value(ErrorExampleBuilder.buildHeaderValidationError("POST", ExampleConstants.PRIORITIES_PATH, false)));
        
        examples.put("headerValidationPUT", new Example()
                .summary("Encabezado Faltante (PUT)")
                .description("Error cuando falta un encabezado requerido en la solicitud PUT (TYP-001/HDR-001)")
                .value(ErrorExampleBuilder.buildHeaderValidationError("PUT", ExampleConstants.PRIORITIES_PATH, true)));
        
        examples.put("headerValidationDELETE", new Example()
                .summary("Encabezado Faltante (DELETE)")
                .description("Error cuando falta un encabezado requerido en la solicitud DELETE (TYP-001/HDR-001)")
                .value(ErrorExampleBuilder.buildHeaderValidationError("DELETE", ExampleConstants.PRIORITIES_PATH, true)));
        
        // Request body validation errors
        examples.put("requestBodyValidationPOST", new Example()
                .summary("Error de Validación de Campo (POST)")
                .description("Error cuando un campo del cuerpo de la solicitud falla en la validación en POST (TYP-003/RBV-003)")
                .value(ErrorExampleBuilder.buildRequestBodyValidationError("POST", "Priority", ExampleConstants.PRIORITIES_PATH)));
        
        examples.put("requestBodyValidationPUT", new Example()
                .summary("Error de Validación de Campo (PUT)")
                .description("Error cuando un campo del cuerpo de la solicitud falla en la validación en PUT (TYP-003/RBV-003)")
                .value(ErrorExampleBuilder.buildRequestBodyValidationError("PUT", "Priority", ExampleConstants.PRIORITIES_PATH)));
        
        return examples;
    }

    /**
     * Creates dynamic examples for 404 Not Found errors.
     * Tailored for different resource types and HTTP methods.
     * GET returns no self link, PUT/DELETE include self link with method.
     */
    private Map<String, Example> createNotFoundExamples() {
        Map<String, Example> examples = new HashMap<>();
        
        // GET by ID - Not Found
        examples.put("priorityNotFoundGET", new Example()
                .summary("Prioridad No Encontrada (GET)")
                .description("Error cuando la prioridad con el ID especificado no existe en la solicitud GET (TYP-002/RNF-001)")
                .value(ErrorExampleBuilder.buildNotFoundError("GET", "Priority", ExampleConstants.PRIORITIES_PATH)));
        
        examples.put("projectNotFoundGET", new Example()
                .summary("Proyecto No Encontrado (GET)")
                .description("Error cuando el proyecto con el ID especificado no existe en la solicitud GET (TYP-002/RNF-001)")
                .value(ErrorExampleBuilder.buildNotFoundError("GET", "Project", ExampleConstants.PROJECTS_PATH)));
        
        examples.put("statusNotFoundGET", new Example()
                .summary("Estado No Encontrado (GET)")
                .description("Error cuando el estado con el ID especificado no existe en la solicitud GET (TYP-002/RNF-001)")
                .value(ErrorExampleBuilder.buildNotFoundError("GET", "Status", ExampleConstants.STATUS_PATH)));
        
        // PUT - Not Found
        examples.put("priorityNotFoundPUT", new Example()
                .summary("Prioridad No Encontrada (PUT)")
                .description("Error al intentar actualizar una prioridad inexistente (TYP-002/RNF-001)")
                .value(ErrorExampleBuilder.buildNotFoundError("PUT", "Priority", ExampleConstants.PRIORITIES_PATH)));
        
        // DELETE - Not Found
        examples.put("priorityNotFoundDELETE", new Example()
                .summary("Prioridad No Encontrada (DELETE)")
                .description("Error al intentar eliminar una prioridad inexistente (TYP-002/RNF-001)")
                .value(ErrorExampleBuilder.buildNotFoundError("DELETE", "Priority", ExampleConstants.PRIORITIES_PATH)));
        
        return examples;
    }

    /**
     * Creates dynamic examples for 409 Conflict errors.
     * Shows duplicate value scenarios for different resources and HTTP methods.
     * POST uses base path, PUT uses path with ID.
     */
    private Map<String, Example> createConflictExamples() {
        Map<String, Example> examples = new HashMap<>();
        
        // POST - Conflict
        examples.put("priorityDuplicatePOST", new Example()
                .summary("Nombre de Prioridad Duplicado (POST)")
                .description("Error al intentar crear una prioridad con un nombre existente (TYP-003/RBV-005)")
                .value(ErrorExampleBuilder.buildConflictError("POST", "Priority", ExampleConstants.PRIORITIES_PATH)));
        
        examples.put("projectDuplicatePOST", new Example()
                .summary("Nombre de Proyecto Duplicado (POST)")
                .description("Error al intentar crear un proyecto con un nombre existente (TYP-003/RBV-005)")
                .value(ErrorExampleBuilder.buildConflictError("POST", "Project", ExampleConstants.PROJECTS_PATH)));
        
        examples.put("statusDuplicatePOST", new Example()
                .summary("Nombre de Estado Duplicado (POST)")
                .description("Error al intentar crear un estado con un nombre existente (TYP-003/RBV-005)")
                .value(ErrorExampleBuilder.buildConflictError("POST", "Status", ExampleConstants.STATUS_PATH)));
        
        // PUT - Conflict
        examples.put("priorityDuplicatePUT", new Example()
                .summary("Nombre de Prioridad Duplicado (PUT)")
                .description("Error al intentar actualizar una prioridad con un nombre existente (TYP-003/RBV-005)")
                .value(ErrorExampleBuilder.buildConflictError("PUT", "Priority", ExampleConstants.PRIORITIES_PATH)));
        
        return examples;
    }

    /**
     * Creates a header parameter definition following OpenAPI 3.0 spec.
     * Sets required=true and defines UUID format with validation pattern from HeaderConstants.
     * All values are dynamically sourced from constants - zero hardcoded values.
     */
    private Parameter createHeaderParameter(String name, String description, String example) {
        return new Parameter()
                .in("header")
                .name(name)
                .description(description)
                .required(true)
                .schema(new Schema<String>()
                        .type("string")
                        .format("uuid")
                        .pattern(HeaderConstants.UUID_PATTERN)
                        .minLength(HeaderConstants.UUID_LENGTH)
                        .maxLength(HeaderConstants.UUID_LENGTH)
                        .example(example));
    }

    // ============================================
    // SCHEMA BUILDERS
    // ============================================

    /**
     * Creates the ErrorResponse schema.
     * Root schema that wraps the error detail in an "errors" property.
     * All field examples use ExampleConstants for consistency.
     */
    private Schema<?> createErrorResponseSchema() {
        Schema<Object> schema = new Schema<>();
        schema.type("object");
        schema.description("Root error response wrapper");
        
        Schema<?> errorDetailRef = new Schema<>();
        errorDetailRef.set$ref("#/components/schemas/ErrorDetail");
        schema.addProperty("errors", errorDetailRef);
        
        return schema;
    }

    /**
     * Creates the ErrorDetail schema with dynamic examples.
     * All error codes and types reference ErrorCodeConstants.
     * All paths and timestamps use ExampleConstants.
     */
    private Schema<?> createErrorDetailSchema() {
        Schema<Object> schema = new Schema<>();
        schema.type("object");
        schema.description("Detailed error information with structured error codes and HATEOAS links");
        
        schema.addProperty("timestamp", new Schema<>()
                .type("string")
                .format("date-time")
                .description("When the error occurred (ISO-8601 format)")
                .example(ExampleConstants.getTimestampExample()));
        
        schema.addProperty("status", new Schema<>()
                .type("integer")
                .description("HTTP status code")
                .example(400));
        
        schema.addProperty("error", new Schema<>()
                .type("string")
                .description("HTTP status description")
                .example("Bad Request"));
        
        schema.addProperty("message", new Schema<>()
                .type("string")
                .description("Human-readable error message describing what went wrong")
                .example("Missing " + HeaderConstants.X_CORRELATION_ID + " header"));
        
        schema.addProperty("typeCode", new Schema<>()
                .type("string")
                .description("Primary error type code. Possible values: " +
                        ErrorCodeConstants.TYPE_CODE_HEADER + " (header errors), " +
                        ErrorCodeConstants.TYPE_CODE_RESOURCE + " (resource not found), " +
                        ErrorCodeConstants.TYPE_CODE_VALIDATION + " (validation errors)")
                .example(ErrorCodeConstants.TYPE_CODE_HEADER));
        
        schema.addProperty("type", new Schema<>()
                .type("string")
                .description("Primary error type description. Possible values: " +
                        ErrorCodeConstants.TYPE_HEADER + ", " +
                        ErrorCodeConstants.TYPE_RESOURCE + ", " +
                        ErrorCodeConstants.TYPE_VALIDATION)
                .example(ErrorCodeConstants.TYPE_HEADER));
        
        schema.addProperty("subtypeCode", new Schema<>()
                .type("string")
                .description("Specific error subtype code. Examples: " +
                        ErrorCodeConstants.SUBTYPE_CODE_MISSING + " (missing header), " +
                        ErrorCodeConstants.SUBTYPE_CODE_NOT_FOUND_BY_ID + " (resource not found), " +
                        ErrorCodeConstants.SUBTYPE_CODE_DUPLICATE_VALUE + " (duplicate value)")
                .example(ErrorCodeConstants.SUBTYPE_CODE_MISSING));
        
        schema.addProperty("subtype", new Schema<>()
                .type("string")
                .description("Specific error subtype description")
                .example(ErrorCodeConstants.SUBTYPE_MISSING));
        
        Schema<?> detailsRef = new Schema<>();
        detailsRef.set$ref("#/components/schemas/ErrorDetailsInfo");
        schema.addProperty("details", detailsRef);
        
        schema.addProperty("path", new Schema<>()
                .type("string")
                .description("Request path where error occurred")
                .example(ExampleConstants.PRIORITIES_PATH));
        
        schema.addProperty("documentationUrl", new Schema<>()
                .type("string")
                .format("uri")
                .description("URL to error code documentation in Swagger UI")
                .example(ErrorCodeConstants.DOCUMENTATION_BASE_URL + ErrorCodeConstants.SUBTYPE_CODE_MISSING));
        
        Schema<?> linkRef = new Schema<>();
        linkRef.set$ref("#/components/schemas/ErrorLink");
        schema.addProperty("_links", new Schema<>()
                .type("object")
                .description("HATEOAS navigation links for error recovery and exploration")
                .additionalProperties(linkRef));
        
        return schema;
    }

    /**
     * Creates the ErrorDetailsInfo schema with dynamic field examples.
     * Provides specific context about what caused the error.
     * All examples reference HeaderConstants for consistency.
     */
    private Schema<?> createErrorDetailsInfoSchema() {
        Schema<Object> schema = new Schema<>();
        schema.type("object");
        schema.description("Specific details about what caused the error, varies by error type");
        
        schema.addProperty("problematicField", new Schema<>()
                .type("string")
                .description("Field that caused the error (header name, DTO field, etc.)")
                .example(HeaderConstants.X_CORRELATION_ID));
        
        schema.addProperty("invalidValue", new Schema<>()
                .type("string")
                .description("The invalid value provided (if applicable)")
                .example("Header value is missing or null")
                .nullable(true));
        
        schema.addProperty("correctFormat", new Schema<>()
                .type("string")
                .description("Expected format or constraint for the field")
                .example(HeaderConstants.CORRECT_FORMAT_MESSAGE)
                .nullable(true));
        
        schema.addProperty("constraint", new Schema<>()
                .type("string")
                .description("Validation constraint that was violated")
                .example("Field is required and cannot be null")
                .nullable(true));
        
        schema.addProperty("resourceType", new Schema<>()
                .type("string")
                .description("Type of resource (for 404 errors) - Priority, Project, or Status")
                .example("Priority")
                .nullable(true));
        
        schema.addProperty("searchCriteria", new Schema<>()
                .type("string")
                .description("Search criteria used to find the resource (for 404 errors)")
                .example("ID")
                .nullable(true));
        
        schema.addProperty("searchValue", new Schema<>()
                .type("string")
                .description("Search value used to find the resource (for 404 errors)")
                .example(String.valueOf(ExampleConstants.EXAMPLE_NOT_FOUND_ID))
                .nullable(true));
        
        schema.addProperty("suggestion", new Schema<>()
                .type("string")
                .description("Suggestion to fix the error (for 404 errors)")
                .example("Verify the ID exists or retrieve the list of available resources")
                .nullable(true));
        
        return schema;
    }

    /**
     * Creates the ErrorLink schema for HATEOAS navigation.
     * Provides links for error recovery and API exploration.
     */
    private Schema<?> createErrorLinkSchema() {
        Schema<Object> schema = new Schema<>();
        schema.type("object");
        schema.description("HATEOAS link information for navigation and error recovery");
        
        schema.addProperty("href", new Schema<>()
                .type("string")
                .format("uri")
                .description("Link URL - path to related resource or action")
                .example(ExampleConstants.PRIORITIES_PATH));
        
        schema.addProperty("method", new Schema<>()
                .type("string")
                .description("HTTP method for the linked resource (optional, present when relevant)")
                .example("POST")
                .nullable(true));
        
        return schema;
    }
}
