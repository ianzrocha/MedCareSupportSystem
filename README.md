# MedCare Support System

## 1. Apresentação

Este repositório apresenta a implementação de um sistema de gerenciamento de chamados hospitalares desenvolvido em Java. 
O projeto foi concebido com foco em boas práticas de Programação Orientada a Objetos e na aplicação dos princípios SOLID, visando uma arquitetura organizada, de fácil manutenção e preparada para futuras extensões.

O sistema simula um ambiente hospitalar onde clientes (pacientes ou setores) podem abrir chamados, técnicos são responsáveis pelo atendimento, e todo o processo é registrado com histórico e controle de status.

---

## 2. Autores

* Ian Oliveira da Rocha
* Lucas Silva de Melo

---

## 3. Tecnologias Utilizadas

* Java
* Programação Orientada a Objetos
* UML (Diagrama de Classes)

---

## 4. Diagrama de Classes UML

O diagrama de classes UML foi desenvolvido **antes da implementação do código**, conforme exigido pela atividade, servindo como base para toda a arquitetura do sistema.

### Classes

* Usuario (classe abstrata)
* Cliente
* Tecnico
* Chamado
* Categoria (enum)
* HistoricoChamado

### Interfaces

* IAtribuivel
* IEncerravel

### Relacionamentos

* Herança entre Usuario, Cliente e Tecnico
* Associação entre Chamado e Cliente
* Associação entre Chamado e Tecnico
* Composição entre Chamado e HistoricoChamado

> <img width="1354" height="369" alt="image" src="https://github.com/user-attachments/assets/a79a65a0-bd04-4e7b-b75e-82a00bbd3b1c" />


---

## 5. Requisitos Funcionais Atendidos

O sistema permite:

* Cadastrar clientes e técnicos
* Abrir chamados hospitalares
* Classificar chamados por categoria
* Atribuir técnico a um chamado
* Atualizar o status do chamado (aberto, em andamento e encerrado)
* Registrar histórico de atendimentos
* Listar chamados por status ou por técnico

---

## 6. Conceitos de Programação Orientada a Objetos

No desenvolvimento do projeto, foram aplicados os seguintes conceitos:

* Classes e objetos
* Encapsulamento
* Herança
* Polimorfismo
* Abstração
* Interfaces
* Classes abstratas
* Construtores
* Sobrescrita de métodos (@Override)

---

## 7. Aplicação dos Princípios SOLID

### S – Single Responsibility Principle (SRP)

Cada classe possui apenas uma responsabilidade bem definida.
Exemplo: a classe `Chamado` representa os dados do chamado, enquanto `ChamadoService` concentra as regras de negócio.

### O – Open/Closed Principle (OCP)

O sistema está aberto para extensão e fechado para modificação, permitindo a inclusão de novos tipos de usuários ou categorias sem alteração do código existente.

### L – Liskov Substitution Principle (LSP)

As classes `Cliente` e `Tecnico` podem substituir a classe `Usuario` sem comprometer o funcionamento do sistema.

### I – Interface Segregation Principle (ISP)

Foram utilizadas interfaces pequenas e específicas (`IAtribuivel` e `IEncerravel`), evitando a implementação de métodos desnecessários.

### D – Dependency Inversion Principle (DIP)

As regras de negócio dependem de abstrações (interfaces), e não de implementações concretas, facilitando manutenção e evolução do sistema.

---

## 8. Estrutura do Projeto

```
MedCareSupportSystem
│
├── interfaces
│   ├── IAtribuivel.java
│   └── IEncerravel.java
│
├── model
│   ├── Usuario.java
│   ├── Cliente.java
│   ├── Tecnico.java
│   ├── Chamado.java
│   ├── Categoria.java
│   └── HistoricoChamado.java
│
├── repository
│   ├── IChamadoRepository.java
│   └── InMemoryChamadoRepository.java
│
├── service
│   └── ChamadoService.java
│
└── Main.java
```
