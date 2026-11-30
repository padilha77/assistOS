package com.assistos.domain;

public record Cliente(String nome, String cpf, String telefone, String email, String rg, String id) {
    public Cliente {
        if (nome == null || nome.isBlank() || email == null || email.isBlank()) {
            throw new IllegalArgumentException("Informe nome e email.");
        }
        if (cpf == null || !cpf.matches("[0-9]{11}") || telefone == null || !telefone.matches("[0-9]{11}")) {
            throw new IllegalArgumentException("CPF e telefone devem ter 11 dígitos.");
        }
        if (rg == null || !rg.matches("[0-9]{9}")) {
            throw new IllegalArgumentException("O RG deve ter 9 dígitos.");
        }
    }
}
