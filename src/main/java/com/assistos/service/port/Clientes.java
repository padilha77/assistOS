package com.assistos.service.port;

import com.assistos.model.Cliente;
import java.util.List;

public interface Clientes {
    void salvar(Cliente cliente);
    List<Cliente> listar();
    Cliente buscarPorId(String id);
    void excluir(String id);
    boolean atualizar(Cliente cliente);
}
