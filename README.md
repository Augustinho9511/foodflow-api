# 🍔 FoodFlow API

> Uma API RESTful moderna e robusta para gerenciamento de pedidos de delivery de comida, desenvolvida com as melhores práticas de mercado, arquitetura limpa e alta segurança.

---

## 🚀 Sobre o Projeto

O **FoodFlow** foi projetado para simular o backend completo de um sistema de delivery (estilo iFood/Rappu). O sistema gerencia usuários, catálogo de produtos e criação/controle de pedidos, garantindo integridade transacional, validações rigorosas de dados e controle de acesso baseado em perfis (RBAC).

---

## 🛠️ Tecnologias e Ferramentas

* **Java 21**
* **Spring Boot 3+**
* **Spring Data JPA / Hibernate**
* **Spring Security** (Autenticação e Autorização por Perfis)
* **Bean Validation** (Validação de dados de entrada)
* **PostgreSQL** (Banco de dados relacional)
* **JUnit 5 & MockMvc** (Testes unitários e de integração)
* **Lombok** (Redução de código boilerplate)
* **Maven** (Gerenciamento de dependências)

---

## 📐 Arquitetura e Padrões de Projeto

* **Arquitetura em Camadas:** Separação clara entre `Controller`, `Service`, `Repository` e `Model`.
* **DTO Pattern:** Utilização de objetos de transferência de dados (Request/Response DTOs) para desacoplar as entidades do banco das requisições externas.
* **Global Exception Handler:** Tratamento centralizado de exceções (`@RestControllerAdvice`) retornando códigos de status HTTP padronizados (`400`, `422`, `500`) e mensagens claras.
* **Cálculo de Pedidos Seguro:** O backend calcula automaticamente o valor total dos pedidos com base nos preços reais cadastrados no banco de dados, prevenindo manipulação externa de valores.

---

## 🔒 Controle de Acesso (RBAC)

O sistema possui dois perfis de acesso gerenciados pelo enum `UserRole`:
* **`ROLE_CUSTOMER` (Cliente):** Pode se cadastrar, consultar o cardápio, criar pedidos e acompanhar seu próprio histórico.
* **`ROLE_ADMIN` (Administrador):** Possui privilégios elevados para gerenciar o catálogo de produtos (cadastrar, atualizar, remover) e gerenciar usuários.

---

## 📡 Endprincipais Endpoints da API

### 👥 Usuários (`/api/users`)
* `POST /api/users` — Cadastra um novo usuário / cliente.
* `GET /api/users` — Lista todos os usuários *(Exclusivo ADMIN)*.
* `GET /api/users/{id}` — Busca um usuário por ID.
* `PUT /api/users/{id}` — Atualiza os dados de um usuário.
* `DELETE /api/users/{id}` — Remove um usuário *(Exclusivo ADMIN)*.

### 🍕 Produtos / Cardápio (`/api/products`)
* `GET /api/products` — Lista todos os produtos cadastrados.
* `GET /api/products/{id}` — Busca um produto específico por ID.
* `GET /api/products/active` — Lista apenas os produtos ativos.
* `GET /api/products/category?category=...` — Filtra produtos por categoria.
* `POST /api/products` — Cadastra um novo produto *(Exclusivo ADMIN)*.
* `PUT /api/products/{id}` — Atualiza um produto existente *(Exclusivo ADMIN)*.
* `DELETE /api/products/{id}` — Remove um produto *(Exclusivo ADMIN)*.

### 📦 Pedidos (`/api/orders`)
* `POST /api/orders` — Cria um novo pedido (valida estoque, existência do usuário e calcula total).
* `GET /api/orders/{id}` — Busca os detalhes de um pedido.
* `GET /api/orders/user/{userId}` — Lista o histórico de pedidos de um usuário.
* `PATCH /api/orders/{id}/status` — Atualiza o status do pedido.
* `POST /api/orders/{id}/cancel` — Cancela um pedido (respeitando regras de negócio de entrega).

---

## 🧪 Tratamento de Erros e Validações

O sistema valida rigorosamente os dados enviados via requisição. Caso haja falhas, a API retorna respostas estruturadas:

* **Erro de Validação (`400 Bad Request`):** Retorna um mapa indicando o campo inválido e o motivo.
  ```json
  {
    "price": "Product price must be greater than zero",
    "name": "Product name cannot be blank"
  }
  
Violação de Regra de Negócio (422 Unprocessable Entity): Retorna um objeto ErrorResponse detalhado.

JSON
{
  "timestamp": "2026-10-29T14:30:00",
  "status": 422,
  "error": "Business Rule Violation",
  "message": "Product not found with ID: 5",
  "path": "/api/orders"
}
⚙️ Como Executar o Projeto Localmente
Pré-requisitos
Java 21 instalado

Maven instalado

PostgreSQL rodando localmente

Passo a passo
Clone o repositório:

Bash
git clone [https://github.com/seu-usuario/foodflow.git](https://github.com/seu-usuario/foodflow.git)
cd foodflow
Configure as credenciais do seu banco PostgreSQL no arquivo src/main/resources/application.properties:

Properties
spring.datasource.url=jdbc:postgresql://localhost:5432/foodflow_db

spring.datasource.username=seu_usuario

spring.datasource.password=sua_senha

spring.jpa.hibernate.ddl-auto=update

Execute os testes automatizados para garantir que tudo está funcionando:

Bash
mvn test
Inicie a aplicação:

Bash
mvn spring-boot:run

👨‍💻 Autor
Desenvolvido por Pedro 🚀
