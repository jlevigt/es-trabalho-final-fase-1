# Análise de Caixa-Branca e Complexidade Ciclomática — Fase 2

**Projeto:** Sistema de Biblioteca — Engenharia de Software (IFCE)  
**Classe analisada:** [`RegrasBiblioteca.java`](../src/main/java/br/edu/biblioteca/RegrasBiblioteca.java)  
**Ferramenta de cobertura:** JaCoCo `0.8.12` (`mvn clean test`)

---

## 1. Cobertura Antes e Depois (JaCoCo)

### 1.1 Cobertura da Suíte da Fase 1 (Antes — 84 testes)

| Métrica | Coberto | Total | Perdido | Percentual |
|---|---:|---:|---:|---:|
| **Instruções** | 181 | 183 | 2 | **98,91%** |
| **Ramos** | 38 | 40 | 2 | **95,00%** |
| **Linhas** | 45 | 46 | 1 | **97,83%** |

**Ramos não cobertos na Fase 1:**
1. **`podeEmprestar` (linha 73 — `7/8` ramos, `87,50%`):** Faltava exercitar o ramo em que `emprestimosAtivos <= limiteEmprestimos(tipo)` é `true`, `multaPendenteCentavos < 1000` é `false` e `!possuiAtraso` é `false` (ou seja, multa acima da tolerância **e** atraso ativo simultaneamente).
2. **`multaTotalCentavos` (linhas 97–98 — `5/6` ramos, `83,33%`):** Faltava exercitar o ramo `true` de `if (total > TETO_MULTA_TOTAL_CENTAVOS)` (e as 2 instruções da linha 98). Na Fase 1, `CT-MT-13` (`[30, 30, 30]`) somava apenas `5000 + 5000 = 10000` devido ao bug do laço iniciar em `i = 1`, nunca ultrapassando `10000`.

### 1.2 Cobertura Após os Novos Testes (Depois — 86 testes)

| Métrica | Coberto | Total | Perdido | Percentual |
|---|---:|---:|---:|---:|
| **Instruções** | 183 | 183 | 0 | **100,00%** |
| **Ramos** | 40 | 40 | 0 | **100,00%** |
| **Linhas** | 46 | 46 | 0 | **100,00%** |

**Novos testes adicionados na Fase 2:**
- `CT-PE-15 [CB]` em [`PodeEmprestarTest.java`](../src/test/java/br/edu/biblioteca/PodeEmprestarTest.java): `podeEmprestar(ALUNO, 0, 1001, true)` -> esperado `false`.
- `CT-MT-14 [CB]` em [`MultaTotalCentavosTest.java`](../src/test/java/br/edu/biblioteca/MultaTotalCentavosTest.java): `multaTotalCentavos(ALUNO, new int[]{30, 30, 30, 30})` -> esperado `10000`.
  - **Novo defeito revelado:** Ao executar a linha 98, o sistema retornou `5000` (`TETO_MULTA_CENTAVOS`) em vez de `10000` (`TETO_MULTA_TOTAL_CENTAVOS`), registrado em [`DEFEITOS.md`](DEFEITOS.md) como defeito da Fase 2.

---

## 2. Grafos de Fluxo de Controle, `V(G)` e Conjunto-Base

> **Convenção adotada (conforme aula):** cada `if`, `for`, `while`, `case` e operador ternário (`? :`) é um nó predicado. Operadores `&&` e `||` dentro de uma condição e chamadas a outros métodos não contam como nós predicado.

---

### 2.1 `multaCentavos(TipoUsuario tipo, int diasAtraso)` (linhas 52–65)

```mermaid
flowchart TD
    N1["N1: exigirTipo(tipo); dias = diasAtraso (L53-54)"] --> N2{"N2: tipo == PROFESSOR? (L55)"}
    N2 -->|T| N3["N3: dias = max(0, diasAtraso - 2) (L56)"]
    N2 -->|F| N4["N4: junção (L58)"]
    N3 --> N4
    N4 --> N5{"N5: dias <= 11? (L59)"}
    N5 -->|T| N6["N6: multa = dias * 100 (L60)"]
    N5 -->|F| N7["N7: multa = 1000 + (dias - 10) * 200 (L62)"]
    N6 --> N8["N8: return multa (L64)"]
    N7 --> N8
```

- **Cálculo de `V(G)` pelas três fórmulas:**
  - **Arestas e Nós (`E - N + 2`):** `E = 9`, `N = 8` $\rightarrow V(G) = 9 - 8 + 2 = \mathbf{3}$
  - **Nós Predicado (`P + 1`):** `P = 2` (`N2`, `N5`) $\rightarrow V(G) = 2 + 1 = \mathbf{3}$
  - **Regiões (`R`):** 2 regiões internas (`N2-N3-N4` e `N5-N6-N8-N7`) + 1 região externa $\rightarrow V(G) = \mathbf{3}$

- **Conjunto-base (3 caminhos) e casos de teste:**

| Caminho | Sequência de Nós | Condições | Caso de Teste |
|---|---|---|---|
| **C1** | `N1 -> N2(F) -> N4 -> N5(T) -> N6 -> N8` | `tipo != PROFESSOR`, `dias <= 11` | `CT-MC-06` (`ALUNO, 5` -> `500`) |
| **C2** | `N1 -> N2(T) -> N3 -> N4 -> N5(T) -> N6 -> N8` | `tipo == PROFESSOR`, `dias <= 11` | `CT-MC-15` (`PROFESSOR, 4` -> `100`) |
| **C3** | `N1 -> N2(F) -> N4 -> N5(F) -> N7 -> N8` | `tipo != PROFESSOR`, `dias > 11` | `CT-MC-09` (`ALUNO, 12` -> `1400`) |

