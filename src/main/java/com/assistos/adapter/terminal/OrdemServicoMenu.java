package com.assistos.adapter.terminal;

import com.assistos.domain.OrdemServico;

import com.assistos.application.OrdemServicoService;

import java.util.Optional;
import java.util.Scanner;

public class OrdemServicoMenu {
    private final OrdemServicoService ordens;

    public OrdemServicoMenu(OrdemServicoService ordens) {
        this.ordens = ordens;
    }

    public void exibir(Scanner entrada) {
        while (true) {
            System.out.println("1. Abrir ordem de serviço");
            System.out.println("2. Consultar situação pelo protocolo");
            System.out.println("3. Avançar situação da ordem");
            System.out.println("0. Voltar");

            if (!entrada.hasNextLine()) {
                return;
            }
            switch (entrada.nextLine().strip()) {
                case "1" -> abrir(entrada);
                case "2" -> acompanhar(entrada, false);
                case "3" -> acompanhar(entrada, true);
                case "0" -> { return; }
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    private void abrir(Scanner entrada) {
        System.out.println("Informe o ID do cliente:");
        if (!entrada.hasNextLine()) {
            return;
        }
        String clienteId = entrada.nextLine();

        System.out.println("Informe o aparelho (modelo ou descrição):");
        if (!entrada.hasNextLine()) {
            return;
        }
        try {
            OrdemServico ordem = ordens.abrir(clienteId, entrada.nextLine());
            exibirOrdem(ordem);
        } catch (IllegalArgumentException erro) {
            System.out.println(erro.getMessage());
        }
    }

    private void acompanhar(Scanner entrada, boolean avancar) {
        System.out.println("Informe o protocolo:");
        if (!entrada.hasNextLine()) {
            return;
        }
        String protocolo = entrada.nextLine();
        if (protocolo.isBlank()) {
            System.out.println("Informe um protocolo válido.");
            return;
        }
        Optional<OrdemServico> resultado = avancar ? ordens.avancar(protocolo) : ordens.consultar(protocolo);
        resultado.ifPresentOrElse(this::exibirOrdem, () -> System.out.println("Ordem não encontrada."));
    }

    private void exibirOrdem(OrdemServico ordem) {
        System.out.println("Protocolo: " + ordem.protocolo());
        System.out.println("Aparelho: " + ordem.aparelho());
        System.out.println("Situação: " + ordem.status().descricao());
    }
}
