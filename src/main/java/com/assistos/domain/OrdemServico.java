package com.assistos.domain;

public record OrdemServico(String protocolo, String clienteId, String aparelho, StatusOrdem status) {
    public OrdemServico avancar() {
        return new OrdemServico(protocolo, clienteId, aparelho, status.proximo());
    }
}
