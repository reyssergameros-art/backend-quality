package com.quality.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * Reference DTO for AccountType - used for nested references in other entities.
 * Contains only the ID, avoiding circular validations.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Schema(description = "DTO for AccountType reference (ID only)")
public class AccountTypeReferenceDTO {
    
    @NotNull(message = "Account type ID is required")
    @Schema(description = "Account type unique identifier", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
    @EqualsAndHashCode.Include
    private Integer idAccountType;
}
