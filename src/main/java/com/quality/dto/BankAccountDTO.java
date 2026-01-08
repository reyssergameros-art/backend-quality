package com.quality.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Schema(description = "DTO for Bank Account management")
public class BankAccountDTO {
    
    @Schema(description = "Bank account unique identifier", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Integer idBankAccount;

    @NotNull(message = "Account is required")
    @Valid
    @Schema(description = "Associated account (with idAccount)", requiredMode = Schema.RequiredMode.REQUIRED)
    private AccountReferenceDTO account;

    @NotNull(message = "Account type is required")
    @Valid
    @Schema(description = "Account type details (with idAccountType)", requiredMode = Schema.RequiredMode.REQUIRED)
    private AccountTypeReferenceDTO accountType;

    @NotNull(message = "Currency is required")
    @Valid
    @Schema(description = "Currency details (with idCurrency)", requiredMode = Schema.RequiredMode.REQUIRED)
    private CurrencyReferenceDTO currency;

    @DecimalMin(value = "0.0", message = "Balance cannot be negative")
    @Schema(description = "Account balance", example = "0.00", requiredMode = Schema.RequiredMode.REQUIRED)
    private BigDecimal balance;

    @Schema(description = "Bank account number", example = "1234567890", accessMode = Schema.AccessMode.READ_ONLY)
    private String accountNumber;

    @Schema(description = "Account creation date", accessMode = Schema.AccessMode.READ_ONLY)
    private LocalDateTime createdAt;
}
