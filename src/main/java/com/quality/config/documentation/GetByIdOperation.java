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
 * Composite annotation for documenting GET by ID operations.
 * Automatically includes:
 * - Header parameters (x-correlation-id, x-request-id, x-transaction-id)
 * - Path parameter (id)
 * - 200 OK response with single resource example
 * - 400 Bad Request error with header validation example
 * - 404 Not Found error when resource doesn't exist
 * 
 * Usage:
 * @GetByIdOperation(
 *     resource = "Priority",
 *     resourcePath = "/priorities",
 *     summary = "Get priority by ID",
 *     description = "Retrieves a specific priority by its ID"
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
                description = "Successfully retrieved resource"
        ),
        @ApiResponse(
                responseCode = "400",
                description = "Bad Request - Invalid or missing headers",
                content = @Content(schema = @Schema(ref = "#/components/schemas/ErrorResponse"))
        ),
        @ApiResponse(
                responseCode = "404",
                description = "Resource not found",
                content = @Content(schema = @Schema(ref = "#/components/schemas/ErrorResponse"))
        )
})
public @interface GetByIdOperation {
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
