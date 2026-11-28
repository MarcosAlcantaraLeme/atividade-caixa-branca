
# Testes de Caixa Branca — Estoque em Arquivo

## 1. Introdução e identificação do cenário

Este projeto apresenta a análise estática e os testes de caixa branca de um sistema Java que consulta a quantidade de produtos armazenada em um arquivo .CSV e registra as saídas de estoque em um arquivo de movimentações no formato .txt.

O cenário utilizado é o **Cenário 2 — Controle de estoque em arquivo**. A análise considera dois métodos principais da classe `EstoqueArquivo`:

- `consultarQuantidade(String codigo)`: consulta a quantidade disponível de um produto.
- `registrarSaida(String codigo, int quantidade)`: verifica a disponibilidade e registra a saída solicitada.

O trabalho compara o código original com a versão revisada, considerando a análise estática, os caminhos de execução e os resultados dos testes.

## 2. Instruções de execução

### Requisitos

- Java JDK instalado;
- arquivos-fonte do projeto;
- terminal ou prompt de comando.

### Compilação

A partir da pasta raiz do projeto, compile a classe revisada e a classe de testes:

```bash
javac -d build revisado/EstoqueArquivo.java testes/TesteEstoque.java
```

### Execução

Entre na pasta de execução dos testes:

```bash
cd execucao-testes
```

Execute a classe de testes:

```bash
java -cp ../build revisado.TesteEstoque
```

Os arquivos `estoque.csv` e `movimentacao.txt` utilizados pelos testes devem estar na pasta de execução, conforme a configuração da classe de testes.

> Caso a estrutura de pastas do projeto seja diferente, ajuste os caminhos dos comandos acima.

## 3. Análise estática

A análise estática foi realizada sobre o código original, antes da execução dos testes. Foram observados aspectos como documentação, nomes de variáveis, tratamento de exceções, validação de entradas e estrutura de controle.

Os apontamentos e as correções identificadas estão registrados na planilha **PLANO_DE_TESTE.xlsx**, na seção referente à análise estática.

<img width="1705" height="680" alt="print 2 Planilha de teste" src="https://github.com/user-attachments/assets/9d4b4628-29eb-485e-85bb-a55b3af1ae8c" />

## 4. Grafos de fluxo de controle e convenções

Os grafos representam o fluxo de execução dos métodos `consultarQuantidade` e `registrarSaida`.

Foram utilizadas as seguintes convenções:

- **Nós:** representam blocos de instruções ou pontos de decisão;
- **Arestas:** representam as possíveis transições entre os nós;
- **Entrada e saída:** indicam o início e o término do método;
- **Decisões:** possuem ramificações para representar os resultados possíveis das condições;
- **Laços:** incluem a condição de continuação e a saída do laço;
- **Exceções:** são representadas por arestas direcionadas aos blocos `catch`;
- **`break` e `return`:** representam desvios ou encerramentos do fluxo normal.

### 4.1 Grafo do método `consultarQuantidade`
Foram registrados 2 prints para a visualização do grafo citado.

<img width="1118" height="502" alt="Fluxograma consultarQuantidade() imagem 1" src="https://github.com/user-attachments/assets/2067fde4-11aa-4211-8885-3724cd48cb3d" />

<img width="1132" height="505" alt="Fluxograma consultarQuantidade() imagem 2" src="https://github.com/user-attachments/assets/52f402dc-f60a-45e3-bbd3-aa8df54df807" />

### 4.2 Grafo do método `registrarSaida`
Foram registrados 3 prints para a visualização do grafo citado.

<img width="1193" height="541" alt="FLuxograma registrarSaida() imagem 1" src="https://github.com/user-attachments/assets/f65d8b27-841f-4e62-acc9-6722be8667b5" />

<img width="1187" height="536" alt="FLuxograma registrarSaida() imagem 2" src="https://github.com/user-attachments/assets/236b4e25-2721-4358-8cd2-6a0a2d39ea69" />

<img width="1126" height="535" alt="FLuxograma registrarSaida() imagem 3" src="https://github.com/user-attachments/assets/73630a3b-28f5-412f-927d-fa8b276ed331" />

## 5. Cálculo da complexidade ciclomática `V(G)`

A complexidade ciclomática foi calculada pela fórmula:

\[
V(G) = E - N + 2P
\]

Onde:

- `E` = quantidade de arestas;
- `N` = quantidade de nós;
- `P` = quantidade de componentes conectados. Neste trabalho, considera-se `P = 1` para cada método.

