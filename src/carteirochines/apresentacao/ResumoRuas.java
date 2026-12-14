package carteirochines.apresentacao;

import carteirochines.modelo.Trecho;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/** Agrupa as travessias da rota por rua, para o resumo da apresentacao. */
public class ResumoRuas {

    /** Quantidade de vezes que uma rua foi percorrida e quantas foram repeticoes. */
    public static class Linha {
        private final String rua;
        private final int vezes;
        private final int repetidas;

        public Linha(String rua, int vezes, int repetidas) {
            this.rua = rua;
            this.vezes = vezes;
            this.repetidas = repetidas;
        }

        public String getRua() {
            return rua;
        }

        public int getVezes() {
            return vezes;
        }

        public int getRepetidas() {
            return repetidas;
        }
    }

    public List<Linha> calcular(List<Trecho> trechos) {
        Map<String, int[]> contagem = new TreeMap<>();

        for (Trecho trecho : trechos) {
            int[] valores = contagem.computeIfAbsent(trecho.getRua(), rua -> new int[2]);
            valores[0]++;
            if (trecho.isRepetido()) {
                valores[1]++;
            }
        }

        List<Linha> linhas = new ArrayList<>();
        for (Map.Entry<String, int[]> entrada : contagem.entrySet()) {
            linhas.add(new Linha(entrada.getKey(), entrada.getValue()[0], entrada.getValue()[1]));
        }
        return linhas;
    }
}
