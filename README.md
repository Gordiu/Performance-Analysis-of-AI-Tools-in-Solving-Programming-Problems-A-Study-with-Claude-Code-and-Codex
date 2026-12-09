# Performance Analysis of Artificial Intelligence Tools in Solving Programming Problems: A Study with Claude Code and Codex

Trabalho de Conclusão de Curso (TCC) que compara o código gerado por dois assistentes de IA, **Claude Code** e **Codex**, quando instruídos a resolver os mesmos problemas do LeetCode em dois paradigmas: **programação procedural** e **programação orientada a objetos**.

> **English summary.** This repository holds the dataset of an undergraduate thesis (UNIFUCAMP, 2026). Two AI coding assistants (Claude Code and Codex) solved 10 LeetCode problems (5 easy, 5 hard) in two paradigms: procedural (Python) and object-oriented (Java). Each configuration was generated 5 times in fresh conversations, for 200 solutions in total. Every solution was submitted to LeetCode, and a screenshot of the verdict, runtime and memory is stored next to the code.

| | |
|---|---|
| **Título** | Análise do desempenho de ferramentas de inteligência artificial na resolução de problemas de programação: um estudo com Claude Code e Codex |
| **Title** | Performance Analysis of Artificial Intelligence Tools in Solving Programming Problems: A Study with Claude Code and Codex |
| **Autor** | Thiago Rodrigues Machado |
| **Orientador** | Prof. Thiago Fialho de Queiroz Lafeta |
| **Curso** | Ciência da Computação, UNIFUCAMP, Monte Carmelo – MG, 2026 |

## Sumário

