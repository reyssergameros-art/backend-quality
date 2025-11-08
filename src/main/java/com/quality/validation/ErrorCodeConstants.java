package com.quality.validation;

/**
 * Constants for error codes and types.
 * Centralizes all error classification codes.
 */
public class ErrorCodeConstants {

    // ========== Type codes (general categories) ==========
    
    // Header errors
    public static final String TYPE_CODE_HEADER = "TYP-001";
    public static final String TYPE_HEADER = "header_error";

    // Resource not found errors
    public static final String TYPE_CODE_RESOURCE = "TYP-002";
    public static final String TYPE_RESOURCE = "resource_not_found";

    // ========== Header error subtypes (TYP-001) ==========
    
    public static final String SUBTYPE_CODE_MISSING = "HDR-001";
    public static final String SUBTYPE_MISSING = "missing_header";

    public static final String SUBTYPE_CODE_TOO_SHORT = "HDR-002";
    public static final String SUBTYPE_TOO_SHORT = "header_length_too_short";

    public static final String SUBTYPE_CODE_TOO_LONG = "HDR-003";
    public static final String SUBTYPE_TOO_LONG = "header_length_too_long";

    public static final String SUBTYPE_CODE_INVALID_FORMAT = "HDR-004";
    public static final String SUBTYPE_INVALID_FORMAT = "invalid_header_format";

    // ========== Resource not found subtypes (TYP-002) ==========
    
    public static final String SUBTYPE_CODE_NOT_FOUND_BY_ID = "RNF-001";
    public static final String SUBTYPE_NOT_FOUND_BY_ID = "resource_not_found_by_id";

    public static final String SUBTYPE_CODE_NOT_FOUND_AFTER_OPERATION = "RNF-002";
    public static final String SUBTYPE_NOT_FOUND_AFTER_OPERATION = "resource_not_found_after_operation";

    // ========== Documentation URLs ==========
    
    // Documentation base URL (Swagger/API Documentation)
    public static final String DOCUMENTATION_BASE_URL = "http://localhost:8080/swagger-ui/index.html#/";

    private ErrorCodeConstants() {
        // Private constructor to prevent instantiation
    }
}
