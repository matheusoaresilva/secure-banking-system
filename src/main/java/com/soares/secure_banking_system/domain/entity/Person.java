package com.soares.secure_banking_system.domain.entity;

import java.time.LocalDate;

public abstract class  Person {
    private Long id;
    private String name;

    private LocalDate registrationDate;
    private boolean active;

    public abstract boolean validateDocument(String doc);

    public String getName() {
        return name;
    }


    public LocalDate getRegistrationDate() {
        return registrationDate;
    }


    public boolean isActive() {
        return active;
    }



}
