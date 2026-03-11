package com.soares.secure_banking_system.interfaces;

import com.soares.secure_banking_system.domain.transaction.Transaction;

import java.math.BigDecimal;
import java.util.List;

public interface Operable {
        void deposit(BigDecimal amount);
        void withdraw(BigDecimal amount);
        List<Transaction> getStatement();
}
