# API Valorant
_Abstraindo a Complexidade, Expondo a Estratégia: Acesso Programático ao Universo Valorant._

## Resumo Técnico
Este projeto apresenta a "API Valorant", uma API RESTful de alto desempenho, desenvolvida em Java 21 com o framework Spring Boot 3. O sistema aborda a lacuna existente no ecossistema de desenvolvimento do jogo Valorant: a ausência de uma interface de programação de aplicações (API) pública, estável e bem documentada que forneça acesso estruturado aos dados do jogo. A solução proposta atua como uma camada de abstração e fachada (Facade) sobre uma API externa de dados do Valorant, oferecendo endpoints simplificados e consistentes para a consulta de informações sobre Agentes e Armas. A metodologia principal emprega uma arquitetura em camadas (Controllers, Services, Mappers), com um forte desacoplamento entre os modelos de dados internos e os Data Transfer Objects (DTOs) da fonte externa, garantindo resiliência a mudanças na API subjacente. A documentação da API é gerada automaticamente seguindo a especificação OpenAPI 3, facilitando a integração por parte de desenvolvedores de terceiros. A contribuição fundamental do projeto reside na democratização do acesso aos dados do Valorant, capacitando a comunidade a criar ferramentas, dashboards, bots e outras aplicações inovadoras que enriquecem a experiência do jogador.

## Badges Abrangentes

