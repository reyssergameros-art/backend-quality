package com.quality.config;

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
import io.swagger.v3.oas.models.responses.ApiResponses;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

/**
 * OpenAPI/Swagger configuration.
 * Centralizes API documentation including headers, error responses, and field descriptions.
 * Follows Single Responsibility Principle (SRP) - only configures API documentation.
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
     */
    private Info apiInfo() {
        return new Info()
                .title("Backend Quality API")
                .version("1.0.0")
                .description(buildApiDescription())
                .contact(new Contact()
                        .name("Quality Team")
                        .email("quality@example.com"));
    }

    /**
     * Builds the complete API description with documentation for headers and error codes.
     */
    private String buildApiDescription() {
        return """
                # Backend Quality Management API
                
                ## Required Headers
                All endpoints (except Swagger documentation) require the following headers:
                
                | Header | Format | Description |
                |--------|--------|-------------|
                | `x-correlation-id` | UUID (36 chars) | Unique identifier for request correlation |
                | `x-request-id` | UUID (36 chars) | Unique identifier for the request |
                | `x-transaction-id` | UUID (36 chars) | Unique identifier for the transaction |
                
                **Example:**
                ```
                x-correlation-id: 550e8400-e29b-41d4-a716-446655440000
                x-request-id: 6ba7b810-9dad-11d1-80b4-00c04fd430c8
                x-transaction-id: 7c9e6679-7425-40de-944b-e07fc1f90ae7
                ```
                
                ## Error Response Structure
                All errors follow a consistent JSON structure:
                
                ### TYP-001: Header Validation Errors
                - **HDR-001**: Missing header
                - **HDR-002**: Header length too short
                - **HDR-003**: Header length too long
                - **HDR-004**: Invalid header format (not UUID)
                
                ### TYP-002: Resource Not Found Errors (404)
                - **RNF-001**: Resource not found by ID
                - **RNF-002**: Resource not found after operation
                - **RNF-003**: Endpoint not found (invalid URL)
                
                ### TYP-003: Request Body Validation Errors
                - **RBV-001**: Required field missing or null
                - **RBV-002**: Field value empty
                - **RBV-003**: Field length below minimum
                - **RBV-004**: Field length exceeds maximum
                - **RBV-005**: Duplicate value detected (HTTP 409)
                
                ## Error Response Example
                ```json
                {
                  "errors": {
                    "timestamp": "2025-11-10T11:00:00",
                    "status": 400,
                    "error": "Bad Request",
                    "message": "Missing x-correlation-id header",
                    "typeCode": "TYP-001",
                    "type": "header_error",
                    "subtypeCode": "HDR-001",
                    "subtype": "missing_header",
                    "details": {
                      "problematicField": "x-correlation-id",
                      "invalidValue": "Header value is missing or null",
                      "correctFormat": "The value should be a valid UUID with exactly 36 characters."
                    },
                    "path": "/priorities",
                    "documentationUrl": "http://localhost:8080/swagger-ui/index.html#/HDR-001",
                    "_links": {
                      "self": {"href": "/priorities", "method": "POST"},
                      "documentation": {"href": "http://localhost:8080/swagger-ui/index.html#/HDR-001"}
                    }
                  }
                }
                ```
                """;
    }

    /**
     * Configures reusable API components (headers, responses, schemas).
     */
    private Components apiComponents() {
        Components components = new Components();
        
        // Add reusable header parameters
        components.addParameters("x-correlation-id", createHeaderParameter(
                "x-correlation-id",
                "Unique identifier for request correlation (UUID format, 36 characters)",
                "550e8400-e29b-41d4-a716-446655440000"
        ));
        
        components.addParameters("x-request-id", createHeaderParameter(
                "x-request-id",
                "Unique identifier for the request (UUID format, 36 characters)",
                "6ba7b810-9dad-11d1-80b4-00c04fd430c8"
        ));
        
        components.addParameters("x-transaction-id", createHeaderParameter(
                "x-transaction-id",
                "Unique identifier for the transaction (UUID format, 36 characters)",
                "7c9e6679-7425-40de-944b-e07fc1f90ae7"
        ));

        // Add error schemas
        components.addSchemas("ErrorResponse", createErrorResponseSchema());
        components.addSchemas("ErrorDetail", createErrorDetailSchema());
        components.addSchemas("ErrorDetailsInfo", createErrorDetailsInfoSchema());
        components.addSchemas("ErrorLink", createErrorLinkSchema());

        // Add reusable error response definitions
        components.addResponses("400BadRequest", createErrorResponse(
                "Bad Request - Invalid or missing headers, or validation errors",
                "ErrorResponse"
        ));

        components.addResponses("404NotFound", createErrorResponse(
                "Not Found - Resource or endpoint not found",
                "ErrorResponse"
        ));

        components.addResponses("409Conflict", createErrorResponse(
                "Conflict - Duplicate value detected",
                "ErrorResponse"
        ));

        return components;
    }

    /**
     * Creates a header parameter definition.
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
                        .pattern("^[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}$")
                        .minLength(36)
                        .maxLength(36)
                        .example(example));
    }

    /**
     * Creates an error response definition.
     */
    private ApiResponse createErrorResponse(String description, String schemaRef) {
        Schema<?> schema = new Schema<>();
        schema.set$ref("#/components/schemas/" + schemaRef);
        
        return new ApiResponse()
                .description(description)
                .content(new Content()
                        .addMediaType("application/json", new MediaType()
                                .schema(schema)));
    }

    /**
     * Creates the ErrorResponse schema.
     */
    private Schema<?> createErrorResponseSchema() {
        Schema<Object> schema = new Schema<>();
        schema.type("object");
        
        Schema<?> errorDetailRef = new Schema<>();
        errorDetailRef.set$ref("#/components/schemas/ErrorDetail");
        schema.addProperty("errors", errorDetailRef);
        
        return schema;
    }

    /**
     * Creates the ErrorDetail schema.
     */
    private Schema<?> createErrorDetailSchema() {
        Schema<Object> schema = new Schema<>();
        schema.type("object");
        schema.description("Detailed error information");
        
        schema.addProperty("timestamp", new Schema<>()
                .type("string")
                .format("date-time")
                .description("When the error occurred")
                .example("2025-11-10T11:00:00"));
        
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
                .description("Human-readable error message")
                .example("Missing x-correlation-id header"));
        
        schema.addProperty("typeCode", new Schema<>()
                .type("string")
                .description("Error type code (TYP-001, TYP-002, TYP-003)")
                .example("TYP-001"));
        
        schema.addProperty("type", new Schema<>()
                .type("string")
                .description("Error type description")
                .example("header_error"));
        
        schema.addProperty("subtypeCode", new Schema<>()
                .type("string")
                .description("Error subtype code (HDR-001, RNF-001, RBV-001, etc.)")
                .example("HDR-001"));
        
        schema.addProperty("subtype", new Schema<>()
                .type("string")
                .description("Error subtype description")
                .example("missing_header"));
        
        Schema<?> detailsRef = new Schema<>();
        detailsRef.set$ref("#/components/schemas/ErrorDetailsInfo");
        schema.addProperty("details", detailsRef);
        
        schema.addProperty("path", new Schema<>()
                .type("string")
                .description("Request path where error occurred")
                .example("/priorities"));
        
        schema.addProperty("documentationUrl", new Schema<>()
                .type("string")
                .format("uri")
                .description("URL to error documentation")
                .example("http://localhost:8080/swagger-ui/index.html#/HDR-001"));
        
        Schema<?> linkRef = new Schema<>();
        linkRef.set$ref("#/components/schemas/ErrorLink");
        schema.addProperty("_links", new Schema<>()
                .type("object")
                .description("HATEOAS navigation links")
                .additionalProperties(linkRef));
        
        return schema;
    }

    /**
     * Creates the ErrorDetailsInfo schema.
     */
    private Schema<?> createErrorDetailsInfoSchema() {
        Schema<Object> schema = new Schema<>();
        schema.type("object");
        schema.description("Specific details about what caused the error");
        
        schema.addProperty("problematicField", new Schema<>()
                .type("string")
                .description("Field that caused the error")
                .example("x-correlation-id"));
        
        schema.addProperty("invalidValue", new Schema<>()
                .type("string")
                .description("The invalid value provided")
                .example("Header value is missing or null")
                .nullable(true));
        
        schema.addProperty("correctFormat", new Schema<>()
                .type("string")
                .description("Expected format or constraint")
                .example("The value should be a valid UUID with exactly 36 characters.")
                .nullable(true));
        
        schema.addProperty("constraint", new Schema<>()
                .type("string")
                .description("Validation constraint that was violated")
                .example("Field is required and cannot be null")
                .nullable(true));
        
        schema.addProperty("resourceType", new Schema<>()
                .type("string")
                .description("Type of resource (for 404 errors)")
                .example("Priority")
                .nullable(true));
        
        schema.addProperty("searchCriteria", new Schema<>()
                .type("string")
                .description("Search criteria used (for 404 errors)")
                .example("ID")
                .nullable(true));
        
        schema.addProperty("searchValue", new Schema<>()
                .type("string")
                .description("Search value used (for 404 errors)")
                .example("999")
                .nullable(true));
        
        schema.addProperty("suggestion", new Schema<>()
                .type("string")
                .description("Suggestion to fix the error (for 404 errors)")
                .example("Verify the ID exists or retrieve the list of available resources")
                .nullable(true));
        
        return schema;
    }

    /**
     * Creates the ErrorLink schema.
     */
    private Schema<?> createErrorLinkSchema() {
        Schema<Object> schema = new Schema<>();
        schema.type("object");
        schema.description("HATEOAS link information");
        
        schema.addProperty("href", new Schema<>()
                .type("string")
                .format("uri")
                .description("Link URL")
                .example("/priorities"));
        
        schema.addProperty("method", new Schema<>()
                .type("string")
                .description("HTTP method (optional)")
                .example("POST")
                .nullable(true));
        
        return schema;
    }
}
