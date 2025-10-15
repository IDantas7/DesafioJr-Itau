# 💳 Desafio Itaú Backend - Versão com Banco de Dados

Este projeto é uma versão aprimorada do [Desafio Itaú Backend](https://github.com/feltex/desafio-itau-backend), desenvolvido com o objetivo de **praticar e consolidar habilidades em Java, Spring Boot e JPA/Hibernate**.

## 🚀 Objetivo

O desafio original propõe a criação de uma API REST que registra transações e retorna estatísticas com base nas transações dos últimos 60 segundos.

Nesta versão, foi adicionado:
- Persistência com **banco de dados relacional (PostgreSQL)**;
- Organização em camadas **Controller**, **Service** e **Repository**;
- Manipulação de exceções e validações de dados com **Jakarta Validation**;
- Entidades JPA com mapeamento e sequência customizada;
- Endpoint adicional para **consultar estatísticas em tempo real**.

---

## ⚙️ Tecnologias utilizadas

- **Java 17**
- **Spring Boot 3**
- **Spring Data JPA**
- **Jakarta Validation**
- **PostgreSQL**
- **Maven**
- **IntelliJ IDEA / VS Code**

---

## 📂 Estrutura do projeto

    src/
    ├── main/java/br/com/itau/desafio_itau_backend/
    │ ├── controller/ # Controllers REST
    │ ├── model/ # Entidades JPA
    │ ├── repository/ # Interfaces JPA Repository
    │ ├── service/ # Lógica de negócio
    │ └── DesafioItauBackendApplication.java
    └── resources/
    ├── application.properties


---

## 🧠 Funcionalidades principais

### 1. CRUD de Transações (`/api/transaction`)
- **GET** `/api/transaction` → Lista todas as transações;
- **GET** `/api/transaction/{id}` → Busca uma transação pelo ID;
- **POST** `/api/transaction` → Cria uma nova transação;
- **PUT** `/api/transaction/{id}` → Atualiza uma transação existente;
- **DELETE** `/api/transaction/{id}` → Remove uma transação.

### 2. Estatísticas (`/statistic`)
- **GET** `/statistic` → Retorna as estatísticas (soma, média, mínimo, máximo e quantidade) das transações realizadas nos últimos 60 segundos.

---