package com.assistos.application;

import com.assistos.domain.OrdemServico;

import com.assistos.domain.StatusOrdem;
import com.assistos.application.port.Clientes;
import com.assistos.application.port.Ordens;

import java.util.Locale;
import java.util.Optional;
import java.util.UUID;

public class OrdemServicoService {
    private final Clientes clientes;
    private final Ordens ordens;

    public OrdemServicoService(Clientes clientes, Ordens ordens) {
        this.clientes = clientes;
        this.ordens = ordens;
    }

    public OrdemServico abrir(String clienteId, String aparelho) {
        String id = clienteId.strip();
        String descricao = aparelho.strip();
        if (clientes.buscarPorId(id) == null) {
            throw new IllegalArgumentException("Cliente não encontrado.");
        }
        if (descricao.isEmpty()) {
            throw new IllegalArgumentException("Informe o aparelho.");
        }

        String protocolo;
        do {
            protocolo = UUID.randomUUID().toString();
        } while (ordens.buscar(protocolo).isPresent());
        OrdemServico ordem = new OrdemServico(protocolo, id, descricao, StatusOrdem.RECEBIDO);
        ordens.salvar(ordem);
        return ordem;
    }

    public Optional<OrdemServico> consultar(String protocolo) {
        return ordens.buscar(normalizar(protocolo));
    }

    public Optional<OrdemServico> avancar(String protocolo) {
        Optional<OrdemServico> atualizada = consultar(protocolo).map(OrdemServico::avancar);
        atualizada.ifPresent(ordens::salvar);
        return atualizada;
    }

    private String normalizar(String protocolo) {
        return protocolo.strip().toLowerCase(Locale.ROOT);
    }
}
