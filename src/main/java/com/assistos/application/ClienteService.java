package com.assistos.application;

import com.assistos.domain.Cliente;
import com.assistos.application.port.Clientes;

import java.security.SecureRandom;
import java.util.List;

public class ClienteService {
    private final Clientes clientes;
    private final SecureRandom gerador = new SecureRandom();

    public ClienteService(Clientes clientes) {
        this.clientes = clientes;
    }

    public Cliente cadastrar(String nome, String cpf, String telefone, String email, String rg) {
        String id;
        do {
            id = Long.toString(gerador.nextLong(Long.MAX_VALUE));
        } while (buscarPorId(id) != null);
        Cliente cliente = new Cliente(nome, cpf, telefone, email, rg, id);
        verificarDuplicidade(cliente);
        clientes.salvar(cliente);
        return cliente;
    }

    public boolean atualizar(Cliente cliente) {
        verificarDuplicidade(cliente);
        return clientes.atualizar(cliente);
    }

    private void verificarDuplicidade(Cliente novo) {
        boolean repetido = listar().stream().filter(c -> !c.id().equals(novo.id()))
                .anyMatch(c -> c.cpf().equals(novo.cpf()) || c.telefone().equals(novo.telefone())
                        || c.rg().equals(novo.rg()) || c.email().equalsIgnoreCase(novo.email()));
        if (repetido) {
            throw new IllegalArgumentException("Outro cliente já usa esse CPF, email, telefone ou RG.");
        }
    }

    public List<Cliente> listar() {
        return clientes.listar();
    }

    public Cliente buscarPorId(String id) {
        return clientes.buscarPorId(id);
    }

    public void excluir(String id) {
        clientes.excluir(id);
    }
}
