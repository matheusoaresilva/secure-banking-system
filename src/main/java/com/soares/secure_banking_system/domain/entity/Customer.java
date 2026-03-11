package com.soares.secure_banking_system.domain.entity;

import com.soares.secure_banking_system.domain.enums.CustomerSegment;

public class Customer {

    private Person person;
    private Integer creditScore;
    private CustomerSegment segment;
    private Employee accountManager;

    //TODO: openAccount, getAccounts, calculateCreditLimit

}
