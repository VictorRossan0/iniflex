# 🚀 Teste Prático - Projedata Informática - Vaga: Desenvolvedor de Software Júnior (Área Contábil/Fiscal)

---

## 📌 Visão Geral

Este projeto foi desenvolvido como parte do processo seletivo da **Projedata Informática**, com foco na vaga de Desenvolvedor de Software Júnior voltada à área **Contábil/Fiscal**.

A aplicação simula um cenário comum em sistemas empresariais: o gerenciamento de funcionários, com operações que envolvem **cálculos financeiros, organização de dados e regras de negócio**.

---

## 🎯 Objetivo do Projeto

Demonstrar na prática:

- Organização de código orientado a objetos
- Manipulação de dados financeiros com precisão
- Tratamento e formatação de datas
- Processamento e análise de dados
- Clareza na implementação de regras de negócio

Além disso, o projeto busca refletir situações reais encontradas em sistemas **ERP e rotinas fiscais/contábeis**, como cálculos e agrupamentos.

---

## 🛠️ Tecnologias Utilizadas

- **Java 23**
- **java.time (API moderna de datas)**
- **Collections Framework**
- **BigDecimal** (essencial para cálculos financeiros confiáveis)
- **Stream API** (processamento eficiente de dados)

---

## 📂 Estrutura do Projeto

```bash
src/
 ├── model/
 │    ├── Pessoa.java
 │    └── Funcionario.java
 └── Principal.java
```

---

## ⚙️ Funcionalidades implementadas

O sistema executa as seguintes operações:

- Inserção de funcionários em lista
- Remoção de funcionário específico
- Impressão formatada dos dados:
    1. Datas no formato `dd/MM/yyyy`
    2. Valores monetários no padrão brasileiro
- Aplicação de aumento salarial de 10%
- Agrupamento de funcionários por função
- Listagem de funcionários por grupo
- Filtro de aniversariantes (meses 10 e 12)
- Identificação do funcionário mais velho
- Ordenação alfabética dos funcionários
- Cálculo do total de salários
- Cálculo de salários mínimos por funcionário

---

## ▶️ Como executar o projeto

1. Clone o repositório:

    ```bash
    git clone https://github.com/VictorRossan0/iniflex.git
    ```

2. Acesse a pasta do projeto:

    ```bash
    cd iniflex
    ```

3. Acesse a pasta src:

    ```bash
    cd src
    ```

4. Compile o projeto:

    ```bash
    javac src/model/-.java src/Principal.java
    ```

5. Execute:

    ```bash
    java -cp src Principal
    ```

---

## 💡 Decisões de implementação

- Foi utilizada herança para representar a relação entre `Pessoa` e `Funcionário`
- `BigDecimal` foi escolhido para garantir precisão em cálculos financeiros
- A aplicação foi mantida simples e direta, com foco em legibilidade
- Parte da lógica foi implementada utilizando `Stream API` para melhor expressividade

---

## 📎 Observações

- Os dados dos funcionários foram inseridos diretamente no código para simplificar a execução
- O projeto não utiliza frameworks externos, conforme proposta de manter a solução objetiva

---

## 👨‍💻 Autor

Desenvolvido por Victor Rossano

---
