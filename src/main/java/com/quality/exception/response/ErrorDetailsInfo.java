package com.quality.exception.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

/**
 * Detailed information about the error.
 */
@Getter
@Setter
@AllArgsConstructor
@Builder
public class ErrorDetailsInfo {
    private String problematicField;
    private String invalidValue;
    private String correctFormat;
}
