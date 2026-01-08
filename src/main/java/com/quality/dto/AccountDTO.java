package com.quality.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Schema(description = "DTO for Account management")
public class AccountDTO {
    
    @Schema(description = "Account unique identifier", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Integer idAccount;

    @NotNull(message = "Document number is required")
    @NotEmpty(message = "Document number cannot be empty")
    @Size(min = 8, max = 8, message = "Document number must be exactly 8 characters")
    @Schema(description = "Unique document number", example = "12345678", requiredMode = Schema.RequiredMode.REQUIRED, minLength = 8, maxLength = 20)
    private String documentNumber;

    @NotNull(message = "First name is required")
    @NotEmpty(message = "First name cannot be empty")
    @Size(min = 3, max = 100, message = "First name must be between 3 and 100 characters")
    @Schema(description = "Account holder's first name", example = "Juan Carlos", requiredMode = Schema.RequiredMode.REQUIRED, minLength = 3, maxLength = 100)
    private String firstName;

    @NotNull(message = "Last name is required")
    @NotEmpty(message = "Last name cannot be empty")
    @Size(min = 3, max = 100, message = "Last name must be between 3 and 100 characters")
    @Schema(description = "Account holder's last name", example = "García", requiredMode = Schema.RequiredMode.REQUIRED, minLength = 3, maxLength = 100)
    private String lastName;

    @NotNull(message = "Second last name is required")
    @NotEmpty(message = "Second last name cannot be empty")
    @Size(min = 3, max = 100, message = "Second last name must be between 3 and 100 characters")
    @Schema(description = "Account holder's second last name", example = "López", requiredMode = Schema.RequiredMode.REQUIRED, minLength = 3, maxLength = 100)
    private String secondLastName;

    @NotNull(message = "Email is required")
    @NotEmpty(message = "Email cannot be empty")
    @Email(message = "Email must be valid")
    @Size(max = 255, message = "Email must not exceed 255 characters")
    @Schema(description = "Account holder's email address", example = "juan.garcia@example.com", requiredMode = Schema.RequiredMode.REQUIRED, maxLength = 255)
    private String email;

    @Schema(description = "List of bank accounts associated with this account", accessMode = Schema.AccessMode.READ_ONLY)
    private List<BankAccountDTO> bankAccounts;
}
