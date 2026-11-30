package com.assistos.adapter.persistence.repository;

import com.assistos.domain.Cliente;
import com.assistos.adapter.persistence.entity.ClienteEntity;
import com.assistos.application.port.Clientes;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class ClienteRepository implements Clientes {
    private final EntityManager dados;

    public ClienteRepository(EntityManager dados) {
        this.dados = dados;
    }

    public void salvar(Cliente cliente) {
        dados.persist(new ClienteEntity(cliente));
    }

    public List<Cliente> listar() {
        return dados.createQuery("select c from ClienteEntity c order by c.nome, c.id", ClienteEntity.class)
                .getResultList().stream().map(ClienteEntity::toDomain).toList();
    }

    public Cliente buscarPorId(String id) {
        ClienteEntity entidade = dados.find(ClienteEntity.class, id);
        return entidade == null ? null : entidade.toDomain();
    }

    public void excluir(String id) {
        ClienteEntity entidade = dados.find(ClienteEntity.class, id);
        if (entidade != null) {
            dados.remove(entidade);
        }
    }

    public boolean atualizar(Cliente cliente) {
        if (dados.find(ClienteEntity.class, cliente.id()) == null) {
            return false;
        }
        dados.merge(new ClienteEntity(cliente));
        return true;
    }
}
