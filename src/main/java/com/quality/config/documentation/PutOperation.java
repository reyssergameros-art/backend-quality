package com.quality.config.documentation;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Composite annotation for documenting PUT (update) operations.
 * Automatically includes:
 * - Header parameters (x-correlation-id, x-request-id, x-transaction-id)
 * - Path parameter (id)
 * - 200 OK response with updated resource
 * - 400 Bad Request error (header validation or request body validation)
 * - 404 Not Found error when resource doesn't exist
 * - 409 Conflict error when duplicate value detected
 * 
 * Usage:
 * @PutOperation(
 *     resource = "Priority",
 *     resourcePath = "/priorities",
 *     summary = "Update an existing priority",
 *     description = "Updates a priority by ID. Name must remain unique."
 * )
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Operation
@Parameter(ref = "#/components/parameters/x-correlation-id")
@Parameter(ref = "#/components/parameters/x-request-id")
@Parameter(ref = "#/components/parameters/x-transaction-id")
@ApiResponses(value = {
        @ApiResponse(
                responseCode = "200",
                description = "Resource updated successfully"
        ),
        @ApiResponse(
                responseCode = "400",
                description = "Bad Request - Invalid or missing headers, or validation errors",
                content = @Content(schema = @Schema(ref = "#/components/schemas/ErrorResponse"))
        ),
        @ApiResponse(
                responseCode = "404",
                description = "Resource not found",
                content = @Content(schema = @Schema(ref = "#/components/schemas/ErrorResponse"))
        ),
        @ApiResponse(
                responseCode = "409",
                description = "Conflict - Resource name already exists",
                content = @Content(schema = @Schema(ref = "#/components/schemas/ErrorResponse"))
        )
})
public @interface PutOperation {
    /**
     * Resource type (e.g., "Priority", "Project", "Status")
     */
    String resource();
    
    /**
     * Resource API path (e.g., "/priorities")
     */
    String resourcePath();
    
    /**
     * Operation summary (shown in Swagger UI)
     */
    String summary();
    
    /**
     * Detailed operation description
     */
    String description() default "";
}
