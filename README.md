
# 📊 Trabalho – Implementação do Algoritmo Counting Sort (Java)

Este projeto foi desenvolvido como parte do **Trabalho – Sala de Aula Invertida (T3)**.
O objetivo é implementar o algoritmo **Counting Sort** em Java, comparar seu desempenho com outro método de ordenação e exibir os dados de processamento (tempo de execução, listas e resultados).

---

## 🧠 Objetivos do Projeto

- Implementar o **algoritmo Counting Sort**.
- Comparar o tempo de execução com outro método (ex.: `Collections.sort`).
- Exibir as listas original e ordenadas.
- Mostrar os tempos de execução em nanossegundos e milissegundos.

---

## ⚙️ Funcionalidades do Sistema

O programa apresenta um **menu interativo** (via `JOptionPane`) com as seguintes opções:

1. **Preencher Lista**Preenche a lista com os 100 números inteiros definidos no trabalho.
2. **Ordenar a Lista (Alg 1 - Counting Sort)**Executa o algoritmo Counting Sort e mede o tempo de execução.
3. **Ordenar a Lista (Alg 2 - Collections.sort)**Usa o método padrão da biblioteca Java para comparação de desempenho.
4. **Apresentar as Listas Ordenadas**Exibe as duas listas ordenadas (Counting Sort e Collections.sort).
5. **Apresentar a Lista Original**Mostra os dados da lista original antes da ordenação.
6. **Apresentar os Tempos de Execução**Mostra o tempo de execução de cada algoritmo (em nanossegundos e milissegundos).
7. **Sair**
   Encerra o programa.

---

## 💡 Sobre o Algoritmo Counting Sort

**Counting Sort** é um algoritmo de ordenação estável e eficiente para listas de inteiros não negativos.
Ele **não realiza comparações diretas**, mas conta quantas vezes cada valor aparece, e depois calcula a posição correta de cada elemento no vetor final.

**Etapas principais:**

1. Encontrar o valor máximo do vetor.
2. Criar um vetor `count` com índices de `0` até `max`.
3. Contar as ocorrências de cada número.
4. Calcular a soma acumulada de `count` (para saber as posições finais).
5. Preencher um vetor de saída de forma estável (do fim para o início).
6. Copiar o resultado de volta para o vetor original.

**Complexidade:**

- Tempo: `O(n + k)` (n = número de elementos, k = maior valor)
- Espaço: `O(k)`

---

## 📈 Dados de Processamento

O sistema coleta e exibe:

- Tempo de execução do **Algoritmo 1 (Counting Sort)**
- Tempo de execução do **Algoritmo 2 (Collections.sort)**
- Resultado em **nanossegundos** e **milissegundos**

---

## 🖥️ Execução

1. Abra o projeto no NetBeans, Eclipse ou IntelliJ.
2. Execute a classe principal `Principal.java`.
3. Utilize o menu para navegar entre as opções.
4. Compare os tempos de execução dos algoritmos.

---

## 🧩 Estrutura do Código

Principal.java

│

├── preencherListaTrabalho()   → Cria a lista de 100 elementos.

├── ordenarListaCountingSort() → Executa o Counting Sort e mede o tempo.

├── countingSort(int[] arr)    → Implementação do algoritmo Counting Sort.

├── ordenarListaCollectionsSort() → Executa Collections.sort.

├── apresentarListasOrdenadas()   → Mostra as listas ordenadas.

├── apresentarListaOriginal()     → Mostra a lista original.

└── apresentarTempos()            → Mostra tempos de execução. 

## 🧩 Autores

Desenvolvido por **Elias Silva, Amanda Monteiro, Kauã Nascimento, Jhonathan, Gabriel, Rafael Henrique**
Disciplina: Estrutura de Dados
Professor: Mulina
Turma: Noturno
