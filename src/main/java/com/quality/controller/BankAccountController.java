package com.quality.controller;

import com.quality.config.ErrorCodeDescriptions;
import com.quality.config.OpenApiHeaders;
import com.quality.dto.BankAccountDTO;
import com.quality.model.BankAccount;
import com.quality.service.implement.BankAccountServiceImplement;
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
import java.util.UUID;

import static org.springframework.http.HttpStatus.NO_CONTENT;
import static org.springframework.http.HttpStatus.OK;

@RestController
@RequestMapping("/bank-accounts")
@RequiredArgsConstructor
@Tag(name = "Bank Accounts", description = "CRUD operations for bank account management")
public class BankAccountController {
    private final BankAccountServiceImplement service;
    @Qualifier("defaultMapper")
    private final ModelMapper mapper;

    @GetMapping
    @OpenApiHeaders
    @Operation(summary = "List all bank accounts", description = "Retrieves all bank accounts.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "List retrieved successfully"),
        @ApiResponse(responseCode = "400", description = ErrorCodeDescriptions.GET_ALL_400)
    })
    public ResponseEntity<List<BankAccountDTO>> findAll() {
        List<BankAccountDTO> list = service.findAll().stream().map(this::convertToDto).collect(Collectors.toList());
        return new ResponseEntity<>(list, OK);
    }

    @GetMapping("/{id}")
    @OpenApiHeaders
    @Operation(summary = "Get bank account by ID", description = "Retrieves a specific bank account.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Bank account found successfully"),
        @ApiResponse(responseCode = "404", description = ErrorCodeDescriptions.GET_BY_ID_404)
    })
    public ResponseEntity<BankAccountDTO> findById(
            @Parameter(description = "Bank Account ID", required = true, example = "1")
            @PathVariable("id") Integer id) {
        BankAccount obj = service.findById(id);
        return new ResponseEntity<>(this.convertToDto(obj), OK);
    }

    @GetMapping("/account/{idAccount}")
    @OpenApiHeaders
    @Operation(summary = "Get bank accounts by account ID", description = "Retrieves all bank accounts for a specific account.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Bank accounts retrieved successfully"),
        @ApiResponse(responseCode = "404", description = ErrorCodeDescriptions.GET_BY_ID_404)
    })
    public ResponseEntity<List<BankAccountDTO>> findByAccountId(
            @Parameter(description = "Account ID", required = true, example = "1")
            @PathVariable("idAccount") Integer idAccount) {
        List<BankAccountDTO> list = service.findByAccountId(idAccount).stream()
                .map(this::convertToDto).collect(Collectors.toList());
        return new ResponseEntity<>(list, OK);
    }

    @PostMapping
    @OpenApiHeaders
    @Operation(summary = "Create new bank account", description = "Creates a new bank account with auto-generated account number.")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Bank account created successfully"),
        @ApiResponse(responseCode = "400", description = ErrorCodeDescriptions.POST_400),
        @ApiResponse(responseCode = "404", description = "Account, Account Type or Currency not found"),
        @ApiResponse(responseCode = "409", description = ErrorCodeDescriptions.POST_409)
    })
    public ResponseEntity<Void> save(
            @Valid @RequestBody BankAccountDTO dto) {
        BankAccount bankAccount = new BankAccount();
        bankAccount.setBalance(dto.getBalance());
        bankAccount.setAccountNumber(generateAccountNumber());
        
        // Set nested objects with their IDs
        if (dto.getAccount() != null && dto.getAccount().getIdAccount() != null) {
            com.quality.model.Account account = new com.quality.model.Account();
            account.setIdAccount(dto.getAccount().getIdAccount());
            bankAccount.setAccount(account);
        }
        
        if (dto.getAccountType() != null && dto.getAccountType().getIdAccountType() != null) {
            com.quality.model.AccountType accountType = new com.quality.model.AccountType();
            accountType.setIdAccountType(dto.getAccountType().getIdAccountType());
            bankAccount.setAccountType(accountType);
        }
        
        if (dto.getCurrency() != null && dto.getCurrency().getIdCurrency() != null) {
            com.quality.model.Currency currency = new com.quality.model.Currency();
            currency.setIdCurrency(dto.getCurrency().getIdCurrency());
            bankAccount.setCurrency(currency);
        }
        
        BankAccount obj = service.save(bankAccount);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(obj.getIdBankAccount()).toUri();
        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{id}")
    @OpenApiHeaders
    @Operation(summary = "Update bank account", description = "Updates an existing bank account.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Bank account updated successfully"),
        @ApiResponse(responseCode = "404", description = ErrorCodeDescriptions.PUT_404)
    })
    public ResponseEntity<BankAccountDTO> update(
            @Parameter(description = "Bank Account ID", required = true, example = "1")
            @PathVariable("id") Integer id,
            @Valid @RequestBody BankAccountDTO dto) {
        BankAccount bankAccount = new BankAccount();
        bankAccount.setIdBankAccount(id);
        bankAccount.setBalance(dto.getBalance());
        
        // Set nested objects with their IDs
        if (dto.getAccount() != null && dto.getAccount().getIdAccount() != null) {
            com.quality.model.Account account = new com.quality.model.Account();
            account.setIdAccount(dto.getAccount().getIdAccount());
            bankAccount.setAccount(account);
        }
        
        if (dto.getAccountType() != null && dto.getAccountType().getIdAccountType() != null) {
            com.quality.model.AccountType accountType = new com.quality.model.AccountType();
            accountType.setIdAccountType(dto.getAccountType().getIdAccountType());
            bankAccount.setAccountType(accountType);
        }
        
        if (dto.getCurrency() != null && dto.getCurrency().getIdCurrency() != null) {
            com.quality.model.Currency currency = new com.quality.model.Currency();
            currency.setIdCurrency(dto.getCurrency().getIdCurrency());
            bankAccount.setCurrency(currency);
        }
        
        BankAccount obj = service.update(bankAccount, id);
        return new ResponseEntity<>(convertToDto(obj), OK);
    }

    @DeleteMapping("/{id}")
    @OpenApiHeaders
    @Operation(summary = "Delete bank account", description = "Deletes a bank account.")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Bank account deleted successfully"),
        @ApiResponse(responseCode = "404", description = ErrorCodeDescriptions.DELETE_404)
    })
    public ResponseEntity<Void> delete(
            @Parameter(description = "Bank Account ID", required = true, example = "1")
            @PathVariable("id") Integer id) {
        service.delete(id);
        return new ResponseEntity<>(NO_CONTENT);
    }

    private BankAccountDTO convertToDto(BankAccount obj) {
        return mapper.map(obj, BankAccountDTO.class);
    }

    /**
     * Generate a unique account number
     */
    private String generateAccountNumber() {
        return UUID.randomUUID().toString().replace("-", "").substring(0, 20);
    }
}
