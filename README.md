-----

# 🚀 CRUD Unificado (CRUDUNICO) - API RESTful de Gestão de Pedidos

A aplicação **CRUD Unificado (CRUDUNICO)** é uma API RESTful desenvolvida em Java com Spring Boot 3.x, projetada para gerenciar entidades de **Cliente**, **Produto** e **Pedido** com foco em uma arquitetura limpa, segura e escalável.

-----

## 🎯 Objetivo do Projeto

O principal objetivo desta API é implementar um sistema transacional básico que utiliza as **melhores práticas** modernas do ecossistema Spring:

1.  **Padrão DTO-First:** Isolar a camada de **Entidade (Domínio)** da camada de **Acesso à API (Controller)**, garantindo controle total sobre os dados de entrada e saída.
2.  **Validação de Entrada:** Utilizar o Jakarta Validation (`@Valid`) nos DTOs de requisição para garantir a integridade dos dados antes do processamento.
3.  **Mapeamento Automatizado:** Uso do **MapStruct** para automatizar a conversão de objetos entre DTOs e Entidades, minimizando código repetitivo e propenso a erros.
4.  **Lógica de Negócio Integrada:** Implementação de lógica complexa, como a busca de preços de produtos e o cálculo do valor total do pedido na camada de Serviço.

-----

## 🏗️ Stack Tecnológica

  * **Linguagem:** Java 17+
  * **Framework:** Spring Boot 3.x
  * **Web:** Spring Web (RESTful API)
  * **Persistência:** Spring Data JPA
  * **Banco de Dados:** MySQL (configurável via `application.properties`)
  * **Mapeamento:** MapStruct (com integração Lombok)
  * **Utilitários:** Lombok
  * **Build:** Maven

-----

## ⚙️ Como Rodar a Aplicação

Siga estas etapas para clonar e iniciar o projeto localmente.

### 1\. Pré-requisitos

Certifique-se de ter os seguintes softwares instalados:

  * **JDK 17 ou superior**
  * **Maven**
  * **MySQL Server**
  * **Cliente REST** (Postman, Insomnia, ou cURL)

### 2\. Configuração do Banco de Dados

1.  Crie um banco de dados MySQL chamado, por exemplo, `crudunico_db`.

2.  Atualize o arquivo `src/main/resources/application.properties` com suas credenciais:

    ```properties
    spring.datasource.url=jdbc:mysql://localhost:3306/crudunico_db
    spring.datasource.username=seu_usuario
    spring.datasource.password=sua_senha
    spring.jpa.hibernate.ddl-auto=update # Ou create, para iniciar
    ```

### 3\. Build e Execução

1.  Clone o repositório:
    ```bash
    git clone https://docs.github.com/pt/repositories/creating-and-managing-repositories/quickstart-for-repositories
    cd crudunico
    ```
2.  **Compile e instale** o projeto para garantir que o MapStruct gere as implementações dos *Mappers*:
    ```bash
    mvn clean install
    ```
3.  Execute a aplicação Spring Boot:
    ```bash
    mvn spring-boot:run
    ```

A API estará rodando em `http://localhost:8080`.

-----

## 🔗 Endpoints Principais

Todos os *endpoints* esperam e retornam JSON.

| Entidade | Método | Endpoint | DTO de Entrada | Descrição |
| :---: | :---: | :--- | :--- | :--- |
| **Cliente** | `POST` | `/api/clientes` | `ClienteRequestDTO` | Cria um novo cliente. |
| **Produto** | `GET` | `/api/produtos/{id}` | N/A | Busca um produto pelo ID. |
| **Produto** | `PATCH` | `/api/produtos/{id}/estoque` | `?quantidade={valor}` | Adiciona estoque (Query Param). |
| **Pedido** | `POST` | `/api/pedidos` | `PedidoRequestDTO` | Cria um novo pedido com itens. |
| **Pedido** | `PUT` | `/api/pedidos/{id}` | `PedidoRequestDTO` | Substitui e recalcula o pedido. |

### Exemplo de Requisição (POST Pedido)

```json
POST http://localhost:8080/api/pedidos

{
    "clienteId": 1, 
    "itens": [
        {
            "produtoId": 1,
            "quantidade": 2
        }
    ]
}
```

-----

## 📚 Arquitetura e Decisões de Design

### DTO e Mapeamento

  * **Padrão DTO-First:** Cada operação de Controller usa um DTO específico (`Request` para entrada, `Response` para saída).
  * **Entidades (Lombok `Data`):** Mantidas puras para persistência (`@Entity`).
  * **Mappers (MapStruct):** Interfaces (`ClienteMapper`, `PedidoMapper`, etc.) que definem as regras de conversão. O MapStruct gera as implementações (@Component).

### Lógica de Negócio (PedidoService)

O `PedidoService` encapsula a lógica crítica e complexa:

  * **Busca de Associações:** O DTO de entrada (`PedidoRequestDTO`) exige apenas `clienteId`. O Serviço é responsável por buscar a entidade `Cliente` e associá-la ao `Pedido`.
  * **Preenchimento de Dados:** Para evitar fraudes, o preço (`precoUnitario`) de cada item é **buscado no banco de dados** via `ProdutoRepository` durante o salvamento/atualização, garantindo que o valor final seja consistente e não dependa do cliente.
  * **Recálculo Transacional:** O método `salvarAtualizacao` garante que o `valorTotal` seja recalculado (chamando `calcularValorTotal`) em uma transação antes da atualização do pedido no banco de dados.
