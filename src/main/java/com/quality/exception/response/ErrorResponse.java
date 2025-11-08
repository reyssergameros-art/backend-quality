package com.quality.exception.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * Wrapper for error responses.
 * This is the root object returned in case of errors.
 * Generic to support both header errors (ErrorDetail) and resource errors (ErrorDetailResource).
 */
@Getter
@Setter
@AllArgsConstructor
public class ErrorResponse {
    private Object errors;
}
