# Carteiro Chinês — Centro de Nova Cruz/RN

Trabalho da disciplina **Estrutura de Dados Não Lineares**.

Aplicação em Java que resolve o **Problema do Carteiro Chinês** para a coleta de
lixo no Centro de Nova Cruz/RN: encontrar o percurso de menor custo que percorre
todas as ruas pelo menos uma vez e retorna ao depósito.

## Estrutura de arquivos

```
src/carteirochines/
  App.java                     ponto de entrada
  modelo/
    Aresta.java                rua (origem, destino, peso, nome)
    Grafo.java                 grafo não direcionado
    ParEmparelhamento.java     par de vértices ímpares
    Trecho.java                travessia da rota
    Resultado.java             resultado da execução
  io/
    LeitorGrafo.java           leitura e validação do arquivo
  algoritmo/
    CarteiroChines.java        orquestra as etapas
    AnalisadorGrafo.java       graus, ímpares e conectividade
    MenoresCaminhos.java       Floyd-Warshall
    Emparelhamento.java        emparelhamento mínimo dos ímpares
    DuplicadorArestas.java     grafo aumentado com repetições
    CircuitoEuler.java         Hierholzer
  apresentacao/
    ImpressorResultado.java    saída no console
    ResumoRuas.java            resumo por rua
    AnimadorRota.java          animação opcional da rota

dados/
  centro-nova-cruz.txt         instância real do Centro
  bairro-exemplo.txt           instância didática 3x3
  euleriano-exemplo.txt        instância já euleriana
```

## Como rodar

Requisito: **Java 8+**.

Compilar (na raiz do projeto):

```bash
javac -encoding UTF-8 -d bin -sourcepath src src/carteirochines/App.java
```

Executar (sem argumento usa `dados/centro-nova-cruz.txt`):

```bash
java -cp bin carteirochines.App
```

Com animação da rota (o terminal pergunta se deseja assistir; `--animado` força):

```bash
java -cp bin carteirochines.App --animado
java -cp bin carteirochines.App --animado --velocidade=150
```

`--velocidade` é a duração de cada trecho em milissegundos (`0` = instantâneo).
Use `--sem-animacao` para ir direto aos resultados e `--ajuda` para ver as opções.

Outras instâncias:

```bash
java -cp bin carteirochines.App dados/bairro-exemplo.txt
java -cp bin carteirochines.App dados/euleriano-exemplo.txt
```
