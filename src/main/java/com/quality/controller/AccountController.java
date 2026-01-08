package com.quality.controller;

import com.quality.config.ErrorCodeDescriptions;
import com.quality.config.OpenApiHeaders;
import com.quality.dto.AccountDTO;
import com.quality.model.Account;
import com.quality.service.implement.AccountServiceImplement;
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
@RequestMapping("/accounts")
@RequiredArgsConstructor
@Tag(name = "Accounts", description = "CRUD operations for account management")
public class AccountController {
    private final AccountServiceImplement service;
    @Qualifier("defaultMapper")
    private final ModelMapper mapper;

    @GetMapping
    @OpenApiHeaders
    @Operation(
        summary = "List all accounts", 
        description = "Retrieves a complete list of available accounts. " +
                     "Requires validation headers (x-correlation-id, x-client-id, x-user-id)."
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "List retrieved successfully"),
        @ApiResponse(
            responseCode = "400", 
            description = ErrorCodeDescriptions.GET_ALL_400,
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(ref = "#/components/schemas/ErrorResponse"),
                examples = @io.swagger.v3.oas.annotations.media.ExampleObject(
                    value = com.quality.config.SwaggerExamples.HEADER_VALIDATION_ERROR
                )
            )
        )
    })
    public ResponseEntity<List<AccountDTO>> findAll() {
        List<AccountDTO> list = service.findAll().stream().map(this::convertToDto).collect(Collectors.toList());
        return new ResponseEntity<>(list, OK);
    }

    @GetMapping("/{id}")
    @OpenApiHeaders
    @Operation(
        summary = "Get account by ID", 
        description = "Retrieves a specific account using its identifier. " +
                     "Requires validation headers and the ID must exist in the database."
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Account found successfully"),
        @ApiResponse(
            responseCode = "400",
            description = ErrorCodeDescriptions.GET_BY_ID_400,
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(ref = "#/components/schemas/ErrorResponse"),
                examples = @io.swagger.v3.oas.annotations.media.ExampleObject(
                    value = com.quality.config.SwaggerExamples.HEADER_VALIDATION_ERROR
                )
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = ErrorCodeDescriptions.GET_BY_ID_404,
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(ref = "#/components/schemas/ErrorResponse"),
                examples = @io.swagger.v3.oas.annotations.media.ExampleObject(
                    value = com.quality.config.SwaggerExamples.RESOURCE_NOT_FOUND_ERROR
                )
            )
        )
    })
    public ResponseEntity<AccountDTO> findById(
            @Parameter(description = "Account ID", required = true, example = "1")
            @PathVariable("id") Integer id) {
        Account obj = service.findById(id);
        return new ResponseEntity<>(this.convertToDto(obj), OK);
    }

    @PostMapping
    @OpenApiHeaders
    @Operation(
        summary = "Create new account", 
        description = "Creates a new account. Document number and email must be unique and meet validation requirements."
    )
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Account created successfully. Location header contains the URI of the new resource."),
        @ApiResponse(
            responseCode = "400",
            description = ErrorCodeDescriptions.POST_400,
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(ref = "#/components/schemas/ErrorResponse"),
                examples = {
                    @io.swagger.v3.oas.annotations.media.ExampleObject(
                        name = "headerError",
                        summary = "Header error",
                        value = com.quality.config.SwaggerExamples.HEADER_VALIDATION_ERROR
                    ),
                    @io.swagger.v3.oas.annotations.media.ExampleObject(
                        name = "validationError",
                        summary = "Validation error",
                        value = com.quality.config.SwaggerExamples.VALIDATION_ERROR
                    )
                }
            )
        ),
        @ApiResponse(
            responseCode = "409",
            description = ErrorCodeDescriptions.POST_409,
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(ref = "#/components/schemas/ErrorResponse"),
                examples = @io.swagger.v3.oas.annotations.media.ExampleObject(
                    value = com.quality.config.SwaggerExamples.CONFLICT_ERROR
                )
            )
        )
    })
    public ResponseEntity<Void> save(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Account data to create (without ID)", required = true)
            @Valid @RequestBody AccountDTO dto) {
        Account obj = service.save(convertToEntity(dto));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(obj.getIdAccount()).toUri();
        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{id}")
    @OpenApiHeaders
    @Operation(
        summary = "Update account", 
        description = "Updates an existing account. The ID must exist and document number/email must remain unique."
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Account updated successfully"),
        @ApiResponse(
            responseCode = "400",
            description = ErrorCodeDescriptions.PUT_400,
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(ref = "#/components/schemas/ErrorResponse"),
                examples = {
                    @io.swagger.v3.oas.annotations.media.ExampleObject(
                        name = "headerError",
                        summary = "Header error",
                        value = com.quality.config.SwaggerExamples.HEADER_VALIDATION_ERROR
                    ),
                    @io.swagger.v3.oas.annotations.media.ExampleObject(
                        name = "validationError",
                        summary = "Validation error",
                        value = com.quality.config.SwaggerExamples.VALIDATION_ERROR
                    )
                }
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = ErrorCodeDescriptions.PUT_404,
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(ref = "#/components/schemas/ErrorResponse"),
                examples = @io.swagger.v3.oas.annotations.media.ExampleObject(
                    value = com.quality.config.SwaggerExamples.RESOURCE_NOT_FOUND_ERROR
                )
            )
        ),
        @ApiResponse(
            responseCode = "409",
            description = ErrorCodeDescriptions.PUT_409,
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(ref = "#/components/schemas/ErrorResponse"),
                examples = @io.swagger.v3.oas.annotations.media.ExampleObject(
                    value = com.quality.config.SwaggerExamples.CONFLICT_ERROR
                )
            )
        )
    })
    public ResponseEntity<AccountDTO> update(
            @Parameter(description = "Account ID", required = true, example = "1")
            @PathVariable("id") Integer id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Updated account data", required = true)
            @Valid @RequestBody AccountDTO dto) {
        dto.setIdAccount(id);
        Account obj = service.update(convertToEntity(dto), id);
        return new ResponseEntity<>(convertToDto(obj), OK);
    }

    @DeleteMapping("/{id}")
    @OpenApiHeaders
    @Operation(
        summary = "Delete account", 
        description = "Deletes an account by its ID. Requires that the ID exists in the database."
    )
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Account deleted successfully"),
        @ApiResponse(
            responseCode = "400",
            description = ErrorCodeDescriptions.DELETE_400,
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(ref = "#/components/schemas/ErrorResponse"),
                examples = @io.swagger.v3.oas.annotations.media.ExampleObject(
                    value = com.quality.config.SwaggerExamples.HEADER_VALIDATION_ERROR
                )
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = ErrorCodeDescriptions.DELETE_404,
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(ref = "#/components/schemas/ErrorResponse"),
                examples = @io.swagger.v3.oas.annotations.media.ExampleObject(
                    value = com.quality.config.SwaggerExamples.RESOURCE_NOT_FOUND_ERROR
                )
            )
        )
    })
    public ResponseEntity<Void> delete(
            @Parameter(description = "Account ID", required = true, example = "1")
            @PathVariable("id") Integer id) {
        service.delete(id);
        return new ResponseEntity<>(NO_CONTENT);
    }

    private AccountDTO convertToDto(Account obj) {
        return mapper.map(obj, AccountDTO.class);
    }

    private Account convertToEntity(AccountDTO dto) {
        return mapper.map(dto, Account.class);
    }
}

