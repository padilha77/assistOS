package com.assistos.adapter.persistence.entity;

import com.assistos.domain.Cliente;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "clientes")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ClienteEntity {
    private String nome;
    private String cpf;
    private String telefone;
    private String email;
    private String rg;
    @Id
    private String id;

    public ClienteEntity(Cliente dados) {
        nome = dados.nome();
        cpf = dados.cpf();
        telefone = dados.telefone();
        email = dados.email();
        rg = dados.rg();
        id = dados.id();
    }

    public Cliente toDomain() {
        return new Cliente(nome, cpf, telefone, email, rg, id);
    }
}