![Java](https://img.shields.io/badge/Java-21-blue?style=for-the-badge&logo=openjdk)


![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.7-brightgreen?style=for-the-badge&logo=spring)


![Maven](https://img.shields.io/badge/Build-Maven-C71A36?style=for-the-badge&logo=apachemaven)


![Documentação da API](https://img.shields.io/badge/API%20Docs-Swagger%20UI-orange?style=for-the-badge&logo=swagger)

## Sumário
1.  [Introdução e Motivação](#introdução-e-motivação)
2.  [Arquitetura do Sistema](#arquitetura-do-sistema)
3.  [Decisões de Design Chave](#decisões-de-design-chave)
4.  [✨ Funcionalidades Detalhadas (com Casos de Uso)](#-funcionalidades-detalhadas-com-casos-de-uso)
5.  [🛠️ Tech Stack Detalhado](#-tech-stack-detalhado)
6.  [📂 Estrutura Detalhada do Código-Fonte](#-estrutura-detalhada-do-código-fonte)
7.  [📋 Pré-requisitos Avançados](#-pré-requisitos-avançados)
8.  [🚀 Guia de Instalação e Configuração Avançada](#-guia-de-instalação-e-configuração-avançada)
9.  [⚙️ Uso Avançado e Exemplos](#-uso-avançado-e-exemplos)
10. [🔧 API Reference](#-api-reference)
11. [🧪 Estratégia de Testes e Qualidade de Código](#-estratégia-de-testes-e-qualidade-de-código)

## Introdução e Motivação
O universo de Valorant é dinâmico e rico em dados, desde as habilidades únicas de cada Agente até as estatísticas detalhadas de seu arsenal de armas. Para a vibrante comunidade de desenvolvedores, criadores de conteúdo e analistas de dados, o acesso programático a essas informações é fundamental para a criação de aplicações de valor agregado, como guias de estratégia, assistentes de jogo, plataformas de análise estatística e integrações personalizadas. Atualmente, a ausência de uma API oficial, pública e de fácil consumo representa um obstáculo significativo, forçando desenvolvedores a recorrerem a métodos não oficiais, instáveis e muitas vezes complexos de extração de dados.

Este projeto nasceu da necessidade de superar essa barreira. A **API Valorant** foi concebida como uma ponte robusta e confiável entre os dados brutos do jogo e a comunidade de desenvolvedores. A motivação central é fornecer uma camada de serviço que abstrai a complexidade de interagir com fontes de dados primárias, oferecendo em troca uma interface RESTful limpa, previsível e bem documentada. Ao fazer isso, buscamos catalisar a inovação dentro do ecossistema de Valorant, permitindo que qualquer desenvolvedor, do hobbyista ao profissional, possa construir aplicações ricas em dados com um esforço de integração drasticamente reduzido. O objetivo final é fomentar um ecossistema de ferramentas de terceiros mais rico e diversificado, beneficiando toda a comunidade de jogadores.

## Arquitetura do Sistema
A aplicação é estruturada seguindo uma arquitetura em camadas (Layered Architecture), um padrão de design que promove a separação de responsabilidades (Separation of Concerns), alta coesão e baixo acoplamento entre os componentes. Isso resulta em um sistema mais manutenível, testável e escalável.

```mermaid
graph TD
    User["👤 Consumidor da API"] -->|1. Requisição HTTP| Controller["🌐 Camada de Controle (Controllers)"]
    Controller -->|2. Invoca Lógica| Service["⚙️ Camada de Serviço (Services)"]
    Service -->|3. Solicita Dados Externos| RestTemplate["📡 RestTemplate Client"]
    RestTemplate -->|4. Chama API Externa| ExternalAPI["🛰️ Valorant API (Fonte Externa)"]
    ExternalAPI -->|5. Retorna DTOs| RestTemplate
    RestTemplate -->|6. Entrega DTOs| Service
    Service -->|7. Mapeia DTO para Modelo| Mapper["🔄 Camada de Mapeamento (Mappers)"]
    Mapper -->|8. Retorna Modelo de Domínio| Service
    Service -->|9. Retorna Modelo de Domínio| Controller
    Controller -->|10. Serializa e Retorna JSON| User

    subgraph "API Valorant"
        Controller
        Service
        Mapper
        RestTemplate
        ExceptionHandler["🛡️ Exception Handler (@RestControllerAdvice)"]
    end

    Controller -- Exceções --> ExceptionHandler
    Service -- Exceções --> ExceptionHandler
    RestTemplate -- Exceções HTTP --> ExceptionHandler

    style User fill:#FF6B6B,stroke:#333,stroke-width:2px,color:#fff
    style Controller fill:#4ECDC4,stroke:#333,stroke-width:2px,color:#333
    style Service fill:#45B7D1,stroke:#333,stroke-width:2px,color:#fff
    style Mapper fill:#96CEB4,stroke:#333,stroke-width:2px,color:#333
    style RestTemplate fill:#FFE66D,stroke:#333,stroke-width:2px,color:#333
    style ExternalAPI fill:#FD79A8,stroke:#333,stroke-width:2px,color:#333
    style ExceptionHandler fill:#E17055,stroke:#333,stroke-width:2px,color:#fff
```

**Explicação dos Componentes:**

1.  **Camada de Controle (`Controllers`):** Responsável por expor os endpoints da API REST. Recebe as requisições HTTP, valida os parâmetros de entrada (como UUIDs) e delega o processamento para a camada de serviço. É a única camada que interage diretamente com o cliente.
2.  **Camada de Serviço (`Services`):** Orquestra a lógica de negócio da aplicação. É responsável por coordenar as chamadas à API externa, invocar os mappers para a transformação de dados e aplicar quaisquer regras de negócio necessárias antes de retornar os dados para o controller.
3.  **Camada de Mapeamento (`Mappers`):** Implementa o padrão de design Data Transfer Object (DTO) e Mapper. Sua função crucial é desacoplar o modelo de domínio interno da aplicação (`Agent`, `Weapon`) da estrutura de dados da API externa (`AgentDTO`, `WeaponDTO`). Isso torna a aplicação resiliente a mudanças na API externa; apenas o mapper precisaria ser atualizado, sem impactar a lógica de negócio.
4.  **Cliente HTTP (`RestTemplate`):** Componente do Spring Framework utilizado para realizar as chamadas HTTP para a API externa do Valorant, abstraindo a complexidade da comunicação de rede.
5.  **Tratamento de Exceções (`ApiExceptionHandler`):** Utilizando a anotação `@RestControllerAdvice`, este componente centraliza o tratamento de exceções para toda a aplicação. Ele captura exceções específicas (como `HttpClientErrorException` ou `MethodArgumentTypeMismatchException`) e as transforma em respostas de erro JSON padronizadas e informativas para o cliente.

**Justificativa da Decisão Arquitetural:** A escolha da arquitetura em camadas foi motivada pela necessidade de um sistema claro e organizado. A separação estrita de responsabilidades facilita os testes unitários de cada componente de forma isolada (ex: testar a lógica de mapeamento sem depender do serviço ou do controller) e simplifica a manutenção e a evolução do código-fonte.

## Decisões de Design Chave
*   **Linguagem - Java 21:** A escolha da versão mais recente do Java (LTS) foi deliberada para aproveitar as melhorias de desempenho, sintaxe (como Records para DTOs) e segurança da plataforma, garantindo a longevidade e a modernidade do projeto.
*   **Framework - Spring Boot 3:** Selecionado por sua capacidade de acelerar o desenvolvimento de APIs RESTful através de sua convenção sobre configuração, injeção de dependência robusta, ecossistema maduro (Spring Web, Spring Test) e facilidade de configuração de servidores web embarcados.
*   **Padrão DTO e Mapper:** Uma decisão crítica para a resiliência do sistema. Ao separar os `DTOs` (representação dos dados externos) dos `Models` (representação do domínio interno), a API se protege contra mudanças na fonte de dados. Se a API externa alterar um nome de campo, apenas o `Mapper` correspondente precisa ser ajustado, sem que a alteração se propague para a lógica de negócio ou para os contratos da nossa API.
*   **Documentação com Springdoc OpenAPI:** Em vez de manter uma documentação manual, que pode facilmente ficar desatualizada, optamos por uma abordagem de "documentação como código". As anotações do OpenAPI diretamente nos controllers geram uma documentação interativa (Swagger UI) que é sempre um reflexo fiel do comportamento atual da API, incluindo schemas, exemplos de requisição/resposta e códigos de erro.
*   **Tratamento de Erros Centralizado (`@RestControllerAdvice`):** Para garantir uma experiência de desenvolvedor consistente e previsível, todo o tratamento de erros é centralizado. Isso evita a duplicação de código de tratamento de exceções nos controllers e assegura que todas as respostas de erro sigam um formato padrão (`ErrorResponse`), facilitando a implementação de clientes da API.
*   **Imutabilidade para DTOs (Java Records):** Os DTOs (`AgentDTO`, `SkillDTO`, `WeaponDTO`) foram implementados como `records` do Java. Isso os torna imutáveis por padrão, o que é uma boa prática para objetos de transferência de dados, garantindo a integridade dos dados durante o trânsito entre as camadas e reduzindo drasticamente o código boilerplate.

## ✨ Funcionalidades Detalhadas (com Casos de Uso)

### Gerenciamento de Agentes
Esta funcionalidade fornece acesso completo aos dados dos Agentes jogáveis de Valorant.

*   **Listar todos os Agentes jogáveis**
    *   **Descrição:** Retorna uma lista contendo todos os agentes que não são "placeholders" ou de teste, com seus respectivos detalhes, incluindo nome, UUID e lista de habilidades.
    *   **Endpoint:** `GET /api/valorant/agents`
    *   **Caso de Uso:** Um desenvolvedor está criando um site de guias de Valorant e precisa exibir uma galeria com o retrato e o nome de todos os agentes. Ao clicar em um agente, o site pode usar o UUID retornado para buscar detalhes específicos.

*   **Obter um Agente específico por UUID**
    *   **Descrição:** Retorna os dados detalhados de um único agente, identificado pelo seu identificador único universal (UUID).
    *   **Endpoint:** `GET /api/valorant/agents/id/{agentUuid}`
    *   **Caso de Uso:** Um usuário de um aplicativo móvel de estatísticas clica no agente "Gekko". O aplicativo faz uma chamada a este endpoint usando o UUID de Gekko para exibir uma tela de detalhes com a descrição completa de todas as suas habilidades: Wingman, Dizzy, Mosh Pit e Thrash.

### Gerenciamento de Armas
Esta funcionalidade oferece acesso a informações sobre o arsenal de armas disponível no jogo.

*   **Listar todas as Armas**
    *   **Descrição:** Retorna uma lista completa de todas as armas disponíveis no jogo, incluindo seu nome, UUID e categoria (ex: Rifle, SMG, Sniper).
    *   **Endpoint:** `GET /api/valorant/weapons`
    *   **Caso de Uso:** Uma plataforma de análise de dados deseja criar um gráfico comparativo dos tipos de armas em Valorant. Esta chamada fornece todos os dados necessários para categorizar e contar as armas.

*   **Obter uma Arma específica por UUID**
    *   **Descrição:** Retorna os dados de uma arma específica, identificada pelo seu UUID.
    *   **Endpoint:** `GET /api/valorant/weapons/id/{weaponUuid}`
    *   **Caso de Uso:** Um bot do Discord possui um comando `!info vandal`. Ao ser acionado, o bot utiliza o UUID pré-definido da Vandal para chamar este endpoint e retornar para o usuário o nome completo ("Vandal") e sua categoria ("Rifle").


## 🛠️ Tech Stack Detalhado

| Categoria | Tecnologia | Versão Específica | Propósito no Projeto | Justificativa da Escolha |
| :--- | :--- | :--- | :--- | :--- |
| **Backend (Core)** | Java | 21 | Linguagem principal para o desenvolvimento da aplicação. | Robustez, ecossistema maduro, alto desempenho e recursos modernos da versão LTS mais recente. |
| **Backend (Framework)** | Spring Boot | 3.5.7 | Framework para criação da API RESTful, gerenciamento de dependências e configuração. | Agilidade no desenvolvimento, vasta documentação, comunidade ativa e integração nativa com o ecossistema Spring. |
| **Backend (Web)** | Spring Web | - | Fornece os componentes para construir aplicações web, incluindo controllers REST e o servidor Tomcat embarcado. | Padrão de fato para aplicações web no ecossistema Spring, oferecendo uma base sólida e testada. |
| **Backend (Utilitários)**| Project Lombok | - | Reduz código boilerplate (getters, setters, construtores) através de anotações. | Aumenta a legibilidade e a manutenibilidade do código, focando na lógica de negócio. |
| **Backend (HTTP Client)**| RestTemplate | - | Realiza chamadas HTTP para a API externa do Valorant. | Solução síncrona e simples do Spring para comunicação REST, adequada para a necessidade do projeto. |
| **Documentação da API**| Springdoc OpenAPI | 2.8.14 | Gera automaticamente a documentação da API no formato OpenAPI 3 e a interface Swagger UI. | Automação da documentação a partir do código, garantindo consistência e facilitando o consumo da API por terceiros. |
| **Testes** | JUnit 5 | - | Framework para escrita e execução de testes unitários e de integração. | Padrão da indústria para testes em Java, com um modelo de programação moderno e extensível. |
| **Testes (Mocking)** | Mockito | - | Criação de objetos mock para isolar componentes durante os testes. | Integração perfeita com JUnit e Spring Test, permitindo o teste focado de cada camada da aplicação. |
| **Testes (API)** | Spring Test (MockMvc) | - | Permite testar os controllers da API de forma completa sem a necessidade de um servidor real. | Ferramenta poderosa para simular requisições HTTP e validar respostas, status e conteúdo. |
| **Build & Dependências**| Apache Maven | - | Ferramenta para gerenciamento de dependências e automação do processo de build do projeto. | Amplamente utilizado no universo Java, com gerenciamento de ciclo de vida bem definido e vasto repositório de artefatos. |


## 📂 Estrutura Detalhada do Código-Fonte
A estrutura do projeto é organizada de forma lógica e modular, seguindo as convenções do Maven e as melhores práticas do Spring Boot para promover a separação de responsabilidades.

```
api-valorant/
├── .mvn/                   # Wrapper do Maven.
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── api/valorant/
│   │   │       ├── Application.java            # Ponto de entrada da aplicação Spring Boot.
│   │   │       ├── config/
│   │   │       │   ├── RestTemplateConfig.java   # Configuração do bean RestTemplate.
│   │   │       │   └── SpringdocOpenAPIConfig.java # Configuração da documentação OpenAPI/Swagger.
│   │   │       ├── controllers/
│   │   │       │   ├── AgentController.java      # Endpoint REST para recursos de Agentes.
│   │   │       │   └── WeaponController.java        # Endpoint REST para recursos de Armas.
│   │   │       ├── exceptions/
│   │   │       │   ├── ApiExceptionHandler.java  # Handler global de exceções para a API.
│   │   │       │   └── ErrorResponse.java        # Modelo de dados para respostas de erro padronizadas.
│   │   │       ├── mappers/
│   │   │       │   ├── AgentMapper.java          # Lógica de conversão entre AgentDTO e Agent.
│   │   │       │   ├── WeaponMapper.java            # Lógica de conversão entre WeaponDTO e Weapon.
│   │   │       │   └── SkillMapper.java          # Lógica de conversão entre SkillDTO e Skill.
│   │   │       ├── models/
│   │   │       │   ├── Agent.java                # Modelo de domínio interno para Agente.
│   │   │       │   ├── Weapon.java                  # Modelo de domínio interno para Arma.
│   │   │       │   ├── Skill.java                # Modelo de domínio interno para Habilidade.
│   │   │       │   ├── AgentDTO.java             # DTO para dados de Agente da API externa.
│   │   │       │   └── ... (outros DTOs e DataModels)
│   │   │       └── services/
│   │   │           ├── AgentService.java         # Lógica de negócio para Agentes.
│   │   │           └── WeaponService.java           # Lógica de negócio para Armas.
│   │   └── resources/
│   │       └── application.properties          # Arquivo de configuração da aplicação.
│   └── test/
│       └── java/
│           └── api/valorant/    # Estrutura espelhada para testes.
│               ├── controllers/
│               │   ├── AgentControllerTest.java
│               │   └── WeaponControllerTest.java
│               ├── exceptions/
│               │   └── ApiExceptionHandlerTest.java
│               ├── mappers/
│               │   └── ... (testes de mappers)
│               └── services/
│                   └── ... (testes de services)
├── mvnw                    # Script de execução do Maven para Unix-like.
├── mvnw.cmd                # Script de execução do Maven para Windows.
└── pom.xml                 # Arquivo de definição do projeto Maven (dependências, plugins).
```

## 📋 Pré-requisitos Avançados
Para compilar e executar este projeto localmente, os seguintes componentes são estritamente necessários:

*   **Java Development Kit (JDK):** Versão **21** ou superior.
*   **Apache Maven:** Versão **3.8** ou superior, para gerenciamento de dependências e build.
*   **Git:** Para clonar o repositório.
*   **Variável de Ambiente/Configuração:** É crucial configurar a URL base da API externa do Valorant no arquivo `src/main/resources/application.properties`. Sem esta configuração, a aplicação não conseguirá se comunicar com a fonte de dados.

## 🚀 Guia de Instalação e Configuração Avançada

Siga os passos abaixo para configurar e executar a aplicação em seu ambiente de desenvolvimento.

1.  **Clonar o Repositório**
    Abra um terminal e clone o projeto usando Git:
    ```bash
    git clone https://github.com/AzazelCastro/api-valorant.git
    cd api-valorant
    ```

2.  **Configurar a API Externa**
    A aplicação depende de uma URL base para a API do Valorant. Crie ou edite o arquivo `src/main/resources/application.properties` e adicione a seguinte linha, substituindo a URL pelo valor correto:
    ```properties
    # URL base da API de dados do Valorant
    valorant.api.url.base=https://valorant-api.com/v1/
    ```

3.  **Compilar o Projeto com Maven**
    Use o Maven Wrapper incluído para compilar o projeto e baixar todas as dependências. Este comando também executará a suíte de testes.
    ```bash
    ./mvnw clean install
    ```
    (No Windows, use `mvnw.cmd clean install`)

4.  **Executar a Aplicação**
    Após a compilação bem-sucedida, você pode iniciar a aplicação de duas maneiras:

    *   **Usando o Plugin do Spring Boot (recomendado para desenvolvimento):**
        ```bash
        ./mvnw spring-boot:run
        ```
    *   **Executando o arquivo JAR (para ambientes de produção):**
        ```bash
        java -jar target/api.valorant-0.0.1-SNAPSHOT.jar
        ```

5.  **Verificar a Execução**
    Se tudo estiver correto, a aplicação iniciará e estará disponível em `http://localhost:8080`. Você pode verificar se a API está funcionando acessando a documentação Swagger em seu navegador: `http://localhost:8080/swagger-ui.html`.

## ⚙️ Uso Avançado e Exemplos

Após iniciar a aplicação, você pode interagir com a API usando qualquer cliente HTTP, como `curl`, Postman ou diretamente pelo seu código.

### Acessando a Documentação Interativa
A forma mais fácil de explorar a API é através da interface Swagger UI, que permite visualizar todos os endpoints e executá-los diretamente do navegador:
*   **URL:** `http://localhost:8080/swagger-ui.html`

### Exemplos com `curl`

*   **Listar todos os agentes:**
    ```bash
    curl -X GET "http://localhost:8080/api/valorant/agents" -H "accept: application/json"
    ```

*   **Obter o agente Gekko pelo seu UUID:**
    ```bash
    curl -X GET "http://localhost:8080/api/valorant/agents/id/e370fa57-4757-3604-3648-499e1f642d3f" -H "accept: application/json"
    ```

*   **Listar todas as armas:**
    ```bash
    curl -X GET "http://localhost:8080/api/valorant/weapons" -H "accept: application/json"
    ```

*   **Obter a arma Odin pelo seu UUID:**
    ```bash
    curl -X GET "http://localhost:8080/api/valorant/weapons/id/63e6c2b6-4a8e-869c-3d4c-e38355226584" -H "accept: application/json"
    ```

## 🔧 API Reference

A API está documentada interativamente via Swagger UI. Abaixo, um resumo dos principais recursos.

### Recursos de Agentes

*   **`GET /api/valorant/agents`**
    *   **Descrição:** Retorna a lista de todos os agentes jogáveis.
    *   **Parâmetros:** Nenhum.
    *   **Resposta de Sucesso (200 OK):** Um objeto JSON contendo uma lista de agentes.
        ```json
        {
          "agents": [
            {
              "id": "e370fa57-4757-3604-3648-499e1f642d3f",
              "name": "Gekko",
              "skills": []
            }
          ]
        }
        ```
    *   **Respostas de Erro:** `404 Not Found` se a API externa não retornar dados.

*   **`GET /api/valorant/agents/id/{id}`**
    *   **Descrição:** Busca um agente específico pelo seu UUID.
    *   **Parâmetros de Path:** `id` (UUID, obrigatório) - O UUID do agente.
    *   **Resposta de Sucesso (200 OK):** Um objeto JSON contendo os detalhes do agente.
        ```json
        {
          "agent": {
            "id": "e370fa57-4757-3604-3648-499e1f642d3f",
            "name": "Gekko",
            "skills": []
          }
        }
        ```
    *   **Respostas de Erro:** `400 Bad Request` para um UUID inválido, `404 Not Found` se o agente não for encontrado.

### Recursos de Armas

*   **`GET /api/valorant/weapons`**
    *   **Descrição:** Retorna a lista de todas as armas.
    *   **Parâmetros:** Nenhum.
    *   **Resposta de Sucesso (200 OK):** Um objeto JSON contendo uma lista de armas.
        ```json
        {
          "weapons": [
            {
              "id": "63e6c2b6-4a8e-869c-3d4c-e38355226584",
              "name": "Odin",
              "category": "Heavy"
            }
          ]
        }
        ```

*   **`GET /api/valorant/weapons/id/{id}`**
    *   **Descrição:** Busca uma arma específica pelo seu UUID.
    *   **Parâmetros de Path:** `id` (UUID, obrigatório) - O UUID da arma.
    *   **Resposta de Sucesso (200 OK):** Um objeto JSON contendo os detalhes da arma.
        ```json
        {
          "weapon": {
            "id": "63e6c2b6-4a8e-869c-3d4c-e38355226584",
            "name": "Odin",
            "category": "Heavy"
          }
        }
        ```
    *   **Respostas de Erro:** `400 Bad Request` para um UUID inválido, `404 Not Found` se a arma não for encontrada.

## 🧪 Estratégia de Testes e Qualidade de Código
A qualidade do código e a robustez da API são garantidas por uma estratégia de testes abrangente que cobre todas as camadas da aplicação.

*   **Filosofia de Testes:** Adotamos a abordagem de pirâmide de testes, com uma base sólida de testes unitários rápidos e testes de componente/integração para validar a interação entre as camadas.
*   **Testes Unitários:**
    *   **Mappers:** Verificam se a conversão de DTOs para modelos de domínio ocorre corretamente, incluindo casos de borda.
    *   **Services:** Testam a lógica de negócio de forma isolada, utilizando mocks (via Mockito) para o `RestTemplate` e os `Mappers`, garantindo que o serviço se comporte como esperado sem depender de componentes externos.
*   **Testes de Componente/Integração:**
    *   **Controllers:** Utilizam `MockMvc` do Spring Test para simular requisições HTTP aos endpoints. Estes testes validam o fluxo completo desde a requisição até a resposta, incluindo a serialização JSON, validação de parâmetros, tratamento de exceções e códigos de status HTTP, com a camada de serviço mockada.
    *   **Exception Handler:** Testes dedicados garantem que as exceções lançadas em qualquer camada são corretamente capturadas e transformadas no formato de `ErrorResponse` esperado.
*   **Ferramentas Utilizadas:**
    *   **JUnit 5:** Framework de testes.
    *   **Mockito:** Para criação de mocks e stubs.
    *   **AssertJ:** Para asserções fluentes e legíveis.
    *   **Spring Test & MockMvc:** Para testes da camada de controle.
*   **Execução dos Testes:** A suíte de testes completa pode ser executada com um único comando Maven:
    ```bash
    ./mvnw test
    ```
<br>