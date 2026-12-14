package carteirochines.algoritmo;

import carteirochines.modelo.Aresta;
import carteirochines.modelo.Grafo;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/** Analises estruturais basicas do grafo: graus, vertices impares e conectividade. */
public class AnalisadorGrafo {

    public int[] calcularGraus(Grafo grafo) {
        int[] grau = new int[grafo.getNumeroVertices() + 1];
        for (Aresta aresta : grafo.getArestas()) {
            if (aresta.getOrigem() == aresta.getDestino()) {
                grau[aresta.getOrigem()] += 2;
            } else {
                grau[aresta.getOrigem()]++;
                grau[aresta.getDestino()]++;
            }
        }
        return grau;
    }

    public List<Integer> verticesImpares(Grafo grafo) {
        int[] grau = calcularGraus(grafo);
        List<Integer> impares = new ArrayList<>();
        for (int v = 1; v <= grafo.getNumeroVertices(); v++) {
            if (grau[v] % 2 == 1) {
                impares.add(v);
            }
        }
        return impares;
    }

    /** Verifica, por busca em largura, se todas as arestas estao numa mesma componente. */
    public boolean isConexo(Grafo grafo) {
        List<Integer> ativos = grafo.getVerticesComAresta();
        if (ativos.isEmpty()) {
            return true;
        }

        List<List<Integer>> adjacencia = new ArrayList<>();
        for (int i = 0; i <= grafo.getNumeroVertices(); i++) {
            adjacencia.add(new ArrayList<>());
        }
        for (Aresta aresta : grafo.getArestas()) {
            adjacencia.get(aresta.getOrigem()).add(aresta.getDestino());
            adjacencia.get(aresta.getDestino()).add(aresta.getOrigem());
        }

        boolean[] visitado = new boolean[grafo.getNumeroVertices() + 1];
        ArrayDeque<Integer> fila = new ArrayDeque<>();
        int inicio = ativos.get(0);
        fila.add(inicio);
        visitado[inicio] = true;

        while (!fila.isEmpty()) {
            int v = fila.poll();
            for (int vizinho : adjacencia.get(v)) {
                if (!visitado[vizinho]) {
                    visitado[vizinho] = true;
                    fila.add(vizinho);
                }
            }
        }

        for (int v : ativos) {
            if (!visitado[v]) {
                return false;
            }
        }
        return true;
    }
}
