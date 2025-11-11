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
 * Composite annotation for documenting GET all (list) operations.
 * Automatically includes:
 * - Header parameters (x-correlation-id, x-request-id, x-transaction-id)
 * - 200 OK response with list example
 * - 400 Bad Request error with header validation example
 * 
 * Usage:
 * @GetAllOperation(
 *     resource = "Priority",
 *     resourcePath = "/priorities",
 *     summary = "Get all priorities",
 *     description = "Retrieves a list of all priorities"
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
                description = "Successfully retrieved list"
        ),
        @ApiResponse(
                responseCode = "400",
                description = "Bad Request - Invalid or missing headers",
                content = @Content(schema = @Schema(ref = "#/components/schemas/ErrorResponse"))
        )
})
public @interface GetAllOperation {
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