### 5.1 Método `consultarQuantidade`

| Elemento | Quantidade |
|---|---:|
| Arestas (`E`) | **11** |
| Nós (`N`) | **8** |
| Componentes (`P`) | 1 |
| Cálculo | **11 − 8 + 2 × 1** |
| `V(G)` | **5** |

### 5.2 Método `registrarSaida`

| Elemento | Quantidade |
|---|---:|
| Arestas (`E`) | **12** |
| Nós (`N`) | **10** |
| Componentes (`P`) | 1 |
| Cálculo | **12 − 10 + 2 × 1** |
| `V(G)` | **4** |

<img width="1832" height="322" alt="Calculo V(G)" src="https://github.com/user-attachments/assets/a815ee04-0962-4f81-90ef-1875ddca6b78" />

## 6. Caminhos básicos

Os caminhos básicos representam um conjunto de caminhos independentes que percorrem as principais estruturas de controle dos métodos. A quantidade de caminhos básicos deve corresponder ao valor de `V(G)` calculado para cada método.

### 6.1 Caminhos básicos de `consultarQuantidade`

| Caminho | Sequência de arestas | Descrição |
|---|---|---|
| CB1 | 1 - 2 - 8 | Arquivo vazio ou fim de leitura |
| CB2 | 1 - 2 - 3 - 4 - 5 - 6 | Produto encontrado na primeira linha do arquivo |
| CB3 | 1 - 2 - 3 - 7 - 8 | Produto não encontrado |
| CB4 | 1 - 2 - 9 - 11 | Exceção durante a leitura |
| CB5 | 1 - 10 - 11 | Exceção ao abrir o arquivo |

### 6.2 Caminhos básicos de `registrarSaida`

| Caminho | Sequência de arestas | Descrição |
|---|---|---|
| CB1 | 1 - 2 - 3 - 4 - 5 - 7 - 8 | Abertura e escrita realizadas com sucesso |
| CB2 | 1 - 11 - 12 | Quantidade solicitada maior que o estoque disponível |
| CB3 | 1 - 2 - 9 - 10 | Falha ao abrir o arquivo |
| CB4 | 1 - 2 - 3 - 4 - 6 - 10 | Falha durante a escrita da movimentação |

## 7. Matriz de casos de teste e resultados

Os testes foram executados sobre a versão revisada e original.

**Original**

| ID | Caso de teste | Resultado esperado | Resultado observado | Status |
|---|---|---|---|---|
| CT01 | Produto encontrado | Retornar a quantidade do produto | Conforme esperado | PASSOU |
| CT02 | Produto inexistente | Retornar `0` | Conforme esperado | PASSOU |
| CT03 | Estoque vazio | Retornar `0` | Conforme esperado | PASSOU |
| CT04 | Produto na segunda linha do arquivo | Retornar a quantidade correta | Conforme esperado | PASSOU |
| CT05 | Código nulo | Rejeitar a entrada inválida | Aceitou a entrada inválida | FALHOU |
| CT06 | Saída com quantidade válida e disponível | Registrar a saída e retornar `true` | Não registrou a saída | FALHOU |
| CT07 | Saída maior que o estoque disponível | Não registrar a saída e retornar `false` | Conforme esperado | PASSOU |
| CT08 | Saída com quantidade zero | Não registrar a saída e retornar `false` | Não teve retorno `false` | FALHOU |
| CT09 | Saída com quantidade negativa | Não registrar a saída e retornar `false` | Não teve retorno `false` | FALHOU |

**Revisado e corrigido**

| ID | Caso de teste | Resultado esperado | Resultado observado | Status |
|---|---|---|---|---|
| CT01 | Produto encontrado | Retornar a quantidade do produto | Conforme esperado | PASSOU |
| CT02 | Produto inexistente | Retornar `0` | Conforme esperado | PASSOU |
| CT03 | Estoque vazio | Retornar `0` | Conforme esperado | PASSOU |
| CT04 | Produto na segunda linha do arquivo | Retornar a quantidade correta | Conforme esperado | PASSOU |
| CT05 | Código nulo | Rejeitar a entrada inválida | Conforme esperado | PASSOU |
| CT06 | Saída com quantidade válida e disponível | Registrar a saída e retornar `true` | Conforme esperado | PASSOU |
| CT07 | Saída maior que o estoque disponível | Não registrar a saída e retornar `false` | Conforme esperado | PASSOU |
| CT08 | Saída com quantidade zero | Não registrar a saída e retornar `false` | Conforme esperado | PASSOU |
| CT09 | Saída com quantidade negativa | Não registrar a saída e retornar `false` | Conforme esperado | PASSOU |

