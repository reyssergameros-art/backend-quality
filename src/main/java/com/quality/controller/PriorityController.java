package com.quality.controller;

import com.quality.config.ExampleConstants;
import com.quality.config.documentation.*;
import com.quality.dto.PriorityDTO;
import com.quality.model.Priority;
import com.quality.service.implement.PriorityServiceImplement;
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
@RequestMapping("/priorities")
@RequiredArgsConstructor
@Tag(name = "Priorities", description = "Priority management endpoints with comprehensive error handling")
public class PriorityController {
    private final PriorityServiceImplement service;
    @Qualifier("defaultMapper")
    private final ModelMapper mapper;

    @GetMapping
    @GetAllOperation(
            resource = "Priority",
            resourcePath = ExampleConstants.PRIORITIES_PATH,
            summary = "Get all priorities",
            description = "Retrieves a complete list of all priorities. Requires standard headers (x-correlation-id, x-request-id, x-transaction-id)."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Successfully retrieved list of priorities",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = PriorityDTO.class),
                    examples = @ExampleObject(
                            name = "priorityList",
                            summary = "List of priorities",
                            description = "Example response showing multiple priority objects",
                            value = ExampleConstants.PRIORITY_LIST_EXAMPLE
                    )
            )
    )
    public ResponseEntity<List<PriorityDTO>> findAll() {
        List<PriorityDTO> list = service.findAll().stream().map(this::convertToDto).collect(Collectors.toList());
        return new ResponseEntity<>(list, OK);
    }

    @GetMapping("/{id}")
    @GetByIdOperation(
            resource = "Priority",
            resourcePath = ExampleConstants.PRIORITIES_PATH,
            summary = "Get priority by ID",
            description = "Retrieves a specific priority by its unique identifier. Requires standard headers."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Successfully retrieved priority",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = PriorityDTO.class),
                    examples = @ExampleObject(
                            name = "prioritySingle",
                            summary = "Single priority object",
                            description = "Example response for GET by ID operation",
                            value = ExampleConstants.PRIORITY_GET_EXAMPLE
                    )
            )
    )
    public ResponseEntity<PriorityDTO> findById(
            @Parameter(
                    description = "Unique identifier of the priority to retrieve",
                    required = true,
                    example = "1"
            ) @PathVariable("id") Integer id) {
        Priority obj = service.findById(id);
        return new ResponseEntity<>(this.convertToDto(obj), OK);
    }

    @PostMapping
    @PostOperation(
            resource = "Priority",
            resourcePath = ExampleConstants.PRIORITIES_PATH,
            summary = "Create a new priority",
            description = "Creates a new priority. The name must be unique. Returns 201 Created with Location header pointing to the new resource."
    )
    @ApiResponse(
            responseCode = "201",
            description = "Priority created successfully. Location header contains URI of the new resource."
    )
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Priority data to create. ID field is auto-generated and should not be provided.",
            required = true,
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = PriorityDTO.class),
                    examples = @ExampleObject(
                            name = "createPriority",
                            summary = "Create priority request",
                            description = "Example request body for POST operation (without ID)",
                            value = ExampleConstants.PRIORITY_POST_EXAMPLE
                    )
            )
    )
    public ResponseEntity<Void> save(@Valid @RequestBody PriorityDTO dto) {
        Priority obj = service.save(convertToEntity(dto));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(obj.getIdPriority()).toUri();
        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{id}")
    @PutOperation(
            resource = "Priority",
            resourcePath = ExampleConstants.PRIORITIES_PATH,
            summary = "Update an existing priority",
            description = "Updates a priority by ID. The name must remain unique. Returns the updated priority object."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Priority updated successfully",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = PriorityDTO.class),
                    examples = @ExampleObject(
                            name = "updatedPriority",
                            summary = "Updated priority object",
                            description = "Example response after successful PUT operation",
                            value = ExampleConstants.PRIORITY_GET_EXAMPLE
                    )
            )
    )
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Priority data to update. ID in the body will be ignored; path ID is used.",
            required = true,
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = PriorityDTO.class),
                    examples = @ExampleObject(
                            name = "updatePriority",
                            summary = "Update priority request",
                            description = "Example request body for PUT operation (ID will be taken from path)",
                            value = ExampleConstants.PRIORITY_POST_EXAMPLE
                    )
            )
    )
    public ResponseEntity<PriorityDTO> update(
            @Parameter(
                    description = "Unique identifier of the priority to update",
                    required = true,
                    example = "1"
            ) @PathVariable("id") Integer id,
            @Valid @RequestBody PriorityDTO dto) {
        dto.setIdPriority(id);
        Priority obj = service.update(convertToEntity(dto), id);
        return new ResponseEntity<>(convertToDto(obj), OK);
    }

    @DeleteMapping("/{id}")
    @DeleteOperation(
            resource = "Priority",
            resourcePath = ExampleConstants.PRIORITIES_PATH,
            summary = "Delete a priority",
            description = "Deletes a priority by ID. Returns 204 No Content on successful deletion. Requires standard headers."
    )
    public ResponseEntity<Void> delete(
            @Parameter(
                    description = "Unique identifier of the priority to delete",
                    required = true,
                    example = "1"
            ) @PathVariable("id") Integer id) {
        service.delete(id);
        return new ResponseEntity<>(NO_CONTENT);
    }

    private PriorityDTO convertToDto(Priority obj) {
        return mapper.map(obj, PriorityDTO.class);
    }

    private Priority convertToEntity(PriorityDTO dto) {
        return mapper.map(dto, Priority.class);
    }
}
