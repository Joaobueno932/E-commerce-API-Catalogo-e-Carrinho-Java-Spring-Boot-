## E-commerce API – Catálogo e Carrinho (Java + Spring Boot)

## Visão Geral

API de e-commerce com produtos, categorias, carrinho em memória e pedidos.

## Funcionalidades

* CRUD de produtos e categorias
* Listagem com filtros e paginação
* Carrinho por sessão
* Fechamento de pedido
* Swagger e testes

## Tecnologias Utilizadas

* Java 21
* Spring Boot 3
* Spring Data JPA
* PostgreSQL
* Flyway
* MapStruct
* JUnit 5

## Pré-requisitos

* JDK 21
* Docker
* Maven

## Como Executar

```bash
git clone https://github.com/seu-usuario/ecommerce-api-java.git
cd ecommerce-api-java
docker compose up -d
mvn spring-boot:run
```

## Scripts Disponíveis

* `mvn spring-boot:run`
* `mvn test`
* `mvn package`

## Estrutura do Projeto

```
src/main/java/.../catalog/
src/main/java/.../cart/
src/main/java/.../order/
src/main/resources/db/migration/
```

## Habilidades Demonstradas

* Domínio de negócio comum no mercado
* Paginação, filtros e DTOs
* Testes de repositório e serviço