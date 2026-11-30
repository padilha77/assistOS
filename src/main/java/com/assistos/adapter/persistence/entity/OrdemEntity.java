package com.assistos.adapter.persistence.entity;

import com.assistos.domain.OrdemServico;
import com.assistos.domain.StatusOrdem;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "ordens")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class OrdemEntity {
    @Id
    private String protocolo;
    private String clienteId;
    private String aparelho;
    @Enumerated(EnumType.STRING)
    private StatusOrdem status;

    public OrdemEntity(OrdemServico dados) {
        protocolo = dados.protocolo();
        clienteId = dados.clienteId();
        aparelho = dados.aparelho();
        status = dados.status();
    }

    public OrdemServico toDomain() {
        return new OrdemServico(protocolo, clienteId, aparelho, status);
    }
}
