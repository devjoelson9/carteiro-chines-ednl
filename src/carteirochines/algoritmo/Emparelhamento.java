package carteirochines.algoritmo;

import carteirochines.modelo.ParEmparelhamento;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Emparelhamento perfeito de custo minimo entre os vertices impares.
 * Usa forca bruta com memoizacao (via bitmask), adequada para poucos vertices.
 */
public class Emparelhamento {

    private static final int MAX_VERTICES = 20;

    private final List<Integer> vertices;
    private final MenoresCaminhos caminhos;
    private long custoTotal;

    public Emparelhamento(List<Integer> vertices, MenoresCaminhos caminhos) {
        this.vertices = vertices;
        this.caminhos = caminhos;
        this.custoTotal = 0;
    }

    public List<ParEmparelhamento> resolver() {
        int quantidade = vertices.size();
        if (quantidade == 0) {
            custoTotal = 0;
            return new ArrayList<>();
        }
        if (quantidade > MAX_VERTICES) {
            throw new IllegalStateException("Ha " + quantidade
                    + " vertices impares. O limite desta implementacao e " + MAX_VERTICES + ".");
        }

        int mascaraCheia = (1 << quantidade) - 1;
        long[] memo = new long[1 << quantidade];
        int[] escolha = new int[1 << quantidade];
        Arrays.fill(memo, -1);
        Arrays.fill(escolha, -1);

        custoTotal = melhorEmparelhamento(0, mascaraCheia, memo, escolha);
        return reconstruir(mascaraCheia, escolha);
    }

    public long getCustoTotal() {
        return custoTotal;
    }

    private long melhorEmparelhamento(int mascara, int mascaraCheia, long[] memo, int[] escolha) {
        if (mascara == mascaraCheia) {
            return 0;
        }
        if (memo[mascara] != -1) {
            return memo[mascara];
        }

        int i = primeiroLivre(mascara);
        long melhor = Long.MAX_VALUE / 4;
        int melhorPar = -1;

        for (int j = i + 1; j < vertices.size(); j++) {
            if ((mascara & (1 << j)) != 0) {
                continue;
            }

            long custo = caminhos.distancia(vertices.get(i), vertices.get(j));
            if (custo >= Long.MAX_VALUE / 4) {
                continue;
            }

            long resto = melhorEmparelhamento(mascara | (1 << i) | (1 << j),
                    mascaraCheia, memo, escolha);
            if (custo + resto < melhor) {
                melhor = custo + resto;
                melhorPar = j;
            }
        }

        memo[mascara] = melhor;
        escolha[mascara] = melhorPar;
        return melhor;
    }

    private List<ParEmparelhamento> reconstruir(int mascaraCheia, int[] escolha) {
        List<ParEmparelhamento> pares = new ArrayList<>();
        int mascara = 0;

        while (mascara != mascaraCheia) {
            int i = primeiroLivre(mascara);
            int j = escolha[mascara];
            if (j < 0) {
                throw new IllegalStateException("Falha ao reconstruir o emparelhamento.");
            }

            int a = vertices.get(i);
            int b = vertices.get(j);
            pares.add(new ParEmparelhamento(a, b, caminhos.distancia(a, b)));
            mascara |= (1 << i) | (1 << j);
        }
        return pares;
    }

    private int primeiroLivre(int mascara) {
        for (int i = 0; i < vertices.size(); i++) {
            if ((mascara & (1 << i)) == 0) {
                return i;
            }
        }
        return -1;
    }
}
