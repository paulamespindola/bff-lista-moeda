# bff-lista-moeda

BFF (Backend For Frontend) responsável por consumir o microserviço **srv-lista-moeda** e expor os dados para clientes.

A comunicação entre serviços é feita utilizando **OpenFeign**.

---

## Tecnologias utilizadas

- Java 21
- Spring Boot
- Spring Cloud OpenFeign
- Maven
- Swagger

---

## Arquitetura

O projeto segue uma estrutura baseada em **camadas**, onde o BFF atua como agregador de serviços.
