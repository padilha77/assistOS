package com.assistos.view;

import com.assistos.model.Cliente;
import com.assistos.repository.ClienteRepository;
import com.assistos.service.ClienteService;
import com.assistos.service.OrdemServicoService;

import java.util.List;
import java.util.Scanner;

public class ClienteMenu {
    private final ClienteRepository clienteRepository = new ClienteRepository();
    private final OrdemServicoMenu ordemServicoMenu =
            new OrdemServicoMenu(new OrdemServicoService(clienteRepository));

    public void menuCliente() {
        System.out.println("====== Bem Vindo ao AssistOS ======");
        Scanner sc = new Scanner(System.in);
        while (true) {

        System.out.println("1. Cadastrar Cliente ");
        System.out.println("2. Listar Clientes ");
        System.out.println("3. Excluir Cliente ");
        System.out.println("4. Atualizar Dados do Cliente ");
        System.out.println("5. Buscar Cliente por ID ");
        System.out.println("6. Ordens de serviço");
        System.out.println("0. Sair ");
        System.out.println("Escolha uma das opções acima: ");

        if (!sc.hasNextLine()) {
            return;
        }
        String opcao = sc.nextLine().trim();

        switch (opcao) {
            // Cadastrar novo cliente
            case "1":
                ClienteService clienteService = new ClienteService();


                System.out.println("Digite o nome do cliente: ");
                if (!sc.hasNextLine()) {
                    return;
                }
                String nome = sc.nextLine().strip();
                if (nome.isBlank()) {
                    System.out.println("Informe o nome do cliente.");
                    break;
                }

                // cpf
                String cpf;
                while (true) {
                    System.out.println("Digite o cpf do cliente: ");
                    if (!sc.hasNextLine()) {
                        return;
                    }
                    cpf = sc.nextLine().trim();

                    if (!cpf.matches("[0-9]{11}")) {
                        System.out.println("Erro: o CPF deve conter exatamente 11 digitos, sem pontos ou traços!");
                        continue;
                    }

                    if (clienteService.cpfJaExiste(cpf, clienteRepository.listar())) {
                        System.out.println("CPF já está em uso, digite outro.");
                        continue;
                    }

                    break;
                }

                // tel
                String telefone;
                while (true) {
                    System.out.println("Digite o telefone do cliente: ");
                    if (!sc.hasNextLine()) {
                        return;
                    }
                    telefone = sc.nextLine().trim();

                    if (telefone.isBlank()) {
                        System.out.println("Por favor preencha esse campo!");
                        continue;
                    } else if (!telefone.matches("^[0-9]{11}$")) {
                        System.out.println("Erro: o telefone deve conter exatamente 11 digitos, sem pontos ou traços!");
                        continue;
                    }
                    if (clienteService.telefoneJaExiste(telefone, clienteRepository.listar())) {
                        System.out.println("Telefone já está em uso, digite outro.");
                        continue;
                    }
                    break;
                }

                // email
                String email;
                while (true) {
                    System.out.println("Digite o email do cliente: ");
                    if (!sc.hasNextLine()) {
                        return;
                    }
                    email = sc.nextLine().trim();

                    if (email.isBlank()) {
                        System.out.println("Por favor preencha esse campo!");
                        continue;
                    }
                    if (clienteService.emailJaExiste(email, clienteRepository.listar())) {
                        System.out.println("Este email já está em uso, digite outro.");
                        continue;
                    }
                    break;
                }

                // rg
                String rg;
                while(true) {
                    System.out.println("Digite o rg do cliente: ");
                    if (!sc.hasNextLine()) {
                        return;
                    }
                    rg = sc.nextLine().trim();

                    if (rg.isBlank()) {
                        System.out.println("Por favor preencha esse campo!");
                        continue;
                    } else if (!rg.matches("^[0-9]{9}$")) {
                        System.out.println("Erro: o RG deve conter exatamente 9 digitos, sem pontos ou traços!");
                        continue;
                    }
                    if (clienteService.rgJaExiste(rg, clienteRepository.listar())) {
                        System.out.println("RG já está em uso, digite outro.");
                        continue;
                    }
                    break;
                }

                // verifica se já existe cliente cadastrado com ese cpf, email, telefone ou rg
                Cliente dadosInformado = new Cliente(nome, cpf, telefone, email, rg, "");
                if (clienteService.jaExisteCadastro(dadosInformado, clienteRepository.listar())){
                    System.out.println("Já existe um cliente com esse CPF, email, telefone ou RG.");
                    break;
                }

                // ID

                String id = clienteService.gerarId();

                Cliente cliente = new Cliente(nome, cpf, telefone, email, rg, id);   // retirado id do construtor

                clienteRepository.salvar(cliente);

                System.out.println("Cliente cadastrado com sucesso!");
                System.out.println("ID do cliente: " + id);
                System.out.println("==============================");
                break;

            // Listar clientes
            case "2": System.out.println("====== Listar clientes ======");
                List<Cliente> clientes = clienteRepository.listar();
                if (clientes.isEmpty()) {
                    System.out.println("Nenhum cliente cadastrado.");
                    break;
                }
                for (Cliente c : clientes) {
                    exibirDadosCliente(c);
                }
                break;
            // Excluir cliente
            case "3":

                System.out.println("Digite o ID do cliente que deseja excluir: ");
                if (!sc.hasNextLine()) {
                    return;
                }
                String idExcluir = sc.nextLine().strip();
                if (idExcluir.isBlank()) {
                    System.out.println("Informe o ID do cliente.");
                    break;
                }
                if (clienteRepository.buscarPorId(idExcluir) == null) {
                    System.out.println("Cliente não encontrado.");
                    break;
                }
                clienteRepository.excluir(idExcluir);

                System.out.println("Cliente excluído com sucesso!");
                System.out.println("==============================" );
                break;

            // Atualizar dados do cliente
            case "4":
                atualizarCliente(sc);
                break;


            // Buscar cliente
            case "5":
                try {
                    System.out.println("Digite o ID do cliente: ");
                    String idCliente = sc.nextLine().trim();

                    if (idCliente.isBlank()) {
                        throw new IllegalArgumentException("Por favor preencha esse campo!");
                    }

                    Cliente clienteEncontrado = clienteRepository.buscarPorId(idCliente);

                    if (clienteEncontrado != null) {
                        exibirDadosCliente(clienteEncontrado);
                        System.out.println("==============================");
                    } else {
                        System.out.println("Cliente não encontrado!");
                        System.out.println("==============================");
                    }

                }catch (IllegalArgumentException e) {
                    System.out.println("Erro: " + e.getMessage());
                    System.out.println("==============================");
                }
                break;

            case "6":
                ordemServicoMenu.exibir(sc);
                break;

            // Encerrar programa
            case "0":
                System.out.println("Saindo...");
                return;

            default:
                System.out.println("Opção inválida.");

        }
        }

    }

