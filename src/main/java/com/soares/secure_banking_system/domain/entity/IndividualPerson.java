package com.soares.secure_banking_system.domain.entity;

import java.time.LocalDate;

public class IndividualPerson extends Person{
    private LocalDate dateOfBirth;
    private String occupation;
    private String cpf;


    @Override
    public boolean validateDocument(String doc) {
        return false;
    }
}
