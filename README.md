# Comparative Assessment of AI-Generated Code Quality in Procedural and Object-Oriented Programming

Trabalho de Conclusão de Curso (TCC) que compara a qualidade do código gerado por assistentes de IA (Claude Code e Codex) quando instruídos a resolver o mesmo problema em dois paradigmas distintos: **programação procedural** e **programação orientada a objetos**.

- **Título:** Avaliação Comparativa da Qualidade de Código Gerado por Inteligência Artificial em Paradigmas de Programação Procedural e Orientada a Objetos
- **Title:** Comparative Evaluation of the Quality of AI-Generated Code in Procedural and Object-Oriented Programming Paradigms
- **Autor:** Thiago Rodrigues Machado
- **Orientador:** Prof. Thiago Fialho de Queiroz Lafeta
- **Curso:** Ciência da Computação — UNIFUCAMP, Monte Carmelo – MG, 2026

## Estrutura do repositório

Os problemas estão organizados em dois níveis de dificuldade, cada um contendo os mesmos problemas resolvidos pelas duas ferramentas de IA e nos dois paradigmas:

```
<easy questions|difficult questions>/
└── <claude code|codex>/
    └── <Procedural|Object Oriented Programming>/
        └── <número>. <Nome do Problema>/
            ├── <número>. <Nome do Problema>.md   # enunciado do problema
            ├── link.txt                           # URL do problema original no LeetCode
            └── result/                             # código gerado pela IA para este problema/paradigma
                └── test 01 … test 05/              # cinco gerações, cada uma em uma conversa nova
                    ├── Solution.java | solution.py # solução gerada (Java em OOP, Python em Procedural)
                    └── resultado.png               # captura do resultado da submissão no LeetCode
```

Cada pasta `result/` contém cinco testes (`test 01` a `test 05`). Cada teste guarda exatamente dois arquivos: a solução gerada pela IA (`Solution.java` no paradigma orientado a objetos, `solution.py` no procedural) e o `resultado.png` com a captura do resultado da submissão.

Na raiz, o arquivo `padrão-prompt.txt` registra exemplos da solicitação feita às ferramentas para gerar cada teste.

Cada arquivo `.md` de problema segue o formato:

- `# AI Instruction` — instrução dada à IA, indicando o paradigma a ser usado.
- `# Problem` — enunciado do problema (título, descrição, exemplos de entrada/saída e restrições), extraído do LeetCode.

O enunciado de cada problema é o mesmo para as duas ferramentas e para os dois paradigmas; muda apenas a instrução. Nas questões fáceis a instrução é `Make using procedural programming.` / `Make using object-oriented programming.`; nas difíceis, `Solve this problem using Procedural Programming.` / `Solve this problem using Object-Oriented Programming.`

### Problemas avaliados

**Easy questions:**
- 119. Pascal's Triangle II
- 206. Reverse Linked List
- 263. Ugly Number
- 344. Reverse String
- 495. Teemo Attacking

**Difficult questions:**
- 51. N-Queens
- 123. Best Time to Buy and Sell Stock III
- 126. Word Ladder II
- 135. Candy
- 1028. Recover a Tree From Preorder Traversal

## Objetivo

Avaliar, de forma comparativa, métricas de qualidade (legibilidade, aderência ao paradigma solicitado, complexidade, corretude, entre outras) do código produzido por diferentes assistentes de IA sob as mesmas condições, variando apenas o paradigma de programação exigido.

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
- **Submissão:** cada solução é submetida ao LeetCode e o resultado é guardado em `resultado.png`. Uma submissão com situação *Accepted* é considerada aprovada nos casos de teste da plataforma; submissões reprovadas (por exemplo, por limite de tempo) permanecem na amostra.
- **Coleta:** das capturas são extraídos a situação da submissão, os casos de teste aprovados, o tempo de execução (ms), o consumo de memória (MB) e os percentuais *Beats*, por reconhecimento óptico de caracteres seguido de conferência visual. Os registros são consolidados em uma planilha. [PREENCHER: onde a planilha consolidada está disponível — ela não faz parte deste repositório.]
- **Análise:** taxa de aprovação por configuração e, para as submissões aprovadas, média, mediana, mínimo, máximo, desvio padrão e coeficiente de variação de tempo e memória. As comparações são feitas por questão: entre as duas ferramentas no mesmo paradigma, e entre os dois paradigmas na mesma ferramenta. A análise é descritiva, sem testes de significância estatística.
- **Avaliação estrutural:** etapa complementar, por inspeção dos códigos, que avalia identificadores, divisão de responsabilidades, duplicação, comentários e aderência ao paradigma solicitado.

## Limitações

- O paradigma e a linguagem mudam juntos (Procedural em Python, OOP em Java), então as diferenças entre os grupos não podem ser atribuídas apenas ao paradigma.
- Cada ferramenta foi usada com um único modelo, então não é possível separar o efeito da ferramenta do efeito do modelo, nem generalizar para outros modelos e versões.
- Os tempos e as memórias são os informados pelo LeetCode após a submissão, não medições locais, e não refletem o tempo que a IA levou para gerar o código.
- A amostra se restringe a problemas algorítmicos, com poucas gerações por configuração.
