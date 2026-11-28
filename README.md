# AssistOS

**Sistema de gestão para assistências técnicas | Java**

O AssistOS é um projeto pessoal de desenvolvimento de software, criado para simplificar o gerenciamento de clientes, equipamentos e ordens de serviço em assistências técnicas.

O objetivo é construir uma aplicação organizada, funcional e escalável, evoluindo gradualmente de um sistema em Java para uma solução completa de gestão.

## Sobre o projeto

O AssistOS nasceu de uma ideia simples: transformar meus estudos em algo real.

Em vez de desenvolver apenas exercícios isolados, decidi construir um sistema que pudesse acompanhar minha evolução como desenvolvedor, colocando em prática novos conceitos, tecnologias e boas práticas ao longo do caminho.

Minha intenção é ir além de um projeto de portfólio. Quero desenvolver uma aplicação que, futuramente, possa ser utilizada por negócios reais.

## Tecnologias

**Atualmente:**
- Java 21, Spring Boot 4.1.2, Maven e JUnit Jupiter
- Programação Orientada a Objetos (POO)
- Collections Framework
- Git e GitHub

**Planejadas para as próximas versões:**
- PostgreSQL
- Spring Data JPA
- Spring Security
- HTML, CSS e JavaScript
- Docker

## Como executar

Com JDK 21 e Maven 3.9 instalados, abra o terminal na pasta do `pom.xml` e execute:

```powershell
mvn clean package
java -jar target/assistos-0.1.0.jar
```

O primeiro comando compila, executa os testes e gera o JAR. O segundo abre o menu interativo. Para rodar apenas os testes, use `mvn test`. No IntelliJ, abra o projeto pelo `pom.xml` e execute a classe `com.assistos.Mains`.

## Acompanhamento de aparelhos

1. Cadastre o cliente na opção `1` do menu principal e copie o ID exibido.
2. Entre na opção `6` e abra uma ordem com o ID do cliente e a descrição do aparelho. Guarde o protocolo gerado.
3. Consulte o aparelho e sua situação na opção `2` do menu de ordens. Use a opção `3` para avançar o atendimento.

A ordem passa por **Recebido → Em análise → Em reparo → Pronto para retirada → Entregue**. O cadastro, a consulta e o avanço usam o mesmo terminal. O protótipo armazena as ordens em memória e encerra a consulta quando o programa é fechado. O acesso web separado para o cliente e a persistência ficam para próximas etapas.

## Funcionalidades

O desenvolvimento será dividido em etapas, conforme a evolução do projeto.

**Versão 0.1 — Gerenciamento de clientes (em desenvolvimento)**

- [x] Modelagem da entidade Cliente
- [x] Estrutura inicial de armazenamento em memória
- [x] Métodos de armazenamento e consulta
- [x] Cadastro integrado ao menu, com geração automática de ID
- [x] Verificação de CPF, email, telefone e RG duplicados durante o cadastro
- [x] Listagem de clientes
- [x] Busca por identificador (ID)
- [x] Atualização de dados pelo ID
- [x] Exclusão de clientes pelo ID
- [x] Menu interativo no terminal, com opção de saída
- [x] Geração automática de identificadores usando `SecureRandom`
- [x] Tratamento de ID vazio na busca com `try/catch`

### Funcionamento atual

Ao executar a classe `com.assistos.Mains`, o sistema abre o menu de clientes com as seguintes opções:

- `1`: Cadastrar cliente.
- `2`: Listar clientes.
- `3`: Excluir cliente pelo ID.
- `4`: Atualizar dados do cliente pelo ID.
- `5`: Buscar cliente pelo ID.
- `6`: Abrir, consultar e atualizar ordens de serviço.
- `0`: Sair.

O cadastro reúne nome, CPF, telefone, email e RG. Antes de salvar, o sistema verifica se CPF, email, telefone ou RG já estão associados a outro cadastro. O ID é gerado automaticamente e utilizado nas operações de busca, atualização e exclusão. Na atualização, é possível alterar os dados mantendo o mesmo ID; campos deixados em branco preservam o valor atual.

### Identificação dos clientes

O método `gerarId()`, em `ClienteService`, utiliza `SecureRandom` para gerar um número, convertido em `String` e associado ao cliente durante o cadastro. O ID é exibido no terminal.

A geração ainda não garante a ausência de colisões entre identificadores. Essa verificação faz parte das melhorias planejadas.

Os dados são armazenados apenas em memória durante a execução. Ao encerrar o programa, os cadastros são perdidos.

### Atualização de situação — 09/11/2026

O cadastro solicita novamente CPF, telefone, email e RG quando as verificações atuais detectam dados inválidos ou duplicados. CPF e telefone exigem 11 dígitos e RG exige 9; o email exige preenchimento, mas ainda não tem validação de formato. A atualização também impede duplicados de outros clientes e preserva campos deixados em branco. Essas constatações são de leitura do código; a execução integral dos fluxos ainda precisa ser registrada.

### Melhorias pendentes nesta versão

- Aprimorar e padronizar as validações de cadastro e atualização, incluindo nome e formato do email.
- Expandir o tratamento de entradas inválidas para todas as opções do menu (a busca por ID já trata campo vazio com `try/catch`).
- Garantir que IDs gerados sejam únicos, verificando colisões com os IDs já cadastrados.
- Adicionar testes automatizados para as operações de cadastro, consulta, atualização e exclusão.

**Funcionalidades futuras**

- Gerenciamento de equipamentos
- Persistência e histórico das ordens de serviço
- Orçamentos e aprovação de serviços
- Controle de estoque
- Autenticação e gerenciamento de usuários
- Relatórios e indicadores
- Interface web responsiva
- Persistência em banco de dados

## Arquitetura

O código da aplicação fica em `src/main/java/com/assistos`. Para acompanhar uma consulta de aparelho, siga esta sequência:

1. `view/OrdemServicoMenu.java` lê o protocolo digitado e mostra o resultado no terminal.
2. `service/OrdemServicoService.java` normaliza o protocolo e pede a ordem pela interface `service/port/Ordens.java`. Essa interface define as operações de busca e gravação usadas pelo serviço.
3. `repository/OrdemServicoRepository.java` implementa essas operações com um mapa em memória. Para clientes, o contrato é `service/port/Clientes.java` e a implementação é `repository/ClienteRepository.java`.
4. `model/OrdemServico.java` representa a ordem. `model/StatusOrdem.java` define as etapas e qual vem a seguir.

Em `Mains.java`, os métodos com `@Bean` dizem ao Spring quais objetos criar e como conectá-los. As regras da ordem usam Java puro. Assim, trocar a implementação do armazenamento exige alterar a configuração e implementar o contrato existente.

O teste em `src/test/java/com/assistos/OrdemServicoTest.java` exercita essas regras com os repositórios em memória, desde a abertura até a entrega.

## Evolução do projeto

Este repositório é um projeto de longo prazo, desenvolvido de forma incremental.

Cada versão representa uma nova etapa de aprendizado e implementação, buscando manter o código organizado, compreensível e preparado para melhorias.

O histórico de commits documentará essa evolução.

## Autor

**João Paulo Ribas Padilha**

Estudante e desenvolvedor em formação, com foco em Java e desenvolvimento backend.

---

*O AssistOS ainda está no começo. A ideia é simples: aprender, construir, melhorar e repetir.*
