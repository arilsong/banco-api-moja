package com.bca.api.dto;

import lombok.Data;

@Data
public class TransferInitiateRequest {
    private String fromAccount;
    private String toAccount;
    private String toAccountType;
    private String currency;
    private String amount;
}
