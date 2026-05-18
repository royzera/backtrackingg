# Backtracking — N-Rainhas e Soma dos Subconjuntos

Implementações em Java dos problemas das N-Rainhas e da Soma dos Subconjuntos usando backtracking.

---

## N-Rainhas

### Descrição

Dado um tabuleiro N×N, posicionar N rainhas de forma que nenhuma ataque outra (mesma linha, coluna ou diagonal).

### Como executar

```bash
javac NQueens.java
java NQueens
```

### Tabela de Resultados

| N  | 1ª Solução (iter) | Todas (iter)  | Nº Soluções | Tempo All (ms) |
|----|-------------------|---------------|-------------|----------------|
| 2  | 6                 | 6             | 0           | 0              |
| 3  | 18                | 18            | 0           | 0              |
| 4  | 26                | 60            | 2           | 0              |
| 5  | 15                | 220           | 10          | 0              |
| 6  | 171               | 894           | 4           | 0              |
| 7  | 42                | 3.584         | 40          | 0              |
| 8  | 876               | 15.720        | 92          | 0              |
| 9  | 333               | 72.378        | 352         | 2              |
| 10 | 975               | 348.150       | 724         | 15             |
| 11 | 517               | 1.806.706     | 2.680       | 20             |
| 12 | 3.066             | 10.103.868    | 14.200      | 107            |
| 13 | 1.365             | 59.815.314    | 73.712      | 620            |
| 14 | 26.495            | 377.901.398   | 365.596     | 3.838          |

### Complexidade

**1ª solução**

A cada linha há no máximo N escolhas de coluna. A verificação `isSafe` poda ramificações inválidas antes de continuar, mas no pior caso o algoritmo percorre toda a árvore de possibilidades antes de encontrar (ou descartar) uma solução. O tempo é **O(n!)** e o espaço é **O(n)**, considerando o vetor `board` e a pilha de recursão de profundidade N.

**Todas as soluções**

O comportamento é o mesmo, mas sem parar ao encontrar a primeira solução válida. Todo o espaço de busca é explorado. O tempo continua sendo **O(n!)**, porém com constante muito maior na prática: para N=14 foram ~378 milhões de iterações contra ~26 mil da primeira solução. O espaço passa a ser **O(n · S)**, onde S é o número de soluções armazenadas.

---

## Soma dos Subconjuntos

### Descrição

Dado um conjunto de inteiros, encontrar subconjuntos não-vazios cuja soma seja zero.

### Como executar

```bash
javac SubsetSum.java
java SubsetSum
```

### Exemplos Pequenos

| Conjunto             | 1ª Solução       | Iter (1ª) | Todas as Soluções                          | Iter (todas) |
|----------------------|------------------|-----------|---------------------------------------------|--------------|
| {−7, −3, −2, 5, 8}  | {−3, −2, 5}      | 39        | 1 → {−3, −2, 5}                            | 63           |
| {1, 2, 3, 4, 5, 10} | Nenhuma          | 127       | 0                                           | 127          |
| {−5, 2, 3, −1, 1}   | {−5, 2, 3}       | 7         | 3 → {−5,2,3}, {−5,2,3,−1,1}, {−1,1}       | 63           |

### Pior Caso — Conjuntos Só Positivos (sem solução possível)

| Tamanho | Range  | Solução? | Iterações     | Tempo (ms) |
|---------|--------|----------|---------------|------------|
| 10      | [1,51] | Não      | 2.047         | 0          |
| 15      | [1,51] | Não      | 65.535        | 1          |
| 20      | [1,51] | Não      | 2.097.151     | 54         |
| 22      | [1,51] | Não      | 8.388.607     | 51         |
| 24      | [1,51] | Não      | 33.554.431    | 206        |
| 26      | [1,51] | Não      | 134.217.727   | 853        |
| 28      | [1,51] | Não      | 536.870.911   | 3.491      |
| 30      | [1,51] | Não      | 2.147.483.647 | 14.453     |

A cada dois elementos a mais no conjunto as iterações quadruplicam, o que confirma o crescimento exponencial.

### Complexidade

**1ª solução**

Cada elemento pode ou não fazer parte do subconjunto, formando uma árvore binária de profundidade N. No pior caso, quando não existe solução, todos os 2ⁿ subconjuntos são visitados. Quando existe solução, a busca para assim que ela é encontrada, o que pode ser bem mais rápido dependendo do conjunto. O tempo é **O(2ⁿ)** e o espaço é **O(n)**.

**Todas as soluções**

O espaço inteiro de subconjuntos é percorrido sem interrupção. O número de iterações é exatamente 2^(n+1) − 1, confirmado pelos experimentos: para n=5 foram 63 iterações (= 2⁶ − 1) e para n=6 foram 127 (= 2⁷ − 1). O tempo é **O(2ⁿ)** e o espaço também é **O(2ⁿ)** no pior caso, pois todos os subconjuntos encontrados ficam armazenados.

---

## Comparativo

| Problema      | Variante      | Tempo    | Espaço     | Para na 1ª solução? |
|---------------|---------------|----------|------------|---------------------|
| N-Rainhas     | 1ª solução    | O(n!)    | O(n)       | Sim                 |
| N-Rainhas     | Todas         | O(n!)    | O(n · S)   | Não                 |
| Subset Sum    | 1ª solução    | O(2ⁿ)    | O(n)       | Sim                 |
| Subset Sum    | Todas         | O(2ⁿ)    | O(2ⁿ)      | Não                 |