**Resumo da execução:** 9 testes aprovados e 0 testes reprovados.

<img width="1917" height="1020" alt="print 1 evidencia e resultado do teste" src="https://github.com/user-attachments/assets/c5e9add6-6bb6-4736-bc2b-f24d7479b9c2" />

## 8. Correções implementadas e comparação antes/depois

A versão revisada recebeu correções relacionadas à validação de entradas, leitura do arquivo e gerenciamento dos recursos utilizados.

| Aspecto | Código original | Código revisado |
|---|---|---|
| Validação do código | Não validava código nulo antes da consulta | Lança IllegalArgumentException quando codigo é nulo |
| Leitura do arquivo | Não utilizava fechamento automático do leitor | Utiliza `try-with-resources` |
| Estrutura da linha CSV | Acessava as colunas sem verificar a quantidade de campos | Verifica se a linha possui os campos necessários |
| Tratamento de `IOException` | Ignorava a exceção | Registra a falha no fluxo de erro |
| Validação da saída | Permitiria quantidade zero ou negativa, desde que não ultrapassasse o estoque | Exige quantidade maior que zero e não superior ao disponível |
| Gravação do arquivo | Não utilizava fechamento automático do gravador | Utiliza `try-with-resources` |

A condição utilizada para validar a saída na versão revisada é:

```java
if (quantidade <= disponivel && quantidade > 0) {
```

Essa condição impede a saída quando a quantidade solicitada é zero, negativa ou maior que a quantidade disponível, dessa forma impedindo erro de digitação do usuário.

<img width="817" height="647" alt="print do método registrarSaida() corrigido" src="https://github.com/user-attachments/assets/386abf65-6a9e-4742-aa93-df783debe35d" />

### Comparação dos testes

| Versão | Testes aprovados | Testes reprovados |
|---|---:|---:|
| Original | 5 | 4 |
| Revisada | 9 | 0 |

### Print do teste do código original

<img width="1917" height="1020" alt="print 1 evidencia e resultado do teste" src="https://github.com/user-attachments/assets/8f23c4e0-45d5-4e7f-b7ea-4edb75889344" />

### Print do teste do código revisado

<img width="1917" height="1020" alt="print 1 evidencia e resultado do teste" src="https://github.com/user-attachments/assets/ca3e39f2-141c-4b13-9105-e14c24be1040" />

## 9. Limitações

- Os testes cobrem os casos descritos na matriz, mas não representam todas as entradas possíveis.
- A execução depende da existência e do conteúdo dos arquivos utilizados nos testes.
- A análise de complexidade ciclomática considera os grafos construídos para os métodos avaliados e as convenções adotadas para representar decisões e exceções.
- Não foram incluídos testes adicionais para todas as possíveis falhas de leitura e gravação, nem para todos os formatos inválidos que podem aparecer no arquivo CSV.

## 10. Uso de IA (Inteligência Artificial) na atividade


## 10. Utilização de inteligência artificial

Foi utilizada uma ferramenta de inteligência artificial como apoio durante o desenvolvimento deste trabalho. A ferramenta auxiliou na organização do README, na compreensão dos conceitos de teste de caixa branca e complexidade ciclomática, na elaboração e revisão dos casos de teste.

As sugestões fornecidas foram analisadas e verificadas pelo executor da ativi, por meio da leitura do código, da conferência dos grafos e da execução dos testes. A ferramenta foi utilizada como apoio, não substituindo a análise, as decisões e a responsabilidade dos integrantes pelo conteúdo e pelos resultados apresentados.

## 11. Conclusão

A análise estática permitiu identificar pontos de melhoria no código original, enquanto os grafos de fluxo de controle auxiliaram na identificação dos caminhos de execução e no cálculo da complexidade ciclomática dos métodos avaliados.

A versão revisada implementou validações e melhorias no tratamento dos arquivos. Na execução mais recente, os nove casos de teste definidos foram aprovados, incluindo os casos de quantidade zero e negativa, que haviam falhado antes da correção, entretanto no código original apenas 5 testes obtiveram sucesso.


## 12. Referências

- **Planilha de análise estática e plano de testes:** `PLANO DE TESTE Ohata.xlsx`.
- **Código-fonte original:** classe `EstoqueArquivo`, pacote `original`.
- **Código-fonte revisado:** classe `EstoqueArquivo`, pacote `revisado`.
- **Material da disciplina:** UX/UI E Testes De Software .
