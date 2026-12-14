package carteirochines.algoritmo;

import carteirochines.modelo.Trecho;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

/** Encontra um circuito de Euler pelo algoritmo de Hierholzer (iterativo). */
public class CircuitoEuler {

    private final List<Trecho> trechos;
    private final int numeroVertices;
    private final int inicio;

    public CircuitoEuler(List<Trecho> trechos, int numeroVertices, int inicio) {
        this.trechos = trechos;
        this.numeroVertices = numeroVertices;
        this.inicio = inicio;
    }

    public List<Trecho> resolver() {
        List<List<Integer>> adjacencia = new ArrayList<>();
        for (int i = 0; i <= numeroVertices; i++) {
            adjacencia.add(new ArrayList<>());
        }
        for (int i = 0; i < trechos.size(); i++) {
            Trecho t = trechos.get(i);
            adjacencia.get(t.getAresta().getOrigem()).add(i);
            adjacencia.get(t.getAresta().getDestino()).add(i);
        }

        boolean[] usado = new boolean[trechos.size()];
        int[] ponteiro = new int[numeroVertices + 1];

        Deque<Integer> pilhaVertices = new ArrayDeque<>();
        Deque<Integer> pilhaTrechos = new ArrayDeque<>();
        List<Integer> ordemReversa = new ArrayList<>();

        pilhaVertices.push(inicio);

        while (!pilhaVertices.isEmpty()) {
            int v = pilhaVertices.peek();
            List<Integer> lista = adjacencia.get(v);

            while (ponteiro[v] < lista.size() && usado[lista.get(ponteiro[v])]) {
                ponteiro[v]++;
            }

            if (ponteiro[v] < lista.size()) {
                int indice = lista.get(ponteiro[v]);
                usado[indice] = true;
                Trecho t = trechos.get(indice);
                pilhaVertices.push(t.outro(v));
                pilhaTrechos.push(indice);
            } else {
                pilhaVertices.pop();
                if (!pilhaTrechos.isEmpty()) {
                    ordemReversa.add(pilhaTrechos.pop());
                }
            }
        }

        Collections.reverse(ordemReversa);

        List<Trecho> rota = new ArrayList<>();
        for (int indice : ordemReversa) {
            rota.add(trechos.get(indice));
        }
        return rota;
    }
}
