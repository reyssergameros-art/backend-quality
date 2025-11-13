package com.quality.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.examples.Example;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.media.Content;
import io.swagger.v3.oas.models.media.MediaType;
import io.swagger.v3.oas.models.media.Schema;
import io.swagger.v3.oas.models.responses.ApiResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * OpenAPI/Swagger configuration.
 * Configures API documentation with reusable components (schemas, examples, responses).
 * Follows Single Responsibility Principle - only configures OpenAPI documentation.
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(apiInfo())
                .components(createComponents());
    }

    /**
     * API Information and metadata.
     */
    private Info apiInfo() {
        return new Info()
                .title("Gestión de Prioridades API")
                .version("1.0.0")
                .description("API RESTful para la gestión completa de prioridades mediante operaciones CRUD. " +
                           "Incluye validación de encabezados personalizados, manejo estructurado de errores y enlaces HATEOAS.")
                .contact(new Contact()
                        .name("Quality Team")
                        .email("quality@example.com"))
                .license(new License()
                        .name("Apache 2.0")
                        .url("https://www.apache.org/licenses/LICENSE-2.0.html"));
    }

    /**
     * Creates reusable OpenAPI components.
     * Includes schemas, examples, and responses following DRY principle.
     */
    private Components createComponents() {
        Components components = new Components();
        
        // Add error schemas
        addErrorSchemas(components);
        
        // Add error examples
        addErrorExamples(components);
        
        // Add reusable responses
        addReusableResponses(components);
        
        return components;
    }

    /**
     * Defines error response schemas.
     */
    private void addErrorSchemas(Components components) {
        // Schema for error details info
        Schema<?> errorDetailsInfoSchema = new Schema<>()
                .type("object")
                .addProperty("problematicField", new Schema<>().type("string").description("Campo que causó el error"))
                .addProperty("invalidValue", new Schema<>().type("string").description("Valor inválido proporcionado"))
                .addProperty("correctFormat", new Schema<>().type("string").description("Formato correcto esperado"));

        // Schema for error links
        Schema<?> errorLinkSchema = new Schema<>()
                .type("object")
                .addProperty("href", new Schema<>().type("string").description("URL del enlace"))
                .addProperty("method", new Schema<>().type("string").description("Método HTTP"));

        // Schema for complete error detail
        Schema<?> errorDetailSchema = new Schema<>()
                .type("object")
                .addProperty("timestamp", new Schema<>().type("string").format("date-time").description("Momento del error"))
                .addProperty("status", new Schema<>().type("integer").description("Código de estado HTTP"))
                .addProperty("error", new Schema<>().type("string").description("Tipo de error HTTP"))
                .addProperty("message", new Schema<>().type("string").description("Mensaje descriptivo del error"))
                .addProperty("typeCode", new Schema<>().type("string").description("Código del tipo de error"))
                .addProperty("type", new Schema<>().type("string").description("Descripción del tipo de error"))
                .addProperty("subtypeCode", new Schema<>().type("string").description("Código del subtipo de error"))
                .addProperty("subtype", new Schema<>().type("string").description("Descripción del subtipo de error"))
                .addProperty("details", errorDetailsInfoSchema)
                .addProperty("path", new Schema<>().type("string").description("Ruta del endpoint"))
                .addProperty("documentationUrl", new Schema<>().type("string").description("URL de documentación del error"))
                .addProperty("_links", new Schema<>().type("object").additionalProperties(errorLinkSchema));

        // Main error response schema
        Schema<?> errorResponseSchema = new Schema<>()
                .type("object")
                .addProperty("errors", errorDetailSchema);

        components.addSchemas("ErrorResponse", errorResponseSchema);
        components.addSchemas("ErrorDetail", errorDetailSchema);
        components.addSchemas("ErrorDetailsInfo", errorDetailsInfoSchema);
    }

    /**
     * Defines reusable error examples.
     */
    private void addErrorExamples(Components components) {
        // Header validation error example
        components.addExamples("HeaderValidationError", new Example()
                .summary("Error de validación de encabezado")
                .description("Ejemplo cuando falta un encabezado requerido")
                .value("{\n" +
                       "  \"errors\": {\n" +
                       "    \"timestamp\": \"2025-11-13T10:30:00.000000000\",\n" +
                       "    \"status\": 400,\n" +
                       "    \"error\": \"Bad Request\",\n" +
                       "    \"message\": \"Missing x-correlation-id header\",\n" +
                       "    \"typeCode\": \"TYP-001\",\n" +
                       "    \"type\": \"header_error\",\n" +
                       "    \"subtypeCode\": \"HDR-001\",\n" +
                       "    \"subtype\": \"missing_header\",\n" +
                       "    \"details\": {\n" +
                       "      \"problematicField\": \"x-correlation-id\",\n" +
                       "      \"invalidValue\": \"Header value is missing or null\",\n" +
                       "      \"correctFormat\": \"The value should be a valid UUID with exactly 36 characters.\"\n" +
                       "    },\n" +
                       "    \"path\": \"/priorities\",\n" +
                       "    \"documentationUrl\": \"http://localhost:8080/api/docs#/HDR-001\",\n" +
                       "    \"_links\": {\n" +
                       "      \"self\": {\n" +
                       "        \"href\": \"/priorities\",\n" +
                       "        \"method\": \"GET\"\n" +
                       "      },\n" +
                       "      \"documentation\": {\n" +
                       "        \"href\": \"http://localhost:8080/api/docs#/HDR-001\"\n" +
                       "      }\n" +
                       "    }\n" +
                       "  }\n" +
                       "}"));

        // Resource not found error example
        components.addExamples("ResourceNotFoundError", new Example()
                .summary("Recurso no encontrado")
                .description("Ejemplo cuando el ID no existe")
                .value("{\n" +
                       "  \"errors\": {\n" +
                       "    \"timestamp\": \"2025-11-13T10:30:00.000000000\",\n" +
                       "    \"status\": 404,\n" +
                       "    \"error\": \"Not Found\",\n" +
                       "    \"message\": \"Priority with ID 999 not found\",\n" +
                       "    \"typeCode\": \"TYP-002\",\n" +
                       "    \"type\": \"resource_not_found\",\n" +
                       "    \"subtypeCode\": \"RNF-001\",\n" +
                       "    \"subtype\": \"resource_not_found_by_id\",\n" +
                       "    \"details\": {\n" +
                       "      \"problematicField\": \"id\",\n" +
                       "      \"invalidValue\": \"999\",\n" +
                       "      \"correctFormat\": \"ID must exist in the database\"\n" +
                       "    },\n" +
                       "    \"path\": \"/priorities/999\",\n" +
                       "    \"documentationUrl\": \"http://localhost:8080/api/docs#/RNF-001\",\n" +
                       "    \"_links\": {\n" +
                       "      \"self\": {\n" +
                       "        \"href\": \"/priorities/999\",\n" +
                       "        \"method\": \"GET\"\n" +
                       "      },\n" +
                       "      \"list\": {\n" +
                       "        \"href\": \"/priorities\",\n" +
                       "        \"method\": \"GET\"\n" +
                       "      }\n" +
                       "    }\n" +
                       "  }\n" +
                       "}"));

        // Validation error example
        components.addExamples("ValidationError", new Example()
                .summary("Error de validación de datos")
                .description("Ejemplo cuando los datos no cumplen las restricciones")
                .value("{\n" +
                       "  \"errors\": {\n" +
                       "    \"timestamp\": \"2025-11-13T10:30:00.000000000\",\n" +
                       "    \"status\": 400,\n" +
                       "    \"error\": \"Bad Request\",\n" +
                       "    \"message\": \"Validation failed for field 'name': Name must be between 3 and 70 characters\",\n" +
                       "    \"typeCode\": \"TYP-003\",\n" +
                       "    \"type\": \"request_body_validation_error\",\n" +
                       "    \"subtypeCode\": \"RBV-003\",\n" +
                       "    \"subtype\": \"field_length_below_minimum\",\n" +
                       "    \"details\": {\n" +
                       "      \"problematicField\": \"name\",\n" +
                       "      \"invalidValue\": \"AB\",\n" +
                       "      \"correctFormat\": \"Name must be between 3 and 70 characters\"\n" +
                       "    },\n" +
                       "    \"path\": \"/priorities\",\n" +
                       "    \"documentationUrl\": \"http://localhost:8080/api/docs#/RBV-003\",\n" +
                       "    \"_links\": {\n" +
                       "      \"self\": {\n" +
                       "        \"href\": \"/priorities\",\n" +
                       "        \"method\": \"POST\"\n" +
                       "      }\n" +
                       "    }\n" +
                       "  }\n" +
                       "}"));

        // Conflict error example (duplicate name)
        components.addExamples("ConflictError", new Example()
                .summary("Conflicto - Nombre duplicado")
                .description("Ejemplo cuando se intenta crear/actualizar con un nombre que ya existe")
                .value("{\n" +
                       "  \"errors\": {\n" +
                       "    \"timestamp\": \"2025-11-13T10:30:00.000000000\",\n" +
                       "    \"status\": 409,\n" +
                       "    \"error\": \"Conflict\",\n" +
                       "    \"message\": \"Priority with name 'Alta' already exists\",\n" +
                       "    \"typeCode\": \"TYP-003\",\n" +
                       "    \"type\": \"request_body_validation_error\",\n" +
                       "    \"subtypeCode\": \"RBV-005\",\n" +
                       "    \"subtype\": \"duplicate_value_detected\",\n" +
                       "    \"details\": {\n" +
                       "      \"problematicField\": \"name\",\n" +
                       "      \"invalidValue\": \"Alta\",\n" +
                       "      \"correctFormat\": \"Name must be unique\"\n" +
                       "    },\n" +
                       "    \"path\": \"/priorities\",\n" +
                       "    \"documentationUrl\": \"http://localhost:8080/api/docs#/RBV-005\",\n" +
                       "    \"_links\": {\n" +
                       "      \"self\": {\n" +
                       "        \"href\": \"/priorities\",\n" +
                       "        \"method\": \"POST\"\n" +
                       "      },\n" +
                       "      \"list\": {\n" +
                       "        \"href\": \"/priorities\",\n" +
                       "        \"method\": \"GET\"\n" +
                       "      }\n" +
                       "    }\n" +
                       "  }\n" +
                       "}"));
    }

    /**
     * Defines reusable API responses.
     * Following DRY principle - define once, reference everywhere.
     */
    private void addReusableResponses(Components components) {
        // 400 Bad Request - Header validation
        components.addResponses("BadRequest_HeaderValidation", new ApiResponse()
                .description("Encabezados requeridos faltantes o inválidos")
                .content(new Content()
                        .addMediaType("application/json", new MediaType()
                                .schema(new Schema<>().$ref("#/components/schemas/ErrorResponse"))
                                .addExamples("headerError", new Example().$ref("#/components/examples/HeaderValidationError")))));

        // 400 Bad Request - Validation error
        components.addResponses("BadRequest_Validation", new ApiResponse()
                .description("Datos de validación incorrectos")
                .content(new Content()
                        .addMediaType("application/json", new MediaType()
                                .schema(new Schema<>().$ref("#/components/schemas/ErrorResponse"))
                                .addExamples("validationError", new Example().$ref("#/components/examples/ValidationError")))));

        // 404 Not Found
        components.addResponses("NotFound", new ApiResponse()
                .description("Recurso no encontrado")
                .content(new Content()
                        .addMediaType("application/json", new MediaType()
                                .schema(new Schema<>().$ref("#/components/schemas/ErrorResponse"))
                                .addExamples("notFoundError", new Example().$ref("#/components/examples/ResourceNotFoundError")))));

        // 409 Conflict
        components.addResponses("Conflict", new ApiResponse()
                .description("Conflicto - Nombre duplicado")
                .content(new Content()
                        .addMediaType("application/json", new MediaType()
                                .schema(new Schema<>().$ref("#/components/schemas/ErrorResponse"))
                                .addExamples("conflictError", new Example().$ref("#/components/examples/ConflictError")))));
    }
}
