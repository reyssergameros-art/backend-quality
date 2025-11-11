package com.quality.controller;

import com.quality.config.ExampleConstants;
import com.quality.config.documentation.*;
import com.quality.dto.ProjectDTO;
import com.quality.model.Project;
import com.quality.service.implement.ProjectServiceImplement;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.http.HttpStatus.NO_CONTENT;
import static org.springframework.http.HttpStatus.OK;

@RestController
@RequestMapping("/projects")
@RequiredArgsConstructor
@Tag(name = "Projects", description = "Project management endpoints with comprehensive error handling")
public class ProjectController {
    private final ProjectServiceImplement service;
    @Qualifier("defaultMapper")
    private final ModelMapper mapper;

    @GetMapping
    @GetAllOperation(
            resource = "Project",
            resourcePath = ExampleConstants.PROJECTS_PATH,
            summary = "Get all projects",
            description = "Retrieves a complete list of all projects. Requires standard headers (x-correlation-id, x-request-id, x-transaction-id)."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Successfully retrieved list of projects",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ProjectDTO.class),
                    examples = @ExampleObject(
                            name = "projectList",
                            summary = "List of projects",
                            description = "Example response showing multiple project objects",
                            value = ExampleConstants.PROJECT_LIST_EXAMPLE
                    )
            )
    )
    public ResponseEntity<List<ProjectDTO>> findAll() {
        List<ProjectDTO> list = service.findAll().stream().map(this::convertToDto).collect(Collectors.toList());
        return new ResponseEntity<>(list, OK);
    }

    @GetMapping("/{id}")
    @GetByIdOperation(
            resource = "Project",
            resourcePath = ExampleConstants.PROJECTS_PATH,
            summary = "Get project by ID",
            description = "Retrieves a specific project by its unique identifier. Requires standard headers."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Successfully retrieved project",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ProjectDTO.class),
                    examples = @ExampleObject(
                            name = "projectSingle",
                            summary = "Single project object",
                            description = "Example response for GET by ID operation",
                            value = ExampleConstants.PROJECT_GET_EXAMPLE
                    )
            )
    )
    public ResponseEntity<ProjectDTO> findById(
            @Parameter(
                    description = "Unique identifier of the project to retrieve",
                    required = true,
                    example = "1"
            ) @PathVariable("id") Integer id) {
        Project obj = service.findById(id);
        return new ResponseEntity<>(this.convertToDto(obj), OK);
    }

    @PostMapping
    @PostOperation(
            resource = "Project",
            resourcePath = ExampleConstants.PROJECTS_PATH,
            summary = "Create a new project",
            description = "Creates a new project. The name must be unique. Returns 201 Created with Location header pointing to the new resource."
    )
    @ApiResponse(
            responseCode = "201",
            description = "Project created successfully. Location header contains URI of the new resource."
    )
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Project data to create. ID field is auto-generated and should not be provided.",
            required = true,
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ProjectDTO.class),
                    examples = @ExampleObject(
                            name = "createProject",
                            summary = "Create project request",
                            description = "Example request body for POST operation (without ID)",
                            value = ExampleConstants.PROJECT_POST_EXAMPLE
                    )
            )
    )
    public ResponseEntity<Void> save(@Valid @RequestBody ProjectDTO dto) {
        Project obj = service.save(convertToEntity(dto));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(obj.getIdProject()).toUri();
        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{id}")
    @PutOperation(
            resource = "Project",
            resourcePath = ExampleConstants.PROJECTS_PATH,
            summary = "Update an existing project",
            description = "Updates a project by ID. The name must remain unique. Returns the updated project object."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Project updated successfully",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ProjectDTO.class),
                    examples = @ExampleObject(
                            name = "updatedProject",
                            summary = "Updated project object",
                            description = "Example response after successful PUT operation",
                            value = ExampleConstants.PROJECT_GET_EXAMPLE
                    )
            )
    )
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Project data to update. ID in the body will be ignored; path ID is used.",
            required = true,
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ProjectDTO.class),
                    examples = @ExampleObject(
                            name = "updateProject",
                            summary = "Update project request",
                            description = "Example request body for PUT operation (ID will be taken from path)",
                            value = ExampleConstants.PROJECT_POST_EXAMPLE
                    )
            )
    )
    public ResponseEntity<ProjectDTO> update(
            @Parameter(
                    description = "Unique identifier of the project to update",
                    required = true,
                    example = "1"
            ) @PathVariable("id") Integer id,
            @Valid @RequestBody ProjectDTO dto) {
        dto.setIdProject(id);
        Project obj = service.update(convertToEntity(dto), id);
        return new ResponseEntity<>(convertToDto(obj), OK);
    }

    @DeleteMapping("/{id}")
    @DeleteOperation(
            resource = "Project",
            resourcePath = ExampleConstants.PROJECTS_PATH,
            summary = "Delete a project",
            description = "Deletes a project by ID. Returns 204 No Content on successful deletion. Requires standard headers."
    )
    public ResponseEntity<Void> delete(
            @Parameter(
                    description = "Unique identifier of the project to delete",
                    required = true,
                    example = "1"
            ) @PathVariable("id") Integer id) {
        service.delete(id);
        return new ResponseEntity<>(NO_CONTENT);
    }

    private ProjectDTO convertToDto(Project obj) {
        return mapper.map(obj, ProjectDTO.class);
    }

    private Project convertToEntity(ProjectDTO dto) {
        return mapper.map(dto, Project.class);
    }
}
