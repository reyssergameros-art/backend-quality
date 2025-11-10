package com.quality.dto;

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
public class ProjectDTO {
    private Integer idProject;

    @NotNull
    @NotEmpty
    @Size(min = 3, max = 70)
    private String name;

    @NotNull
    @NotEmpty
    @Size(min = 3, max = 70)
    private String description;
}
