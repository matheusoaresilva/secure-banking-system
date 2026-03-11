package com.soares.secure_banking_system.domain.account;

import java.math.BigDecimal;

public class SavingsAccount extends Account{
    private BigDecimal interestRate;
    private Integer withdrawalsCount;

    //TODO: applyMonthlyInterest
}
