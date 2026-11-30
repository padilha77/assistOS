package com.assistos.adapter.terminal;

import com.assistos.domain.Cliente;
import com.assistos.application.ClienteService;

import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.function.Function;

public class ClienteMenu {
    private final ClienteService clientes;
    private final OrdemServicoMenu ordens;

    public ClienteMenu(ClienteService clientes, OrdemServicoMenu ordens) {
        this.clientes = clientes;
        this.ordens = ordens;
    }

    public void menuCliente() {
        Scanner entrada = new Scanner(System.in);
        System.out.println("====== Bem-vindo ao AssistOS ======");
        while (true) {
            System.out.println("""
                    1. Cadastrar cliente
                    2. Listar clientes
                    3. Excluir cliente
                    4. Atualizar dados do cliente
                    5. Buscar cliente por ID
                    6. Ordens de serviço
                    0. Sair""");
            try {
                switch (ler(entrada, "Escolha uma opção:")) {
                    case "1" -> cadastrar(entrada);
                    case "2" -> listar();
                    case "3" -> excluir(entrada);
                    case "4" -> atualizar(entrada);
                    case "5" -> exibir(buscar(entrada));
                    case "6" -> ordens.exibir(entrada);
                    case "0" -> { return; }
                    default -> System.out.println("Opção inválida.");
                }
            } catch (IllegalArgumentException erro) {
                System.out.println(erro.getMessage());
            } catch (NoSuchElementException fimDaEntrada) {
                return;
            }
        }
    }

    private void cadastrar(Scanner entrada) {
        String nome = ler(entrada, "Nome:");
        if (nome.isEmpty()) {
            throw new IllegalArgumentException("Informe o nome do cliente.");
        }
        String cpf = lerCampo(entrada, "CPF", "[0-9]{11}", Cliente::cpf);
        String telefone = lerCampo(entrada, "Telefone", "[0-9]{11}", Cliente::telefone);
        String email = lerCampo(entrada, "Email", ".+", Cliente::email);
        String rg = lerCampo(entrada, "RG", "[0-9]{9}", Cliente::rg);
        Cliente cliente = clientes.cadastrar(nome, cpf, telefone, email, rg);
        System.out.println("Cliente cadastrado com sucesso! ID do cliente: " + cliente.id());
    }

    private String lerCampo(Scanner entrada, String rotulo, String formato, Function<Cliente, String> campo) {
        while (true) {
            String valor = ler(entrada, rotulo + ":");
            if (!valor.matches(formato)) {
                System.out.println(rotulo + " inválido. Tente novamente.");
            } else if (clientes.listar().stream().map(campo).anyMatch(valor::equalsIgnoreCase)) {
                System.out.println(rotulo + " já está em uso.");
            } else {
                return valor;
            }
        }
    }

    private Cliente buscar(Scanner entrada) {
        String id = ler(entrada, "ID do cliente:");
        Cliente cliente = clientes.buscarPorId(id);
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente não encontrado.");
        }
        return cliente;
    }

    private void listar() {
        var cadastrados = clientes.listar();
        if (cadastrados.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
        }
        cadastrados.forEach(c -> System.out.printf("Nome: %s | ID: %s%n", c.nome(), c.id()));
    }

    private void excluir(Scanner entrada) {
        clientes.excluir(buscar(entrada).id());
        System.out.println("Cliente excluído com sucesso!");
    }

    private void atualizar(Scanner entrada) {
        Cliente atual = buscar(entrada);
        System.out.println("Deixe em branco para manter o valor atual.");
        Cliente novo = new Cliente(
                editar(entrada, "Nome", atual.nome()),
                editar(entrada, "CPF", atual.cpf()),
                editar(entrada, "Telefone", atual.telefone()),
                editar(entrada, "Email", atual.email()),
                editar(entrada, "RG", atual.rg()), atual.id());
        System.out.println(clientes.atualizar(novo) ? "Cliente atualizado com sucesso!" : "Cliente não encontrado.");
    }

    private String editar(Scanner entrada, String campo, String atual) {
        String exibido = campo.equals("CPF") || campo.equals("RG") ? "********" : atual;
        String valor = ler(entrada, campo + " (atual: " + exibido + "):");
        return valor.isEmpty() ? atual : valor;
    }

    private String ler(Scanner entrada, String mensagem) {
        System.out.println(mensagem);
        return entrada.nextLine().strip();
    }

    private void exibir(Cliente c) {
        System.out.printf("Nome: %s%nCPF: %s%nRG: %s%nTelefone: %s%nEmail: %s%nID: %s%n",
                c.nome(), "********", "********", c.telefone(), c.email(), c.id());
    }
}
