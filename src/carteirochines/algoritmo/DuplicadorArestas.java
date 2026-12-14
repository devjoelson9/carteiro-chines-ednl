package carteirochines.algoritmo;

import carteirochines.modelo.Aresta;
import carteirochines.modelo.Grafo;
import carteirochines.modelo.ParEmparelhamento;
import carteirochines.modelo.Trecho;

import java.util.ArrayList;
import java.util.List;

/**
 * Constroi o grafo aumentado: mantem as arestas originais e acrescenta copias
 * das arestas que aparecem nos menores caminhos entre os vertices emparelhados.
 * Cada copia e marcada como "repetida" para a rota final.
 */
public class DuplicadorArestas {

    private final Grafo grafo;
    private final MenoresCaminhos caminhos;

    public DuplicadorArestas(Grafo grafo, MenoresCaminhos caminhos) {
        this.grafo = grafo;
        this.caminhos = caminhos;
    }

    public List<Trecho> duplicar(List<ParEmparelhamento> pares) {
        int[] copias = new int[grafo.getArestas().size()];

        for (ParEmparelhamento par : pares) {
            marcarCaminho(par.getOrigem(), par.getDestino(), copias);
        }

        List<Trecho> aumentadas = new ArrayList<>();
        for (int i = 0; i < copias.length; i++) {
            Aresta original = grafo.getArestas().get(i);
            aumentadas.add(new Trecho(original, false));
            for (int c = 0; c < copias[i]; c++) {
                aumentadas.add(new Trecho(original, true));
            }
        }
        return aumentadas;
    }

    private void marcarCaminho(int origem, int destino, int[] copias) {
        List<Integer> caminho = caminhos.caminho(origem, destino);
        if (caminho.isEmpty()) {
            throw new IllegalStateException(
                    "Nao existe caminho entre " + origem + " e " + destino + ".");
        }

        for (int i = 0; i + 1 < caminho.size(); i++) {
            int indice = encontrarAresta(caminho.get(i), caminho.get(i + 1));
            if (indice < 0) {
                throw new IllegalStateException("Aresta " + caminho.get(i) + "-"
                        + caminho.get(i + 1) + " nao encontrada no grafo.");
            }
            copias[indice]++;
        }
    }

    private int encontrarAresta(int u, int v) {
        int melhor = -1;
        int menorPeso = Integer.MAX_VALUE;
        List<Aresta> arestas = grafo.getArestas();

        for (int i = 0; i < arestas.size(); i++) {
            Aresta a = arestas.get(i);
            boolean liga = (a.getOrigem() == u && a.getDestino() == v)
                    || (a.getOrigem() == v && a.getDestino() == u);
            if (liga && a.getPeso() < menorPeso) {
                menorPeso = a.getPeso();
                melhor = i;
            }
        }
        return melhor;
    }
}
