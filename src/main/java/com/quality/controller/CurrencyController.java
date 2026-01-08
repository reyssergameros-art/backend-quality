package com.quality.controller;

import com.quality.config.ErrorCodeDescriptions;
import com.quality.config.OpenApiHeaders;
import com.quality.dto.CurrencyDTO;
import com.quality.model.Currency;
import com.quality.service.implement.CurrencyServiceImplement;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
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
@RequestMapping("/currencies")
@RequiredArgsConstructor
@Tag(name = "Currencies", description = "CRUD operations for currency management")
public class CurrencyController {
    private final CurrencyServiceImplement service;
    @Qualifier("defaultMapper")
    private final ModelMapper mapper;

    @GetMapping
    @OpenApiHeaders
    @Operation(summary = "List all currencies", description = "Retrieves all available currencies.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "List retrieved successfully"),
        @ApiResponse(responseCode = "400", description = ErrorCodeDescriptions.GET_ALL_400)
    })
    public ResponseEntity<List<CurrencyDTO>> findAll() {
        List<CurrencyDTO> list = service.findAll().stream().map(this::convertToDto).collect(Collectors.toList());
        return new ResponseEntity<>(list, OK);
    }

    @GetMapping("/{id}")
    @OpenApiHeaders
    @Operation(summary = "Get currency by ID", description = "Retrieves a specific currency.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Currency found successfully"),
        @ApiResponse(responseCode = "404", description = ErrorCodeDescriptions.GET_BY_ID_404)
    })
    public ResponseEntity<CurrencyDTO> findById(
            @Parameter(description = "Currency ID", required = true, example = "1")
            @PathVariable("id") Integer id) {
        Currency obj = service.findById(id);
        return new ResponseEntity<>(this.convertToDto(obj), OK);
    }

    @PostMapping
    @OpenApiHeaders
    @Operation(summary = "Create new currency", description = "Creates a new currency.")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Currency created successfully"),
        @ApiResponse(responseCode = "400", description = ErrorCodeDescriptions.POST_400),
        @ApiResponse(responseCode = "409", description = ErrorCodeDescriptions.POST_409)
    })
    public ResponseEntity<Void> save(
            @Valid @RequestBody CurrencyDTO dto) {
        Currency obj = service.save(convertToEntity(dto));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(obj.getIdCurrency()).toUri();
        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{id}")
    @OpenApiHeaders
    @Operation(summary = "Update currency", description = "Updates an existing currency.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Currency updated successfully"),
        @ApiResponse(responseCode = "404", description = ErrorCodeDescriptions.PUT_404)
    })
    public ResponseEntity<CurrencyDTO> update(
            @Parameter(description = "Currency ID", required = true, example = "1")
            @PathVariable("id") Integer id,
            @Valid @RequestBody CurrencyDTO dto) {
        dto.setIdCurrency(id);
        Currency obj = service.update(convertToEntity(dto), id);
        return new ResponseEntity<>(convertToDto(obj), OK);
    }

    @DeleteMapping("/{id}")
    @OpenApiHeaders
    @Operation(summary = "Delete currency", description = "Deletes a currency.")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Currency deleted successfully"),
        @ApiResponse(responseCode = "404", description = ErrorCodeDescriptions.DELETE_404)
    })
    public ResponseEntity<Void> delete(
            @Parameter(description = "Currency ID", required = true, example = "1")
            @PathVariable("id") Integer id) {
        service.delete(id);
        return new ResponseEntity<>(NO_CONTENT);
    }

    private CurrencyDTO convertToDto(Currency obj) {
        return mapper.map(obj, CurrencyDTO.class);
    }

    private Currency convertToEntity(CurrencyDTO dto) {
        return mapper.map(dto, Currency.class);
    }
}
