# 💊 FarmaGen - API CRUD Farmácia

![Spring Boot Version](https://img.shields.io/badge/Spring_Boot-3.3.0-brightgreen?style=for-the-badge&logo=spring)
![Java Version](https://img.shields.io/badge/Java-21-blue?style=for-the-badge&logo=openjdk&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-00758F?style=for-the-badge&logo=mysql&logoColor=white)
![JWT](https://img.shields.io/badge/JWT-black?style=for-the-badge&logo=JSON%20web%20tokens&logoColor=white)

> API RESTful desenvolvida como Projeto Individual do Bloco 2 na Generation Brasil. O sistema consiste em um gerenciador de e-commerce para uma farmácia, contendo controle de produtos, categorias e um sistema completo de autenticação e segurança.

---

## 🛠️ Tecnologias e Fernerramentas Utilizadas

* **Java 21** & **Spring Boot 3.3.0**
* **Spring Data JPA** (Persistência de Dados)
* **Spring Security** & **JWT (JSON Web Tokens)** (Segurança e Autenticação)
* **Bean Validation** (Validação de Dados)
* **MySQL** (Banco de Dados Relacional)
* **Spring Tool Suite 4 (STS)** (IDE)
* **Insomnia** (Testes de Requisições HTTP)
* **Git & GitHub** (Controle de Versão)

---

## 🏗️ Arquitetura e Estrutura do Projeto

O projeto foi construído seguindo o padrão de arquitetura em camadas (MVC/Service):

* **Model**: Definição das entidades e regras do banco de dados com JPA (`Categoria`, `Produto`, `Usuario`).
* **Repository**: Interfaces que herdam o `JpaRepository` para comunicação direta com o banco de dados MySQL.
* **Service**: Camada de negócios responsável pela lógica de criptografia de senhas (BCrypt) e geração/validação de Tokens JWT.
* **Controller**: Endpoints expostos para o consumo da API.
* **Security**: Filtros e configurações de acesso do Spring Security.

---

## 🚀 Funcionalidades Desenvolvidas (Etapas)

### 📁 1. Configuração Inicial e Banco de Dados (`branch: config`)
* Configuração do ecossistema Maven e dependências no `pom.xml`.
* Ajuste do ambiente local conectando o Spring Boot ao banco de dados relacional MySQL via `application.properties`.

### 📦 2. CRUD de Categorias (`branch: crud-categoria`)
Implementação do CRUD completo para gerenciamento de categorias do e-commerce com 6 métodos fundamentais:
* `GET /categorias` - Listar todas as categorias.
* `GET /categorias/{id}` - Buscar categoria por ID.
* `GET /categorias/descricao/{descricao}` - Buscar categoria por termo de descrição.
* `POST /categorias` - Cadastrar nova categoria.
* `PUT /categorias` - Atualizar uma categoria existente.
* `DELETE /categorias/{id}` - Excluir uma categoria.

### 💊 3. CRUD de Produtos com Relacionamento (`branch: crud-produto`)
Criação do recurso Produto associado diretamente a uma Categoria utilizando o relacionamento **Muitos para Um (`@ManyToOne`)**:
* Implementação dos 6 métodos de CRUD correspondentes para o recurso `/produtos`.
* Validação de integridade referencial (bloqueio de cadastro caso a categoria informada não exista).
* Configuração de deleção em cascata (`CascadeType.REMOVE`).

### 🛡️ 4. Funcionalidade Extra: Spring Security + JWT (`branch: Features`)
Blindagem completa da API impedindo acessos não autorizados (**Erro 403 Forbidden**):
* Criação dos endpoints livres `/usuarios/cadastrar` e `/usuarios/logar`.
* Integração da biblioteca **BCrypt** para salvar as senhas dos usuários de forma criptografada e segura no banco de dados.
* Geração de **Tokens JWT** no momento do Login.
* Liberação dos recursos de Produtos e Categorias apenas mediante o envio do cabeçalho `Authorization: Bearer <TOKEN>`.

---

### 💻 Autor
Desenvolvido por Roberta Rodrigues durante o bootcamp da Generation Brasil. 🚀
