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
@Schema(description = "DTO for Currency management")
public class CurrencyDTO {
    
    @Schema(description = "Currency unique identifier", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Integer idCurrency;

    @NotNull(message = "Currency code is required")
    @NotEmpty(message = "Currency code cannot be empty")
    @Size(min = 3, max = 3, message = "Currency code must be exactly 3 characters")
    @Schema(description = "Currency code (ISO 4217)", example = "PEN", requiredMode = Schema.RequiredMode.REQUIRED, minLength = 3, maxLength = 3)
    private String code;

    @NotNull(message = "Currency name is required")
    @NotEmpty(message = "Currency name cannot be empty")
    @Size(min = 3, max = 100, message = "Currency name must be between 3 and 100 characters")
    @Schema(description = "Currency name", example = "Peruvian Sole", requiredMode = Schema.RequiredMode.REQUIRED, minLength = 3, maxLength = 100)
    private String name;

    @NotNull(message = "Currency symbol is required")
    @NotEmpty(message = "Currency symbol cannot be empty")
    @Size(min = 1, max = 5, message = "Currency symbol must be between 1 and 5 characters")
    @Schema(description = "Currency symbol", example = "S/", requiredMode = Schema.RequiredMode.REQUIRED, minLength = 1, maxLength = 5)
    private String symbol;
}
