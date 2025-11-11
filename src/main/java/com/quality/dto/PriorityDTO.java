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
@Schema(description = "Priority data transfer object")
public class PriorityDTO {
    
    @Schema(
        description = "Unique identifier of the priority",
        example = "1",
        accessMode = Schema.AccessMode.READ_ONLY,
        nullable = true
    )
    private Integer idPriority;

    @NotNull(message = "Name is required")
    @NotEmpty(message = "Name cannot be empty")
    @Size(min = 3, max = 70, message = "Name must be between 3 and 70 characters")
    @Schema(
        description = "Name of the priority (unique, required)",
        example = "High",
        required = true,
        minLength = 3,
        maxLength = 70,
        pattern = "^[a-zA-Z0-9\\s]+$"
    )
    private String name;

    @NotNull(message = "Description is required")
    @NotEmpty(message = "Description cannot be empty")
    @Size(min = 3, max = 70, message = "Description must be between 3 and 70 characters")
    @Schema(
        description = "Description of the priority (required)",
        example = "High priority tasks that require immediate attention",
        required = true,
        minLength = 3,
        maxLength = 70
    )
    private String description;
}
