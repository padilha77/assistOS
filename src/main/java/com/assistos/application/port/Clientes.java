package com.assistos.application.port;

import com.assistos.domain.Cliente;
import java.util.List;

public interface Clientes {
    void salvar(Cliente cliente);
    List<Cliente> listar();
    Cliente buscarPorId(String id);
    void excluir(String id);
    boolean atualizar(Cliente cliente);
}