---

### 2.2 `podeRenovar(TipoUsuario tipo, int renovacoesFeitas, boolean possuiReserva, boolean emAtraso)` (linhas 78–86)

```mermaid
flowchart TD
    N1["N1: exigirTipo(tipo) (L80)"] --> N2{"N2: renovacoesFeitas < 0? (L81)"}
    N2 -->|T| N3["N3: throw IllegalArgumentException (L82)"]
    N2 -->|F| N4{"N4: tipo == PROFESSOR ? (L84)"}
    N4 -->|T| N5["N5: maximo = 4 (L84)"]
    N4 -->|F| N6["N6: maximo = 2 (L84)"]
    N5 --> N7["N7: return renovacoesFeitas < maximo && !possuiReserva && !emAtraso (L85)"]
    N6 --> N7
    N3 --> N8(["N8: Fim"])
    N7 --> N8
```

- **Cálculo de `V(G)` pelas três fórmulas:**
  - **Arestas e Nós (`E - N + 2`):** `E = 9`, `N = 8` $\rightarrow V(G) = 9 - 8 + 2 = \mathbf{3}$
  - **Nós Predicado (`P + 1`):** `P = 2` (`N2`, `N4`) $\rightarrow V(G) = 2 + 1 = \mathbf{3}$
  - **Regiões (`R`):** 2 regiões internas (`N4-N5-N7-N6` e `N2-N3-N8-N7`) + 1 região externa $\rightarrow V(G) = \mathbf{3}$

- **Conjunto-base (3 caminhos) e casos de teste:**

| Caminho | Sequência de Nós | Condições | Caso de Teste |
|---|---|---|---|
| **C1** | `N1 -> N2(T) -> N3 -> N8` | `renovacoesFeitas < 0` | `CT-PR-01` (`ALUNO, -1, false, false` -> exceção) |
| **C2** | `N1 -> N2(F) -> N4(T) -> N5 -> N7 -> N8` | `renovacoesFeitas >= 0`, `tipo == PROFESSOR` | `CT-PR-08` (`PROFESSOR, 0, false, false` -> `true`) |
| **C3** | `N1 -> N2(F) -> N4(F) -> N6 -> N7 -> N8` | `renovacoesFeitas >= 0`, `tipo != PROFESSOR` | `CT-PR-04` (`ALUNO, 0, false, false` -> `true`) |

---

### 2.3 `multaTotalCentavos(TipoUsuario tipo, int[] diasAtrasoPorEmprestimo)` (linhas 88–101)

```mermaid
flowchart TD
    N1["N1: exigirTipo(tipo) (L89)"] --> N2{"N2: diasAtrasoPorEmprestimo == null? (L90)"}
    N2 -->|T| N3["N3: throw IllegalArgumentException (L91)"]
    N2 -->|F| N4["N4: total = 0; i = 1 (L93-94)"]
    N4 --> N5{"N5: i < length? (L94)"}
    N5 -->|T| N6["N6: total += multaCentavos(...); i++ (L94-95)"]
    N6 --> N5
    N5 -->|F| N7{"N7: total > TETO_MULTA_TOTAL_CENTAVOS? (L97)"}
    N7 -->|T| N8["N8: total = TETO_MULTA_CENTAVOS (L98)"]
    N7 -->|F| N9["N9: return total (L100)"]
    N8 --> N9
    N3 --> N10(["N10: Fim"])
    N9 --> N10
```

- **Cálculo de `V(G)` pelas três fórmulas:**
  - **Arestas e Nós (`E - N + 2`):** `E = 12`, `N = 10` $\rightarrow V(G) = 12 - 10 + 2 = \mathbf{4}$
  - **Nós Predicado (`P + 1`):** `P = 3` (`N2`, `N5`, `N7`) $\rightarrow V(G) = 3 + 1 = \mathbf{4}$
  - **Regiões (`R`):** 3 regiões internas (ciclo `N5-N6`, desvio `N7-N8-N9` e ramo `N2-N3-N10`) + 1 região externa $\rightarrow V(G) = \mathbf{4}$

- **Conjunto-base (4 caminhos) e casos de teste:**

| Caminho | Sequência de Nós | Condições | Caso de Teste |
|---|---|---|---|
| **C1** | `N1 -> N2(T) -> N3 -> N10` | `diasAtrasoPorEmprestimo == null` | `CT-MT-03` (`ALUNO, null` -> exceção) |
| **C2** | `N1 -> N2(F) -> N4 -> N5(F) -> N7(F) -> N9 -> N10` | Não-nulo, 0 iterações (`length <= 1`), `total <= 10000` | `CT-MT-06` (`ALUNO, new int[]{}` -> `0`) |
| **C3** | `N1 -> N2(F) -> N4 -> N5(T) -> N6 -> N5(F) -> N7(F) -> N9 -> N10` | Não-nulo, `>= 1` iteração, `total <= 10000` | `CT-MT-10` (`ALUNO, new int[]{10, 10}` -> `2000`) |
| **C4** | `N1 -> N2(F) -> N4 -> (N5(T) -> N6)+ -> N5(F) -> N7(T) -> N8 -> N9 -> N10` | Não-nulo, `>= 1` iteração, `total > 10000` | `CT-MT-14` (`ALUNO, new int[]{30, 30, 30, 30}` -> `10000`) |
