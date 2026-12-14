package carteirochines.modelo;

import java.util.ArrayList;
import java.util.List;

/**
 * Grafo nao direcionado representado por lista de arestas.
 * Apenas armazena a estrutura; as analises ficam em outras classes.
 */
public class Grafo {
    private final int numeroVertices;
    private final List<Aresta> arestas;
    private int deposito;

    public Grafo(int numeroVertices) {
        this.numeroVertices = numeroVertices;
        this.arestas = new ArrayList<>();
        this.deposito = -1;
    }

    public void adicionarAresta(Aresta aresta) {
        arestas.add(aresta);
    }

    public int getNumeroVertices() {
        return numeroVertices;
    }

    public List<Aresta> getArestas() {
        return arestas;
    }

    public int getDeposito() {
        return deposito;
    }

    public void setDeposito(int deposito) {
        this.deposito = deposito;
    }

    /** Vertices que possuem pelo menos uma aresta. */
    public List<Integer> getVerticesComAresta() {
        boolean[] temAresta = new boolean[numeroVertices + 1];
        for (Aresta a : arestas) {
            temAresta[a.getOrigem()] = true;
            temAresta[a.getDestino()] = true;
        }

        List<Integer> vertices = new ArrayList<>();
        for (int v = 1; v <= numeroVertices; v++) {
            if (temAresta[v]) {
                vertices.add(v);
            }
        }
        return vertices;
    }
}
