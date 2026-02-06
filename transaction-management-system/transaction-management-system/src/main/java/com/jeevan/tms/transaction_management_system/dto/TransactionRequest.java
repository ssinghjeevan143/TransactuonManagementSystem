package com.jeevan.tms.transaction_management_system.dto;

import lombok.Data;

@Data
public class TransactionRequest {
    private Long accountId;
    private Double amount;
    private String type;
}
