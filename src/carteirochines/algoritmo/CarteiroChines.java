package carteirochines.algoritmo;

import carteirochines.modelo.Aresta;
import carteirochines.modelo.Grafo;
import carteirochines.modelo.ParEmparelhamento;
import carteirochines.modelo.Resultado;
import carteirochines.modelo.Trecho;

import java.util.ArrayList;
import java.util.List;

/**
 * Orquestra as etapas do Problema do Carteiro Chines:
 * analise -> menores caminhos -> emparelhamento -> duplicacao -> circuito de Euler.
 */
public class CarteiroChines {

    public Resultado resolver(Grafo grafo) {
        AnalisadorGrafo analisador = new AnalisadorGrafo();

        if (!analisador.isConexo(grafo)) {
            throw new IllegalStateException(
                    "O grafo nao e conexo. Nao existe percurso que cubra todas as arestas.");
        }

        int deposito = grafo.getDeposito();
        if (deposito <= 0 || deposito > grafo.getNumeroVertices()
                || !grafo.getVerticesComAresta().contains(deposito)) {
            throw new IllegalStateException(
                    "O deposito " + deposito + " nao possui arestas. Escolha um vertice da rede.");
        }

        List<Integer> impares = analisador.verticesImpares(grafo);
        MenoresCaminhos caminhos = new MenoresCaminhos(grafo);

        List<ParEmparelhamento> pares = new ArrayList<>();
        long custoDuplicacao = 0;
        if (!impares.isEmpty()) {
            Emparelhamento emparelhamento = new Emparelhamento(impares, caminhos);
            pares = emparelhamento.resolver();
            custoDuplicacao = emparelhamento.getCustoTotal();
        }

        List<Trecho> aumentadas = new DuplicadorArestas(grafo, caminhos).duplicar(pares);
        List<Trecho> rota = new CircuitoEuler(aumentadas, grafo.getNumeroVertices(), deposito).resolver();

        int arestasDuplicadas = aumentadas.size() - grafo.getArestas().size();
        return montarResultado(grafo, impares, pares, custoDuplicacao, rota, arestasDuplicadas);
    }

    private Resultado montarResultado(Grafo grafo,
                                      List<Integer> impares,
                                      List<ParEmparelhamento> pares,
                                      long custoDuplicacao,
                                      List<Trecho> rota,
                                      int arestasDuplicadas) {
        List<Integer> rotaVertices = new ArrayList<>();
        rotaVertices.add(grafo.getDeposito());

        int atual = grafo.getDeposito();
        long custoTotal = 0;
        for (Trecho trecho : rota) {
            atual = trecho.outro(atual);
            custoTotal += trecho.getPeso();
            rotaVertices.add(atual);
        }

        if (atual != grafo.getDeposito()) {
            throw new IllegalStateException("O percurso nao terminou no deposito.");
        }

        return new Resultado(true, somarPesos(grafo.getArestas()), custoDuplicacao, custoTotal,
                impares, pares, rotaVertices, rota, arestasDuplicadas);
    }

    private long somarPesos(List<Aresta> arestas) {
        long total = 0;
        for (Aresta aresta : arestas) {
            total += aresta.getPeso();
        }
        return total;
    }
}
