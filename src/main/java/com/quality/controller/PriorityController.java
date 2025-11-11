package com.quality.controller;

import com.quality.dto.PriorityDTO;
import com.quality.model.Priority;
import com.quality.service.implement.PriorityServiceImplement;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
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
@Tag(name = "Priorities", description = "Priority management endpoints")
public class PriorityController {
    private final PriorityServiceImplement service;
    @Qualifier("defaultMapper")
    private final ModelMapper mapper;

    @GetMapping
    @Operation(summary = "Get all priorities", description = "Retrieves a list of all priorities. Requires standard headers (x-correlation-id, x-request-id, x-transaction-id).")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved list"),
            @ApiResponse(responseCode = "400", description = "Bad Request - Invalid or missing headers", content = @Content(schema = @Schema(ref = "#/components/schemas/ErrorResponse")))
    })
    @Parameter(ref = "#/components/parameters/x-correlation-id")
    @Parameter(ref = "#/components/parameters/x-request-id")
    @Parameter(ref = "#/components/parameters/x-transaction-id")
    public ResponseEntity<List<PriorityDTO>> findAll() {
        List<PriorityDTO> list = service.findAll().stream().map(this::convertToDto).collect(Collectors.toList());
        return new ResponseEntity<>(list, OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get priority by ID", description = "Retrieves a specific priority by its ID. Requires standard headers.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved priority"),
            @ApiResponse(responseCode = "400", description = "Bad Request - Invalid or missing headers", content = @Content(schema = @Schema(ref = "#/components/schemas/ErrorResponse"))),
            @ApiResponse(responseCode = "404", description = "Priority not found", content = @Content(schema = @Schema(ref = "#/components/schemas/ErrorResponse")))
    })
    @Parameter(ref = "#/components/parameters/x-correlation-id")
    @Parameter(ref = "#/components/parameters/x-request-id")
    @Parameter(ref = "#/components/parameters/x-transaction-id")
    public ResponseEntity<PriorityDTO> findById(
            @Parameter(description = "ID of the priority to retrieve", required = true, example = "1") @PathVariable("id") Integer id) {
        Priority obj = service.findById(id);
        return new ResponseEntity<>(this.convertToDto(obj), OK);
    }

    @PostMapping
    @Operation(summary = "Create a new priority", description = "Creates a new priority. Name must be unique. Requires standard headers.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Priority created successfully"),
            @ApiResponse(responseCode = "400", description = "Bad Request - Invalid or missing headers, or validation errors", content = @Content(schema = @Schema(ref = "#/components/schemas/ErrorResponse"))),
            @ApiResponse(responseCode = "409", description = "Conflict - Priority name already exists", content = @Content(schema = @Schema(ref = "#/components/schemas/ErrorResponse")))
    })
    @Parameter(ref = "#/components/parameters/x-correlation-id")
    @Parameter(ref = "#/components/parameters/x-request-id")
    @Parameter(ref = "#/components/parameters/x-transaction-id")
    public ResponseEntity<Void> save(@Valid @RequestBody PriorityDTO dto) {
        Priority obj = service.save(convertToEntity(dto));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(obj.getIdPriority()).toUri();
        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing priority", description = "Updates a priority by ID. Name must remain unique. Requires standard headers.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Priority updated successfully"),
            @ApiResponse(responseCode = "400", description = "Bad Request - Invalid or missing headers, or validation errors", content = @Content(schema = @Schema(ref = "#/components/schemas/ErrorResponse"))),
            @ApiResponse(responseCode = "404", description = "Priority not found", content = @Content(schema = @Schema(ref = "#/components/schemas/ErrorResponse"))),
            @ApiResponse(responseCode = "409", description = "Conflict - Priority name already exists", content = @Content(schema = @Schema(ref = "#/components/schemas/ErrorResponse")))
    })
    @Parameter(ref = "#/components/parameters/x-correlation-id")
    @Parameter(ref = "#/components/parameters/x-request-id")
    @Parameter(ref = "#/components/parameters/x-transaction-id")
    public ResponseEntity<PriorityDTO> update(
            @Parameter(description = "ID of the priority to update", required = true, example = "1") @PathVariable("id") Integer id,
            @Valid @RequestBody PriorityDTO dto) {
        dto.setIdPriority(id);
        Priority obj = service.update(convertToEntity(dto), id);
        return new ResponseEntity<>(convertToDto(obj), OK);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a priority", description = "Deletes a priority by ID. Requires standard headers.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Priority deleted successfully"),
            @ApiResponse(responseCode = "400", description = "Bad Request - Invalid or missing headers", content = @Content(schema = @Schema(ref = "#/components/schemas/ErrorResponse"))),
            @ApiResponse(responseCode = "404", description = "Priority not found", content = @Content(schema = @Schema(ref = "#/components/schemas/ErrorResponse")))
    })
    @Parameter(ref = "#/components/parameters/x-correlation-id")
    @Parameter(ref = "#/components/parameters/x-request-id")
    @Parameter(ref = "#/components/parameters/x-transaction-id")
    public ResponseEntity<Void> delete(
            @Parameter(description = "ID of the priority to delete", required = true, example = "1") @PathVariable("id") Integer id) {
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
