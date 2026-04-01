package com.capgemini_sprint_petshop_group11.backend.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransactionDTO {

    private Long transactionId;

    @NotNull(message = "Customer ID is required for a transaction")
    private Long customerId;

    @NotNull(message = "Pet ID is required for a transaction")
    private Long petId;

    @NotNull(message = "Transaction date is mandatory")
    @PastOrPresent(message = "Transaction date cannot be in the future")
    private Date transactionDate;

    @NotNull(message = "Transaction amount is mandatory")
    @DecimalMin(value = "0.01", message = "Transaction amount must be greater than zero")
    @Digits(integer = 8, fraction = 2, message = "Amount must have up to 8 integer digits and 2 decimals")
    private Double amount;

    @NotBlank(message = "Transaction status is mandatory")
    @Pattern(regexp = "SUCCESS|FAILED", message = "Status must be SUCCESS or FAILED")
    private String transactionStatus;
}