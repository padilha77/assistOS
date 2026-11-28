package com.assistos.service;

import com.assistos.model.OrdemServico;
import com.assistos.model.StatusOrdem;
import com.assistos.repository.ClienteRepository;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public class OrdemServicoService {
    private final ClienteRepository clientes;
    private final Map<String, OrdemServico> ordens = new HashMap<>();

    public OrdemServicoService(ClienteRepository clientes) {
        this.clientes = clientes;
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
        } while (ordens.containsKey(protocolo));
        OrdemServico ordem = new OrdemServico(protocolo, id, descricao, StatusOrdem.RECEBIDO);
        ordens.put(protocolo, ordem);
        return ordem;
    }

    public Optional<OrdemServico> consultar(String protocolo) {
        return Optional.ofNullable(ordens.get(normalizar(protocolo)));
    }

    public Optional<OrdemServico> avancar(String protocolo) {
        return Optional.ofNullable(ordens.computeIfPresent(
                normalizar(protocolo), (codigo, ordem) -> ordem.avancar()));
    }

    private String normalizar(String protocolo) {
        return protocolo.strip().toLowerCase(Locale.ROOT);
    }
}
