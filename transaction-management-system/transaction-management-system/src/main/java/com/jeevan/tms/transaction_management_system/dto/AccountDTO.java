package com.jeevan.tms.transaction_management_system.dto;

import lombok.Data;

@Data
public class AccountDTO {
    private Long accountId;
    private String holderName;
    private double balance;
    private double totalCredit;
    private double totalDebit;
    private String status;
}
