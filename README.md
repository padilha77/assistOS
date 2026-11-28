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
- Java
- Programação Orientada a Objetos (POO)
- Collections Framework
- Git e GitHub

**Planejadas para as próximas versões:**
- Spring Boot
- PostgreSQL
- Spring Data JPA
- Spring Security
- HTML, CSS e JavaScript
- Docker
- Testes automatizados

## Como executar

Com o JDK 21 instalado, execute na raiz do repositório pelo PowerShell:

```powershell
$fontes = Get-ChildItem src -Recurse -Filter *.java
javac -encoding UTF-8 -d out $fontes.FullName
java -cp out com.assistos.Mains
```

Para verificar o fluxo de ordens de serviço após compilar, execute `java -cp out Test.Test`.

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

O projeto utiliza uma organização por responsabilidades, separando:

- `model`: entidades e representação dos dados.
- `repository`: armazenamento e acesso aos dados.
- `service`: regras de negócio, como geração de IDs e verificação de dados duplicados.
- `view`: interação com o usuário.

A estrutura será aprimorada conforme novas tecnologias forem incorporadas.

## Evolução do projeto

Este repositório é um projeto de longo prazo, desenvolvido de forma incremental.

Cada versão representa uma nova etapa de aprendizado e implementação, buscando manter o código organizado, compreensível e preparado para melhorias.

O histórico de commits documentará essa evolução.

## Autor

**João Paulo Ribas Padilha**

Estudante e desenvolvedor em formação, com foco em Java e desenvolvimento backend.

---

*O AssistOS ainda está no começo. A ideia é simples: aprender, construir, melhorar e repetir.*
