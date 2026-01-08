package com.quality.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * Reference DTO for Account - used for nested references in other entities.
 * Contains only the ID, avoiding circular validations.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Schema(description = "DTO for Account reference (ID only)")
public class AccountReferenceDTO {
    
    @NotNull(message = "Account ID is required")
    @Schema(description = "Account unique identifier", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
    @EqualsAndHashCode.Include
    private Integer idAccount;
}
