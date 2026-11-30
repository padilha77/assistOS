package com.assistos.adapter.persistence.repository;

import com.assistos.domain.OrdemServico;
import com.assistos.adapter.persistence.entity.OrdemEntity;
import com.assistos.application.port.Ordens;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository
@Transactional
public class OrdemServicoRepository implements Ordens {
    private final EntityManager dados;

    public OrdemServicoRepository(EntityManager dados) {
        this.dados = dados;
    }

    public Optional<OrdemServico> buscar(String protocolo) {
        return Optional.ofNullable(dados.find(OrdemEntity.class, protocolo)).map(OrdemEntity::toDomain);
    }

    public void salvar(OrdemServico ordem) {
        dados.merge(new OrdemEntity(ordem));
    }
}
