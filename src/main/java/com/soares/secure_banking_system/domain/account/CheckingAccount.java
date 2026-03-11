package com.soares.secure_banking_system.domain.account;

import com.soares.secure_banking_system.interfaces.Taxable;

import java.math.BigDecimal;

public class CheckingAccount extends Account implements Taxable {
    private BigDecimal overdraftLimit;
    private Integer billingDueDay;
    private BigDecimal maintenanceFee;

    @Override
    public Double calculateFee() {
        return 0.0;
    }

    @Override
    public void applyTax() {

    }

    //TODO: withdraw, calculateFee, calculateYield, chargeMonthlyFee
}
