package com.doj0.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import com.doj0.enums.TransactionType;

public class Transaction {
    private UUID transactionId; 
    private TransactionType transactionType;
    private BigDecimal amount;
    private LocalDateTime timestamp;  

    public Transaction(
        UUID transactionId, 
        TransactionType transactionType, 
        BigDecimal amount
    ) {
        this.transactionId = transactionId; 
        this.transactionType = transactionType;
        this.amount = amount;
        timestamp = LocalDateTime.now();
    }

    public UUID geTransactionId() {
        return transactionId;
    }
    
    public TransactionType getTransactionType() {
        return transactionType;
    }
    
    public BigDecimal getAmount() {
        return amount;
    }
    
    public LocalDateTime getTimeStamp() {
        return timestamp;
    }
    
}
