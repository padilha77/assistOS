package com.assistos.repository;

import com.assistos.model.OrdemServico;
import com.assistos.service.port.Ordens;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class OrdemServicoRepository implements Ordens {
    private final Map<String, OrdemServico> ordens = new HashMap<>();

    @Override
    public Optional<OrdemServico> buscar(String protocolo) {
        return Optional.ofNullable(ordens.get(protocolo));
    }

    @Override
    public void salvar(OrdemServico ordem) {
        ordens.put(ordem.protocolo(), ordem);
    }
}
