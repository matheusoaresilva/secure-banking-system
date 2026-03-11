package com.soares.secure_banking_system.domain.entity;

import com.soares.secure_banking_system.domain.enums.EmployeeRole;

import java.math.BigDecimal;

public class Employee {
    private String employeeId;
    private EmployeeRole role;
    private BigDecimal salary;
    private IndividualPerson person;

    //TODO: approveLoan, getRole
}
