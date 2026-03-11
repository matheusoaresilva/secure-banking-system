package com.soares.secure_banking_system.domain.transaction;

import com.soares.secure_banking_system.domain.account.Account;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public abstract class Transaction {
    private UUID uuid;
    private BigDecimal amount;
    private LocalDateTime timestamp;
    private String description;
    private Account sourceAccount;

    //TODO: execute, revert, getTransactionType
}
