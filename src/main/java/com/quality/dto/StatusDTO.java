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
@Schema(description = "Status data transfer object")
public class StatusDTO {
    
    @Schema(
        description = "Unique identifier of the status",
        example = "1",
        accessMode = Schema.AccessMode.READ_ONLY,
        nullable = true
    )
    private Integer idStatus;

    @NotNull(message = "Name is required")
    @NotEmpty(message = "Name cannot be empty")
    @Size(min = 3, max = 70, message = "Name must be between 3 and 70 characters")
    @Schema(
        description = "Name of the status (unique, required)",
        example = "In Progress",
        required = true,
        minLength = 3,
        maxLength = 70
    )
    private String name;

    @NotNull(message = "Description is required")
    @NotEmpty(message = "Description cannot be empty")
    @Size(min = 3, max = 70, message = "Description must be between 3 and 70 characters")
    @Schema(
        description = "Description of the status (required)",
        example = "Task is currently being worked on",
        required = true,
        minLength = 3,
        maxLength = 70
    )
    private String description;
}
