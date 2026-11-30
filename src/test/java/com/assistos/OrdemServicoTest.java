package com.assistos;

import com.assistos.domain.OrdemServico;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.junit.jupiter.api.Test;

import com.assistos.domain.Cliente;
import com.assistos.domain.StatusOrdem;
import com.assistos.adapter.persistence.repository.ClienteRepository;
import com.assistos.application.OrdemServicoService;

import java.util.Locale;

@SpringBootTest
@org.springframework.test.context.ActiveProfiles("test")
@Transactional
class OrdemServicoTest {
    @Autowired ClienteRepository clientes;
    @Autowired OrdemServicoService ordens;

    @Test
    void acompanhaOrdemDaAberturaAEntrega() {
        clientes.salvar(new Cliente("Cliente de teste", "12345678901", "42900000000",
                "teste@example.com", "123456789", "cliente-1"));

        rejeitar(() -> ordens.abrir("inexistente", "Notebook"));
        rejeitar(() -> ordens.abrir("cliente-1", " "));

        OrdemServico ordem = ordens.abrir(" cliente-1 ", " Notebook ");
        String consulta = " " + ordem.protocolo().toUpperCase(Locale.ROOT) + " ";
        verificar(ordens.consultar(consulta).orElseThrow().equals(ordem), "Consulta pelo protocolo");
        verificar(ordem.status() == StatusOrdem.RECEBIDO, "Situação inicial");
        verificar(ordem.aparelho().equals("Notebook"), "Descrição do aparelho");
        verificar(ordens.consultar("inexistente").isEmpty(), "Protocolo desconhecido na consulta");
        verificar(ordens.avancar("inexistente").isEmpty(), "Protocolo desconhecido no avanço");

        for (StatusOrdem esperado : new StatusOrdem[] {
                StatusOrdem.EM_ANALISE, StatusOrdem.EM_REPARO, StatusOrdem.PRONTO,
                StatusOrdem.ENTREGUE, StatusOrdem.ENTREGUE
        }) {
            verificar(ordens.avancar(consulta).orElseThrow().status() == esperado, "Avanço para " + esperado);
            verificar(ordens.consultar(consulta).orElseThrow().status() == esperado, "Consulta de " + esperado);
        }

        System.out.println("Fluxo de ordens de serviço verificado.");
    }

    private static void rejeitar(Runnable operacao) {
        try {
            operacao.run();
        } catch (IllegalArgumentException esperado) {
            return;
        }
        throw new AssertionError("A abertura inválida deveria ser rejeitada.");
    }

    private static void verificar(boolean condicao, String descricao) {
        if (!condicao) {
            throw new AssertionError(descricao);
        }
    }
}
