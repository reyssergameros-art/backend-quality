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
@Schema(description = "Objeto de transferencia de datos de prioridad")
public class PriorityDTO {
    
    @Schema(
        description = "Identificador único de la prioridad",
        example = "1",
        accessMode = Schema.AccessMode.READ_ONLY,
        nullable = true
    )
    private Integer idPriority;

    @NotNull(message = "Name is required")
    @NotEmpty(message = "Name cannot be empty")
    @Size(min = 3, max = 70, message = "Name must be between 3 and 70 characters")
    @Schema(
        description = "Nombre de la prioridad (único, requerido)",
        example = "Alta",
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
        description = "Descripción de la prioridad (requerido)",
        example = "Tareas de alta prioridad que requieren atención inmediata",
        required = true,
        minLength = 3,
        maxLength = 70
    )
    private String description;
}
