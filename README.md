# Carteiro Chinês — Coleta de lixo no Centro de Nova Cruz/RN

Trabalho da disciplina **Estrutura de Dados Não Lineares**.

Aplicação em Java que resolve o **Problema do Carteiro Chinês** (Chinese Postman
Problem) para um grafo não direcionado: encontrar o percurso de **menor custo que
percorre todas as ruas pelo menos uma vez e retorna ao ponto de partida**.

O problema prático modelado é a **coleta de lixo no Centro de Nova Cruz/RN**, num
recorte real em volta da Praça Barão do Rio Branco (dados do OpenStreetMap).

## Estrutura do projeto

```
src/
  carteirochines/
    App.java                         -> ponto de entrada (monta e executa)
    modelo/
      Aresta.java                    -> uma rua (origem, destino, peso, nome)
      Grafo.java                     -> armazenamento do grafo
      ParEmparelhamento.java         -> par de vértices ímpares
      Trecho.java                    -> travessia da rota (marca repetição)
      Resultado.java                 -> dados do resultado
    io/
      LeitorGrafo.java               -> leitura e validação do arquivo
    algoritmo/
      CarteiroChines.java            -> orquestra as etapas do algoritmo
      AnalisadorGrafo.java           -> graus, ímpares e conectividade
      MenoresCaminhos.java           -> Floyd-Warshall e reconstrução de caminhos
      Emparelhamento.java            -> emparelhamento mínimo dos ímpares
      DuplicadorArestas.java         -> grafo aumentado com trechos repetidos
      CircuitoEuler.java             -> Hierholzer
    apresentacao/
      ImpressorResultado.java        -> formata e imprime a saída
      ResumoRuas.java                -> agrupa as travessias por rua
dados/
  centro-nova-cruz.txt   -> instância real (Centro de Nova Cruz/RN)
  bairro-exemplo.txt     -> instância didática 3x3 (4 vértices ímpares)
  euleriano-exemplo.txt  -> instância já euleriana (nenhum vértice ímpar)
```

## Como compilar

A partir da pasta raiz do projeto:

```bash
javac -encoding UTF-8 -d bin -sourcepath src src/carteirochines/App.java
```

## Como executar

```bash
java -cp bin carteirochines.App dados/centro-nova-cruz.txt
```

Também é possível rodar sem argumento (usa `dados/centro-nova-cruz.txt` por padrão):

```bash
java -cp bin carteirochines.App
```

Outras instâncias:

```bash
java -cp bin carteirochines.App dados/bairro-exemplo.txt
java -cp bin carteirochines.App dados/euleriano-exemplo.txt
```

## Formato do arquivo de entrada

```
# linhas iniciadas por '#' são comentários
DEPOSITO <vertice>
<origem> <destino> <peso>
```

- `DEPOSITO <vertice>`: esquina onde o caminhão começa e termina (garagem).
- `<origem> <destino> <peso>`: rua entre duas esquinas, com comprimento em metros.
- Os vértices são números inteiros (`1`, `2`, ...). A quantidade é inferida pelo maior id.
- O comentário imediatamente acima de uma aresta vira o **nome da rua** exibido na rota.

Exemplo mínimo:

```
DEPOSITO 1

# Rua A
1 2 100
2 3 100

# Rua B
3 1 100
```

## Funcionamento do algoritmo

1. **Conectividade**: verifica se todas as arestas estão na mesma componente.
2. **Graus**: identifica os vértices de grau ímpar.
3. **Menores caminhos**: Floyd-Warshall entre todos os pares de vértices.
4. **Emparelhamento mínimo**: pareia os vértices ímpares com custo mínimo
   (força bruta com memoização; suficiente para as instâncias do trabalho).
5. **Duplicação**: duplica as arestas dos menores caminhos escolhidos.
6. **Circuito de Euler**: Hierholzer no grafo aumentado, partindo do depósito.
7. **Resultado**: percurso completo, custo total e trechos repetidos.

Se o grafo já for euleriano (nenhum vértice ímpar), as etapas 4 e 5 são puladas.

## O que a saída mostra

- **Análise do grafo**: conexidade, soma dos trechos e vértices ímpares.
- **Emparelhamento mínimo**: quais ímpares foram pareados e o custo da duplicação.
- **Percurso ótimo**: cada travessia, com a rua e o comprimento. Trechos que são
  duplicações aparecem com a marca **`[REPETIDO]`**.
- **Resumo por rua**: quantas vezes cada rua foi percorrida e quantas dessas
  passagens foram repetições.
- **Totais**: quantidade de trechos, custo total e confirmação de retorno ao depósito.

## Resultados esperados

| Instância | Trechos | Custo base | Duplicação | Custo total |
|-----------|---------|------------|------------|-------------|
| `centro-nova-cruz.txt` | 18 | 1061 m | 370 m | **1431 m** |
| `bairro-exemplo.txt` | 12 | 1175 m | 360 m | **1535 m** |
| `euleriano-exemplo.txt` | 6 | 600 m | 0 m | **600 m** |

## Limitações do modelo

- O grafo é **não direcionado** (mão única não é considerada).
- A instância do Centro é um **recorte simplificado** da malha real: esquinas a
  menos de 25 m foram unidas e arestas paralelas foram removidas.
- O emparelhamento por força bruta é adequado para poucos vértices ímpares
  (limite de 20 nesta implementação).

## Fonte dos dados

Mapa do Centro de Nova Cruz/RN obtido do **OpenStreetMap** (licença ODbL).
