package com.quality.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Schema(description = "DTO for Account Type management")
public class AccountTypeDTO {
    
    @Schema(description = "Account type unique identifier", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Integer idAccountType;

    @NotNull(message = "Account type name is required")
    @NotEmpty(message = "Account type name cannot be empty")
    @Size(min = 3, max = 100, message = "Account type name must be between 3 and 100 characters")
    @Schema(description = "Account type name", example = "Savings Account", requiredMode = Schema.RequiredMode.REQUIRED, minLength = 3, maxLength = 100)
    private String name;

    @NotNull(message = "Description is required")
    @NotEmpty(message = "Description cannot be empty")
    @Size(min = 5, max = 255, message = "Description must be between 5 and 255 characters")
    @Schema(description = "Account type description", example = "For saving money with interest", requiredMode = Schema.RequiredMode.REQUIRED, minLength = 5, maxLength = 255)
    private String description;
}
