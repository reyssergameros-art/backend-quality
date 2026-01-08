package com.quality.controller;

import com.quality.config.ErrorCodeDescriptions;
import com.quality.config.OpenApiHeaders;
import com.quality.dto.AccountTypeDTO;
import com.quality.model.AccountType;
import com.quality.service.implement.AccountTypeServiceImplement;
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
@RequestMapping("/account-types")
@RequiredArgsConstructor
@Tag(name = "Account Types", description = "CRUD operations for account type management")
public class AccountTypeController {
    private final AccountTypeServiceImplement service;
    @Qualifier("defaultMapper")
    private final ModelMapper mapper;

    @GetMapping
    @OpenApiHeaders
    @Operation(summary = "List all account types", description = "Retrieves all available account types.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "List retrieved successfully"),
        @ApiResponse(responseCode = "400", description = ErrorCodeDescriptions.GET_ALL_400)
    })
    public ResponseEntity<List<AccountTypeDTO>> findAll() {
        List<AccountTypeDTO> list = service.findAll().stream().map(this::convertToDto).collect(Collectors.toList());
        return new ResponseEntity<>(list, OK);
    }

    @GetMapping("/{id}")
    @OpenApiHeaders
    @Operation(summary = "Get account type by ID", description = "Retrieves a specific account type.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Account type found successfully"),
        @ApiResponse(responseCode = "404", description = ErrorCodeDescriptions.GET_BY_ID_404)
    })
    public ResponseEntity<AccountTypeDTO> findById(
            @Parameter(description = "Account Type ID", required = true, example = "1")
            @PathVariable("id") Integer id) {
        AccountType obj = service.findById(id);
        return new ResponseEntity<>(this.convertToDto(obj), OK);
    }

    @PostMapping
    @OpenApiHeaders
    @Operation(summary = "Create new account type", description = "Creates a new account type.")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Account type created successfully"),
        @ApiResponse(responseCode = "400", description = ErrorCodeDescriptions.POST_400),
        @ApiResponse(responseCode = "409", description = ErrorCodeDescriptions.POST_409)
    })
    public ResponseEntity<Void> save(
            @Valid @RequestBody AccountTypeDTO dto) {
        AccountType obj = service.save(convertToEntity(dto));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(obj.getIdAccountType()).toUri();
        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{id}")
    @OpenApiHeaders
    @Operation(summary = "Update account type", description = "Updates an existing account type.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Account type updated successfully"),
        @ApiResponse(responseCode = "404", description = ErrorCodeDescriptions.PUT_404)
    })
    public ResponseEntity<AccountTypeDTO> update(
            @Parameter(description = "Account Type ID", required = true, example = "1")
            @PathVariable("id") Integer id,
            @Valid @RequestBody AccountTypeDTO dto) {
        dto.setIdAccountType(id);
        AccountType obj = service.update(convertToEntity(dto), id);
        return new ResponseEntity<>(convertToDto(obj), OK);
    }

    @DeleteMapping("/{id}")
    @OpenApiHeaders
    @Operation(summary = "Delete account type", description = "Deletes an account type.")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Account type deleted successfully"),
        @ApiResponse(responseCode = "404", description = ErrorCodeDescriptions.DELETE_404)
    })
    public ResponseEntity<Void> delete(
            @Parameter(description = "Account Type ID", required = true, example = "1")
            @PathVariable("id") Integer id) {
        service.delete(id);
        return new ResponseEntity<>(NO_CONTENT);
    }

    private AccountTypeDTO convertToDto(AccountType obj) {
        return mapper.map(obj, AccountTypeDTO.class);
    }

    private AccountType convertToEntity(AccountTypeDTO dto) {
        return mapper.map(dto, AccountType.class);
    }
}
