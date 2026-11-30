package com.doj0.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.doj0.enums.TransactionType;

public class Transaction {
    private String transactionId; 
    private TransactionType transactionType;
    private BigDecimal amount;
    private LocalDateTime timestamp;  

    public Transaction(
        String transactionId, 
        TransactionType transactionType, 
        BigDecimal amount
    ) {
        this.transactionId = transactionId; 
        this.transactionType = transactionType;
        this.amount = amount;
        timestamp = LocalDateTime.now();
    }

    public String geTransactionId() {
        return null;
    }
    
    public TransactionType getTransactionType() {
        return null;
    }
    
    public BigDecimal getAmount() {
        return null;
    }
    
    public LocalDateTime getTimeStamp() {
        return null;
    }
    
}
