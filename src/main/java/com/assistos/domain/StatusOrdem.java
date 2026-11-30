package com.assistos.domain;


public enum StatusOrdem {
    RECEBIDO("Recebido"),
    EM_ANALISE("Em análise"),
    EM_REPARO("Em reparo"),
    PRONTO("Pronto para retirada"),
    ENTREGUE("Entregue");

    private final String descricao;

    StatusOrdem(String descricao) {
        this.descricao = descricao;
    }

    public String descricao() {
        return descricao;
    }

    public StatusOrdem proximo() {
        return switch (this) {
            case RECEBIDO -> EM_ANALISE;
            case EM_ANALISE -> EM_REPARO;
            case EM_REPARO -> PRONTO;
            case PRONTO -> ENTREGUE;
            case ENTREGUE -> ENTREGUE;
        };
    }
}
