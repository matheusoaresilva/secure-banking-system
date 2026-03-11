package com.soares.secure_banking_system.domain.transaction;

import com.soares.secure_banking_system.domain.account.Account;
import com.soares.secure_banking_system.domain.enums.TransactionType;

public class Transfer extends Transaction{
    private Account targetAccount;
    private TransactionType transferType;
    private String pixKey;

}
