package carteirochines.modelo;

import java.util.List;

/** Resultado completo da execucao do algoritmo. */
public class Resultado {
    private final boolean conexo;
    private final long custoBase;
    private final long custoDuplicacao;
    private final long custoTotal;
    private final List<Integer> verticesImpares;
    private final List<ParEmparelhamento> pares;
    private final List<Integer> rotaVertices;
    private final List<Trecho> rotaTrechos;
    private final int arestasDuplicadas;

    public Resultado(boolean conexo,
                     long custoBase,
                     long custoDuplicacao,
                     long custoTotal,
                     List<Integer> verticesImpares,
                     List<ParEmparelhamento> pares,
                     List<Integer> rotaVertices,
                     List<Trecho> rotaTrechos,
                     int arestasDuplicadas) {
        this.conexo = conexo;
        this.custoBase = custoBase;
        this.custoDuplicacao = custoDuplicacao;
        this.custoTotal = custoTotal;
        this.verticesImpares = verticesImpares;
        this.pares = pares;
        this.rotaVertices = rotaVertices;
        this.rotaTrechos = rotaTrechos;
        this.arestasDuplicadas = arestasDuplicadas;
    }

    public boolean isConexo() {
        return conexo;
    }

    public long getCustoBase() {
        return custoBase;
    }

    public long getCustoDuplicacao() {
        return custoDuplicacao;
    }

    public long getCustoTotal() {
        return custoTotal;
    }

    public List<Integer> getVerticesImpares() {
        return verticesImpares;
    }

    public List<ParEmparelhamento> getPares() {
        return pares;
    }

    public List<Integer> getRotaVertices() {
        return rotaVertices;
    }

    public List<Trecho> getRotaTrechos() {
        return rotaTrechos;
    }

    public int getArestasDuplicadas() {
        return arestasDuplicadas;
    }
}
