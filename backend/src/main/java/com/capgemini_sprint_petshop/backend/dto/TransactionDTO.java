package com.capgemini_sprint_petshop.backend.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

import java.util.Date;

@Data
@Builder
public class TransactionDTO {

    @NotNull(message = "Customer ID cannot be null")
    private Long customerId;

    @NotNull(message = "Pet ID cannot be null")
    private Long petId;

    private Date transactionDate;

    @NotNull(message = "Amount cannot be null")
    private Double amount;

    @NotNull(message = "Transaction status cannot be null")
    private String transactionStatus;
}