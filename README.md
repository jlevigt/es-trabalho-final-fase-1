# Projeto de Teste de Software — Sistema de Biblioteca

**Disciplina:** Engenharia de Software  
**Instituição:** Instituto Federal de Educação, Ciência e Tecnologia do Ceará (IFCE)  
**Fases Concluídas:** Fase 1 (Caixa-Preta), Fase 2 (Caixa-Branca) e Fase 3 (TDD)

---

## 📋 Visão Geral do Projeto

O projeto cobre três técnicas complementares de Engenharia de Software aplicadas ao domínio de uma biblioteca universitária:

1. **Fase 1 — Teste Caixa-Preta (PE e AVL):** Suíte de **84 casos de teste** derivada exclusivamente da especificação funcional (Anexo A), revelando **31 falhas** no sistema.
2. **Fase 2 — Teste Caixa-Branca (Cobertura e Complexidade Ciclomática):** Medição com **JaCoCo**, desenho dos Grafos de Fluxo de Controle (CFGs), cálculo de `V(G)` pelas três fórmulas e adição dos testes `CT-PE-15` e `CT-MT-14` para atingir **100% de cobertura de ramos e instruções** em `RegrasBiblioteca`, revelando **1 novo defeito** (total de **32 falhas**).
3. **Fase 3 — Desenvolvimento Orientado a Testes (TDD):** Implementação incremental da classe [`FilaReservas`](src/main/java/br/edu/biblioteca/FilaReservas.java) seguindo ciclos estritos `[red]` $\rightarrow$ `[green]` $\rightarrow$ `[refactor]` registrados no histórico Git.

---

## 📁 Estrutura dos Arquivos

- [`src/main/java/br/edu/biblioteca/`](src/main/java/br/edu/biblioteca/): Código-fonte do sistema (`RegrasBiblioteca.java`, `TipoUsuario.java` e `FilaReservas.java`).
- [`src/test/java/br/edu/biblioteca/`](src/test/java/br/edu/biblioteca/): Suíte completa em JUnit 5 com **95 testes** (84 da Fase 1 + 2 da Fase 2 + 9 de TDD da `FilaReservasTest.java`).
- [`docs/PLANO-DE-TESTES.md`](docs/PLANO-DE-TESTES.md): Mapeamento de Partição de Equivalência (PE) e Análise de Valor-Limite (AVL) da Fase 1.
- [`docs/CAIXA-BRANCA.md`](docs/CAIXA-BRANCA.md): Cobertura JaCoCo antes/depois, CFGs, cálculo de `V(G)` e conjunto-base de caminhos da Fase 2.
- [`docs/DEFEITOS.md`](docs/DEFEITOS.md): Registro dos **32 defeitos revelados** em `RegrasBiblioteca`, indicando em qual fase cada um foi encontrado.
- [`docs/USO-DE-IA.md`](docs/USO-DE-IA.md): Relatório de transparência sobre o uso de IA generativa.

---

## ⚙️ Como Executar a Suíte e Gerar o Relatório JaCoCo

### Requisitos
- **JDK 17** ou superior
- **Apache Maven 3.8+**

### Comando de Execução
```bash
mvn clean test
```

### Resultados Esperados
- **`RegrasBiblioteca`:** 86 testes executados (54 em conformidade, 32 falhas esperadas que revelam defeitos no código do professor; **100% de cobertura de instruções e ramos**).
- **`FilaReservasTest`:** 9 testes executados, **0 falhas**.
- O relatório HTML de cobertura do JaCoCo é gerado em `target/site/jacoco/index.html`.
