package com.quality.validation;

/**
 * Constants for error codes and types.
 * Centralizes all error classification codes.
 */
public class ErrorCodeConstants {

    // Type codes (general category)
    public static final String TYPE_CODE = "TYP-001";
    public static final String TYPE = "header_error";

    // Subtype codes (specific errors)
    public static final String SUBTYPE_CODE_MISSING = "HDR-001";
    public static final String SUBTYPE_MISSING = "missing_header";

    public static final String SUBTYPE_CODE_TOO_SHORT = "HDR-002";
    public static final String SUBTYPE_TOO_SHORT = "header_length_too_short";

    public static final String SUBTYPE_CODE_TOO_LONG = "HDR-003";
    public static final String SUBTYPE_TOO_LONG = "header_length_too_long";

    public static final String SUBTYPE_CODE_SPECIAL_CHARS = "HDR-004";
    public static final String SUBTYPE_SPECIAL_CHARS = "header_character_violation";

    public static final String SUBTYPE_CODE_INVALID_FORMAT = "HDR-005";
    public static final String SUBTYPE_INVALID_FORMAT = "invalid_header_format";

    // Documentation base URL (Swagger/API Documentation)
    public static final String DOCUMENTATION_BASE_URL = "http://localhost:8080/swagger-ui/index.html#/";

    private ErrorCodeConstants() {
        // Private constructor to prevent instantiation
    }
}
