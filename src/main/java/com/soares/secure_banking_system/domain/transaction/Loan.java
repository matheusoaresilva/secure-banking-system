package com.soares.secure_banking_system.domain.transaction;

import com.soares.secure_banking_system.domain.entity.Customer;
import com.soares.secure_banking_system.interfaces.Taxable;

import java.math.BigDecimal;

public class Loan implements Taxable {
    private BigDecimal principalAmount;
    private BigDecimal interestRate;
    private Integer installmentCount;
    private Customer customer;

    @Override
    public Double calculateFee() {
        return 0.0;
    }

    @Override
    public void applyTax() {

    }

    //TODO: calculateFee
}