- [O experimento em números](#o-experimento-em-números)
- [Problemas avaliados](#problemas-avaliados)
- [Estrutura do repositório](#estrutura-do-repositório)
- [Como navegar pelos resultados](#como-navegar-pelos-resultados)
- [Objetivo](#objetivo)
- [Metodologia](#metodologia)
- [Como reproduzir](#como-reproduzir)
- [Limitações](#limitações)
- [Como citar](#como-citar)
- [Licença](#licença)

## O experimento em números

| Item | Quantidade |
|---|---|
| Ferramentas de IA | 2 (Claude Code e Codex) |
| Paradigmas | 2 (Procedural em Python, Orientado a objetos em Java) |
| Problemas do LeetCode | 10 (5 fáceis e 5 difíceis) |
| Gerações por problema em cada configuração | 5 |
| Soluções geradas | 200 (100 em Python e 100 em Java) |
| Capturas de submissão | 200 |

## Problemas avaliados

Os mesmos 10 problemas foram usados nas quatro configurações.

| Nível | Problema | LeetCode |
|---|---|---|
| Fácil | 119. Pascal's Triangle II | [link](https://leetcode.com/problems/pascals-triangle-ii/description/) |
| Fácil | 206. Reverse Linked List | [link](https://leetcode.com/problems/reverse-linked-list/description/) |
| Fácil | 263. Ugly Number | [link](https://leetcode.com/problems/ugly-number/description/) |
| Fácil | 344. Reverse String | [link](https://leetcode.com/problems/reverse-string/description/) |
| Fácil | 495. Teemo Attacking | [link](https://leetcode.com/problems/teemo-attacking/description/) |
| Difícil | 51. N-Queens | [link](https://leetcode.com/problems/n-queens/description/) |
| Difícil | 123. Best Time to Buy and Sell Stock III | [link](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iii/description/) |
| Difícil | 126. Word Ladder II | [link](https://leetcode.com/problems/word-ladder-ii/description/) |
| Difícil | 135. Candy | [link](https://leetcode.com/problems/candy/description/) |
| Difícil | 1028. Recover a Tree From Preorder Traversal | [link](https://leetcode.com/problems/recover-a-tree-from-preorder-traversal/description/) |

## Estrutura do repositório

Os problemas estão organizados por nível de dificuldade, ferramenta e paradigma:

```
<easy questions | difficult questions>/
└── <claude code | codex>/
    └── <Procedural | Object Oriented Programming>/
        └── <número>. <Nome do Problema>/
            ├── <número>. <Nome do Problema>.md   # instrução dada à IA + enunciado
            ├── link.txt                          # URL do problema no LeetCode
            └── result/
                └── test 01 … test 05/            # cinco gerações, cada uma em uma conversa nova
                    ├── solution.py | Solution.java
                    └── resultado.png             # captura do resultado da submissão no LeetCode
```

Cada pasta `test` guarda exatamente dois arquivos:

- a solução gerada pela IA: `solution.py` no paradigma procedural ou `Solution.java` no orientado a objetos;
- o `resultado.png`, com a captura da submissão no LeetCode.

Na raiz, o arquivo `padrão-prompt.txt` registra exemplos da solicitação feita às ferramentas para gerar cada teste.

A pasta `data/` guarda a planilha [`Resultados_por_questao.xlsx`](data/Resultados_por_questao.xlsx). Para cada questão, ela mostra os casos aprovados e a média ± desvio padrão amostral do tempo (ms) e da memória (MB) dos cinco testes de cada combinação de paradigma e ferramenta.

### Formato dos enunciados

Cada arquivo `.md` de problema tem duas seções:

- `# AI Instruction`: a instrução dada à IA, que indica o paradigma a ser usado.
- `# Problem`: o enunciado do LeetCode, com título, descrição, exemplos e restrições.

O enunciado é o mesmo para as duas ferramentas e os dois paradigmas. Só a instrução muda:

| Nível | Procedural | Orientado a objetos |
|---|---|---|
| Fácil | `Make using procedural programming.` | `Make using object-oriented programming.` |
| Difícil | `Solve this problem using Procedural Programming.` | `Solve this problem using Object-Oriented Programming.` |

## Como navegar pelos resultados

Para ver uma solução e o resultado dela, siga o caminho nível › ferramenta › paradigma › problema › `result` › teste. Por exemplo, a primeira geração do Codex para o problema 263 no paradigma procedural fica em:

[`easy questions/codex/Procedural/263. Ugly Number/result/test 01/`](easy%20questions/codex/Procedural/263.%20Ugly%20Number/result/test%2001/)

Cada captura mostra:

- a situação da submissão (*Accepted*, *Time Limit Exceeded* etc.) e os casos de teste aprovados;
- o tempo de execução em ms e o consumo de memória em MB;
- os percentuais *Beats*, que comparam a submissão com as demais da plataforma.

## Objetivo

Avaliar de forma comparativa a qualidade do código produzido por diferentes assistentes de IA nas mesmas condições, variando apenas o paradigma exigido. As métricas incluem corretude, desempenho, legibilidade, complexidade e aderência ao paradigma solicitado.

## Metodologia

Pesquisa aplicada, predominantemente quantitativa, com delineamento empírico comparativo. São avaliadas quatro configurações:

| Ferramenta | Modelo | Paradigma solicitado | Linguagem |
|---|---|---|---|
| Claude Code (Anthropic) | Claude Opus 5.5 | Procedural | Python |
| Claude Code (Anthropic) | Claude Opus 5.5 | Orientado a objetos | Java |
| Codex (OpenAI) | GPT-5.6 Sol | Procedural | Python |
| Codex (OpenAI) | GPT-5.6 Sol | Orientado a objetos | Java |

- **Amostra:** 10 problemas do LeetCode (5 fáceis e 5 difíceis), os mesmos nas quatro configurações.
- **Geração:** 5 gerações por problema em cada configuração, cada uma em uma conversa nova, sem reaproveitar o histórico das anteriores. São 20 soluções por problema, 50 por configuração e 200 no total.
- **Submissão:** cada solução é submetida ao LeetCode e o resultado é guardado em `resultado.png`. Uma submissão com situação *Accepted* é considerada aprovada nos casos de teste da plataforma. Submissões reprovadas, por exemplo por limite de tempo, permanecem na amostra.
- **Coleta:** das capturas são extraídos a situação da submissão, os casos de teste aprovados, o tempo de execução (ms), o consumo de memória (MB) e os percentuais *Beats*. A extração usa reconhecimento óptico de caracteres seguido de conferência visual. Os registros são consolidados na planilha [`data/Resultados_por_questao.xlsx`](data/Resultados_por_questao.xlsx).
- **Análise:** taxa de aprovação por configuração e, para as submissões aprovadas, média, mediana, mínimo, máximo, desvio padrão e coeficiente de variação de tempo e memória. As comparações são feitas por questão: entre as duas ferramentas no mesmo paradigma, e entre os dois paradigmas na mesma ferramenta. A análise é descritiva, sem testes de significância estatística.
- **Avaliação estrutural:** etapa complementar, por inspeção dos códigos, que avalia identificadores, divisão de responsabilidades, duplicação, comentários e aderência ao paradigma solicitado.

## Como reproduzir

1. Escolha um problema e abra o arquivo `.md` dele na pasta da configuração desejada.
2. Abra uma conversa nova no Claude Code ou no Codex, sem histórico anterior.
3. Envie o arquivo `.md` com a solicitação registrada em `padrão-prompt.txt`.
4. Submeta a solução gerada no LeetCode, usando a linguagem da configuração (Python ou Java).
5. Repita os passos 2 a 4 até completar cinco gerações.

Os resultados podem variar. Os modelos não são determinísticos, e o LeetCode mede tempo e memória no próprio servidor, sob carga variável.

## Limitações

- O paradigma e a linguagem mudam juntos (Procedural em Python, OOP em Java). Por isso, as diferenças entre os grupos não podem ser atribuídas apenas ao paradigma.
- Cada ferramenta foi usada com um único modelo. Não é possível separar o efeito da ferramenta do efeito do modelo, nem generalizar para outros modelos e versões.
- Os tempos e as memórias são os informados pelo LeetCode após a submissão, não medições locais. Eles não refletem o tempo que a IA levou para gerar o código.
- A amostra se restringe a problemas algorítmicos, com poucas gerações por configuração.

## Como citar

```
MACHADO, Thiago Rodrigues. Análise do desempenho de ferramentas de inteligência artificial
na resolução de problemas de programação: um estudo com Claude Code e Codex.
2026. Trabalho de Conclusão de Curso (Bacharelado em Ciência da Computação) –
UNIFUCAMP, Monte Carmelo, 2026.
```

## Licença

- **Códigos** (`solution.py` e `Solution.java`): [MIT](LICENSE).
- **Capturas de tela, documentação e demais textos:** [Creative Commons Atribuição 4.0 Internacional (CC BY 4.0)](https://creativecommons.org/licenses/by/4.0/deed.pt_BR).

Os enunciados dos problemas pertencem ao [LeetCode](https://leetcode.com/) e estão aqui apenas como referência para a pesquisa.
