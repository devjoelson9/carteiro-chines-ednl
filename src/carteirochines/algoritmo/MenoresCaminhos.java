package carteirochines.algoritmo;

import carteirochines.modelo.Aresta;
import carteirochines.modelo.Grafo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Calcula os menores caminhos entre todos os pares de vertices (Floyd-Warshall)
 * e permite reconstruir o caminho entre dois vertices.
 */
public class MenoresCaminhos {

    private static final long INF = Long.MAX_VALUE / 4;

    private final int numeroVertices;
    private final long[][] distancias;
    private final int[][] proximo;

    public MenoresCaminhos(Grafo grafo) {
        this.numeroVertices = grafo.getNumeroVertices();
        this.distancias = new long[numeroVertices + 1][numeroVertices + 1];
        this.proximo = new int[numeroVertices + 1][numeroVertices + 1];
        calcular(grafo.getArestas());
    }

    private void calcular(List<Aresta> arestas) {
        for (int i = 0; i <= numeroVertices; i++) {
            Arrays.fill(distancias[i], INF);
            Arrays.fill(proximo[i], -1);
            distancias[i][i] = 0;
            proximo[i][i] = i;
        }

        for (Aresta aresta : arestas) {
            int u = aresta.getOrigem();
            int v = aresta.getDestino();
            int w = aresta.getPeso();
            if (w < distancias[u][v]) {
                distancias[u][v] = w;
                distancias[v][u] = w;
                proximo[u][v] = v;
                proximo[v][u] = u;
            }
        }

        for (int k = 1; k <= numeroVertices; k++) {
            for (int i = 1; i <= numeroVertices; i++) {
                if (distancias[i][k] >= INF) {
                    continue;
                }
                for (int j = 1; j <= numeroVertices; j++) {
                    if (distancias[k][j] >= INF) {
                        continue;
                    }
                    long alternativa = distancias[i][k] + distancias[k][j];
                    if (alternativa < distancias[i][j]) {
                        distancias[i][j] = alternativa;
                        proximo[i][j] = proximo[i][k];
                    }
                }
            }
        }
    }

    public long distancia(int origem, int destino) {
        return distancias[origem][destino];
    }

    /** Devolve a sequencia de vertices do menor caminho, ou lista vazia se nao houver. */
    public List<Integer> caminho(int origem, int destino) {
        if (origem == destino) {
            return Collections.singletonList(origem);
        }
        if (proximo[origem][destino] < 0) {
            return Collections.emptyList();
        }

        List<Integer> vertices = new ArrayList<>();
        int atual = origem;
        vertices.add(atual);

        int seguranca = 0;
        while (atual != destino) {
            atual = proximo[atual][destino];
            if (atual < 0 || ++seguranca > numeroVertices) {
                return Collections.emptyList();
            }
            vertices.add(atual);
        }
        return vertices;
    }
}
