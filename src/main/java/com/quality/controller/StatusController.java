package com.quality.controller;

import com.quality.config.ExampleConstants;
import com.quality.config.documentation.*;
import com.quality.dto.StatusDTO;
import com.quality.model.Status;
import com.quality.service.implement.StatusServiceImplement;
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
@RequestMapping("/status")
@RequiredArgsConstructor
@Tag(name = "Status", description = "Status management endpoints with comprehensive error handling")
public class StatusController {
    private final StatusServiceImplement service;
    @Qualifier("defaultMapper")
    private final ModelMapper mapper;

    @GetMapping
    @GetAllOperation(
            resource = "Status",
            resourcePath = ExampleConstants.STATUS_PATH,
            summary = "Get all status",
            description = "Retrieves a complete list of all status. Requires standard headers (x-correlation-id, x-request-id, x-transaction-id)."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Successfully retrieved list of status",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = StatusDTO.class),
                    examples = @ExampleObject(
                            name = "statusList",
                            summary = "List of status",
                            description = "Example response showing multiple status objects",
                            value = ExampleConstants.STATUS_LIST_EXAMPLE
                    )
            )
    )
    public ResponseEntity<List<StatusDTO>> findAll() {
        List<StatusDTO> list = service.findAll().stream().map(this::convertToDto).collect(Collectors.toList());
        return new ResponseEntity<>(list, OK);
    }

    @GetMapping("/{id}")
    @GetByIdOperation(
            resource = "Status",
            resourcePath = ExampleConstants.STATUS_PATH,
            summary = "Get status by ID",
            description = "Retrieves a specific status by its unique identifier. Requires standard headers."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Successfully retrieved status",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = StatusDTO.class),
                    examples = @ExampleObject(
                            name = "statusSingle",
                            summary = "Single status object",
                            description = "Example response for GET by ID operation",
                            value = ExampleConstants.STATUS_GET_EXAMPLE
                    )
            )
    )
    public ResponseEntity<StatusDTO> findById(
            @Parameter(
                    description = "Unique identifier of the status to retrieve",
                    required = true,
                    example = "1"
            ) @PathVariable("id") Integer id) {
        Status obj = service.findById(id);
        return new ResponseEntity<>(this.convertToDto(obj), OK);
    }

    @PostMapping
    @PostOperation(
            resource = "Status",
            resourcePath = ExampleConstants.STATUS_PATH,
            summary = "Create a new status",
            description = "Creates a new status. The name must be unique. Returns 201 Created with Location header pointing to the new resource."
    )
    @ApiResponse(
            responseCode = "201",
            description = "Status created successfully. Location header contains URI of the new resource."
    )
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Status data to create. ID field is auto-generated and should not be provided.",
            required = true,
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = StatusDTO.class),
                    examples = @ExampleObject(
                            name = "createStatus",
                            summary = "Create status request",
                            description = "Example request body for POST operation (without ID)",
                            value = ExampleConstants.STATUS_POST_EXAMPLE
                    )
            )
    )
    public ResponseEntity<Void> save(@Valid @RequestBody StatusDTO dto) {
        Status obj = service.save(convertToEntity(dto));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(obj.getIdStatus()).toUri();
        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{id}")
    @PutOperation(
            resource = "Status",
            resourcePath = ExampleConstants.STATUS_PATH,
            summary = "Update an existing status",
            description = "Updates a status by ID. The name must remain unique. Returns the updated status object."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Status updated successfully",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = StatusDTO.class),
                    examples = @ExampleObject(
                            name = "updatedStatus",
                            summary = "Updated status object",
                            description = "Example response after successful PUT operation",
                            value = ExampleConstants.STATUS_GET_EXAMPLE
                    )
            )
    )
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Status data to update. ID in the body will be ignored; path ID is used.",
            required = true,
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = StatusDTO.class),
                    examples = @ExampleObject(
                            name = "updateStatus",
                            summary = "Update status request",
                            description = "Example request body for PUT operation (ID will be taken from path)",
                            value = ExampleConstants.STATUS_POST_EXAMPLE
                    )
            )
    )
    public ResponseEntity<StatusDTO> update(
            @Parameter(
                    description = "Unique identifier of the status to update",
                    required = true,
                    example = "1"
            ) @PathVariable("id") Integer id,
            @Valid @RequestBody StatusDTO dto) {
        dto.setIdStatus(id);
        Status obj = service.update(convertToEntity(dto), id);
        return new ResponseEntity<>(convertToDto(obj), OK);
    }

    @DeleteMapping("/{id}")
    @DeleteOperation(
            resource = "Status",
            resourcePath = ExampleConstants.STATUS_PATH,
            summary = "Delete a status",
            description = "Deletes a status by ID. Returns 204 No Content on successful deletion. Requires standard headers."
    )
    public ResponseEntity<Void> delete(
            @Parameter(
                    description = "Unique identifier of the status to delete",
                    required = true,
                    example = "1"
            ) @PathVariable("id") Integer id) {
        service.delete(id);
        return new ResponseEntity<>(NO_CONTENT);
    }

    private StatusDTO convertToDto(Status obj) {
        return mapper.map(obj, StatusDTO.class);
    }

    private Status convertToEntity(StatusDTO dto) {
        return mapper.map(dto, Status.class);
    }
}
