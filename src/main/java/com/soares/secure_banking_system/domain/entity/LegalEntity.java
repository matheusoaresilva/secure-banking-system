package com.soares.secure_banking_system.domain.entity;

public class LegalEntity extends Person{
    private String legalName;
    private String cnpj;
    private String tradeName;


    @Override
    public boolean validateDocument(String doc) {
        return false;
    }
}
