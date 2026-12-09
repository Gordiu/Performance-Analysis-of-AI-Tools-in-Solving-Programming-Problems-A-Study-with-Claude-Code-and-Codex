# Performance Analysis of Artificial Intelligence Tools in Solving Programming Problems: A Study with Claude Code and Codex

**Idioma:** [Português](README.md) | [English](README.en.md) | Español

Trabajo de fin de grado (TCC) que compara el código generado por dos asistentes de IA, **Claude Code** y **Codex**, cuando se les pide resolver los mismos problemas de LeetCode en dos paradigmas: **programación procedimental** y **programación orientada a objetos**.

| | |
|---|---|
| **Título (portugués)** | Análise do desempenho de ferramentas de inteligência artificial na resolução de problemas de programação: um estudo com Claude Code e Codex |
| **Título** | Análisis del desempeño de herramientas de inteligencia artificial en la resolución de problemas de programación: un estudio con Claude Code y Codex |
| **Autor** | Thiago Rodrigues Machado |
| **Director** | Prof. Thiago Fialho de Queiroz Lafeta |
| **Carrera** | Ciencias de la Computación, UNIFUCAMP, Monte Carmelo – MG, Brasil, 2026 |

## Índice

- [El experimento en números](#el-experimento-en-números)
- [Problemas evaluados](#problemas-evaluados)
- [Estructura del repositorio](#estructura-del-repositorio)
- [Cómo navegar por los resultados](#cómo-navegar-por-los-resultados)
- [Objetivo](#objetivo)
- [Metodología](#metodología)
- [Cómo reproducir](#cómo-reproducir)
- [Limitaciones](#limitaciones)
- [Cómo citar](#cómo-citar)
- [Licencia](#licencia)

## El experimento en números

| Elemento | Cantidad |
|---|---|
| Herramientas de IA | 2 (Claude Code y Codex) |
| Paradigmas | 2 (Procedimental en Python, Orientado a objetos en Java) |
| Problemas de LeetCode | 10 (5 fáciles y 5 difíciles) |
| Generaciones por problema en cada configuración | 5 |
| Soluciones generadas | 200 (100 en Python y 100 en Java) |
| Capturas de envío | 200 |

## Problemas evaluados

Se usaron los mismos 10 problemas en las cuatro configuraciones.

| Nivel | Problema | LeetCode |
|---|---|---|
| Fácil | 119. Pascal's Triangle II | [enlace](https://leetcode.com/problems/pascals-triangle-ii/description/) |
| Fácil | 206. Reverse Linked List | [enlace](https://leetcode.com/problems/reverse-linked-list/description/) |
| Fácil | 263. Ugly Number | [enlace](https://leetcode.com/problems/ugly-number/description/) |
| Fácil | 344. Reverse String | [enlace](https://leetcode.com/problems/reverse-string/description/) |
| Fácil | 495. Teemo Attacking | [enlace](https://leetcode.com/problems/teemo-attacking/description/) |
| Difícil | 51. N-Queens | [enlace](https://leetcode.com/problems/n-queens/description/) |
| Difícil | 123. Best Time to Buy and Sell Stock III | [enlace](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iii/description/) |
| Difícil | 126. Word Ladder II | [enlace](https://leetcode.com/problems/word-ladder-ii/description/) |
| Difícil | 135. Candy | [enlace](https://leetcode.com/problems/candy/description/) |
| Difícil | 1028. Recover a Tree From Preorder Traversal | [enlace](https://leetcode.com/problems/recover-a-tree-from-preorder-traversal/description/) |

## Estructura del repositorio

Los problemas están organizados por nivel de dificultad, herramienta y paradigma. Los nombres de las carpetas están en inglés:

```
<easy questions | difficult questions>/
└── <claude code | codex>/
    └── <Procedural | Object Oriented Programming>/
        └── <número>. <Nombre del Problema>/
            ├── <número>. <Nombre del Problema>.md   # instrucción dada a la IA + enunciado
            ├── link.txt                             # URL del problema en LeetCode
            └── result/
                └── test 01 … test 05/               # cinco generaciones, cada una en una conversación nueva
                    ├── solution.py | Solution.java
                    └── resultado.png                # captura del resultado del envío en LeetCode
```

Cada carpeta `test` contiene exactamente dos archivos:

- la solución generada por la IA: `solution.py` en el paradigma procedimental o `Solution.java` en el orientado a objetos;
- `resultado.png`, con la captura del envío en LeetCode.

En la raíz, el archivo `padrão-prompt.txt` registra ejemplos de la solicitud hecha a las herramientas para generar cada prueba. Las solicitudes se escribieron en portugués.

La carpeta `data/` contiene los datos extraídos de las capturas:

- [`resultados_por_submissao.csv`](data/resultados_por_submissao.csv) y [`resultados_por_submissao.json`](data/resultados_por_submissao.json): una fila por envío (200 en total), con estado, casos aprobados, tiempo (ms), memoria (MB), porcentajes *Beats* (cuando están disponibles, como fracción de 0 a 1) y la ruta de la captura. Los nombres de las columnas están en portugués.
- [`Resultados_por_questao.xlsx`](data/Resultados_por_questao.xlsx): para cada problema, los casos aprobados y la media ± desviación estándar muestral del tiempo y de la memoria de las cinco pruebas de cada combinación de paradigma y herramienta.

### Formato de los enunciados

Cada archivo `.md` de problema tiene dos secciones:

- `# AI Instruction`: la instrucción dada a la IA, que indica el paradigma a usar.
- `# Problem`: el enunciado de LeetCode, con título, descripción, ejemplos y restricciones.

El enunciado es el mismo para las dos herramientas y los dos paradigmas. Solo cambia la instrucción:

| Nivel | Procedimental | Orientado a objetos |
|---|---|---|
| Fácil | `Make using procedural programming.` | `Make using object-oriented programming.` |
| Difícil | `Solve this problem using Procedural Programming.` | `Solve this problem using Object-Oriented Programming.` |

## Cómo navegar por los resultados

Para ver una solución y su resultado, siga la ruta nivel › herramienta › paradigma › problema › `result` › prueba. Por ejemplo, la primera generación de Codex para el problema 263 en el paradigma procedimental está en:

[`easy questions/codex/Procedural/263. Ugly Number/result/test 01/`](easy%20questions/codex/Procedural/263.%20Ugly%20Number/result/test%2001/)

Cada captura muestra:

- el estado del envío (*Accepted*, *Time Limit Exceeded*, etc.) y los casos de prueba aprobados;
- el tiempo de ejecución en ms y el consumo de memoria en MB;
- los porcentajes *Beats*, que comparan el envío con los demás de la plataforma.

## Objetivo

Comparar la calidad del código producido por distintos asistentes de IA en las mismas condiciones, variando solo el paradigma exigido. Las métricas incluyen corrección, desempeño, legibilidad, complejidad y adherencia al paradigma solicitado.

## Metodología

Investigación aplicada, predominantemente cuantitativa, con diseño empírico comparativo. Se evalúan cuatro configuraciones:

| Herramienta | Modelo | Paradigma solicitado | Lenguaje |
|---|---|---|---|
| Claude Code (Anthropic) | Claude Opus 5.5 | Procedimental | Python |
| Claude Code (Anthropic) | Claude Opus 5.5 | Orientado a objetos | Java |
| Codex (OpenAI) | GPT-5.6 Sol | Procedimental | Python |
| Codex (OpenAI) | GPT-5.6 Sol | Orientado a objetos | Java |

- **Muestra:** 10 problemas de LeetCode (5 fáciles y 5 difíciles), los mismos en las cuatro configuraciones.
- **Generación:** 5 generaciones por problema en cada configuración, cada una en una conversación nueva, sin reutilizar el historial de las anteriores. Son 20 soluciones por problema, 50 por configuración y 200 en total.
- **Envío:** cada solución se envía a LeetCode y el resultado se guarda en `resultado.png`. Un envío con estado *Accepted* se considera aprobado en los casos de prueba de la plataforma. Los envíos reprobados, por ejemplo por límite de tiempo, permanecen en la muestra.
- **Recolección:** de las capturas se extraen el estado del envío, los casos de prueba aprobados, el tiempo de ejecución (ms), el consumo de memoria (MB) y los porcentajes *Beats*. La extracción usa reconocimiento óptico de caracteres seguido de verificación visual. Los registros se consolidan en la carpeta [`data/`](data/).
- **Análisis:** tasa de aprobación por configuración y, para los envíos aprobados, media, mediana, mínimo, máximo, desviación estándar y coeficiente de variación del tiempo y la memoria. Las comparaciones se hacen por problema: entre las dos herramientas en el mismo paradigma, y entre los dos paradigmas en la misma herramienta. El análisis es descriptivo, sin pruebas de significancia estadística.
- **Evaluación estructural:** etapa complementaria, por inspección del código, que evalúa identificadores, división de responsabilidades, duplicación, comentarios y adherencia al paradigma solicitado.

## Cómo reproducir

1. Elija un problema y abra su archivo `.md` en la carpeta de la configuración deseada.
2. Abra una conversación nueva en Claude Code o en Codex, sin historial previo.
3. Envíe el archivo `.md` con la solicitud registrada en `padrão-prompt.txt`.
4. Envíe la solución generada a LeetCode, usando el lenguaje de la configuración (Python o Java).
5. Repita los pasos 2 a 4 hasta completar cinco generaciones.

Los resultados pueden variar. Los modelos no son deterministas, y LeetCode mide el tiempo y la memoria en sus propios servidores, con carga variable.

## Limitaciones

- El paradigma y el lenguaje cambian juntos (Procedimental en Python, POO en Java). Por eso, las diferencias entre los grupos no pueden atribuirse solo al paradigma.
- Cada herramienta se usó con un único modelo. No es posible separar el efecto de la herramienta del efecto del modelo, ni generalizar a otros modelos y versiones.
- Los tiempos y la memoria son los informados por LeetCode tras el envío, no mediciones locales. No reflejan el tiempo que tardó la IA en generar el código.
- La muestra se limita a problemas algorítmicos, con pocas generaciones por configuración.

## Cómo citar

```
MACHADO, Thiago Rodrigues. Análise do desempenho de ferramentas de inteligência artificial
na resolução de problemas de programação: um estudo com Claude Code e Codex.
2026. Trabalho de Conclusão de Curso (Bacharelado em Ciência da Computação) –
UNIFUCAMP, Monte Carmelo, 2026.
```

## Licencia

- **Código** (`solution.py` y `Solution.java`): [MIT](LICENSE).
- **Capturas de pantalla, documentación y demás textos:** [Creative Commons Atribución 4.0 Internacional (CC BY 4.0)](https://creativecommons.org/licenses/by/4.0/deed.es).

Los enunciados de los problemas pertenecen a [LeetCode](https://leetcode.com/) y se incluyen solo como referencia para la investigación.
