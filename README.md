# Comparative Assessment of AI-Generated Code Quality in Procedural and Object-Oriented Programming

Trabalho de Conclusão de Curso (TCC) que compara a qualidade do código gerado por assistentes de IA (Claude Code e Codex) quando instruídos a resolver o mesmo problema em dois paradigmas distintos: **programação procedural** e **programação orientada a objetos**.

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
                └── test 01 … test 05/              # cinco execuções independentes do mesmo prompt
                    ├── Solution.java | solution.py # solução gerada (Java em OOP, Python em Procedural)
                    └── resultado.png               # print do resultado obtido
```

Cada pasta `result/` contém cinco testes (`test 01` a `test 05`). Cada teste guarda exatamente dois arquivos: a solução gerada pela IA (`Solution.java` no paradigma orientado a objetos, `solution.py` no procedural) e o `resultado.png` com o print do resultado.

Cada arquivo `.md` de problema segue o formato:

- `# AI Instruction` — instrução dada à IA, indicando o paradigma a ser usado.
- `# Problem` — enunciado do problema (título, descrição, exemplos de entrada/saída e restrições), extraído do LeetCode.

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
