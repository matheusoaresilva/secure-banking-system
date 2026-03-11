package com.soares.secure_banking_system.domain.account;

import com.soares.secure_banking_system.domain.entity.Customer;
import com.soares.secure_banking_system.domain.enums.AccountStatus;
import com.soares.secure_banking_system.domain.transaction.Transaction;


import java.math.BigDecimal;
import java.util.List;

public abstract class Account {
    private Long id;
    private String number;
    private BigDecimal balance;
    private Customer holder;
    private Branch branch;
    private AccountStatus status;
    private List<Transaction> transactions;

    //TODO: deposit, withdraw, getAccountType, transfer, calculateYield, getStatement

}