    private void atualizarCliente(Scanner sc) {
        System.out.println("Digite o ID do cliente que deseja atualizar: ");
        String id = sc.nextLine().trim();
        Cliente cadastrado = clienteRepository.buscarPorId(id);
        if (cadastrado == null) {
            System.out.println("Cliente não encontrado.");
            System.out.println("==============================");
            return;
        }

        System.out.println("Deixe em branco para manter o valor atual.");
        String nome = lerNovoValor(sc, "Nome", cadastrado.getNome());
        String cpf = lerNovoValor(sc, "CPF", cadastrado.getCpf());
        String telefone = lerNovoValor(sc, "Telefone", cadastrado.getTelefone());
        String email = lerNovoValor(sc, "Email", cadastrado.getEmail());
        String rg = lerNovoValor(sc, "RG", cadastrado.getRg());

        Cliente atualizado = new Cliente(nome, cpf, telefone, email, rg, id);
        ClienteService clienteService = new ClienteService();

        if (clienteService.jaExisteCadastro(atualizado, clienteRepository.listar())) {
            System.out.println("Outro cliente já usa esse CPF, email, telefone ou RG.");
            return;
        }
        if (clienteRepository.atualizar(atualizado)) {
            System.out.println("Cliente atualizado com sucesso!");
            System.out.println("==============================");
        } else {
            System.out.println("Cliente não encontrado.");
            System.out.println("==============================");
        }
    }

    private String lerNovoValor(Scanner sc, String campo, String valorAtual) {
        System.out.println(campo + " (atual: " + valorAtual + "): ");
        String novoValor = sc.nextLine().trim();
        return novoValor.isEmpty() ? valorAtual : novoValor;
    }

    private void exibirDadosCliente(Cliente cliente) {
        System.out.println("Nome: " + cliente.getNome());
        System.out.println("CPF: " + cliente.getCpf());
        System.out.println("RG: " + cliente.getRg());
        System.out.println("Telefone: " + cliente.getTelefone());
        System.out.println("Email: " + cliente.getEmail());
        System.out.println("ID: " + cliente.getId());
        System.out.println("==============================");
    }

}
