package com.assistos.service.port;

import com.assistos.model.OrdemServico;
import java.util.Optional;

public interface Ordens {
    Optional<OrdemServico> buscar(String protocolo);
    void salvar(OrdemServico ordem);
}
