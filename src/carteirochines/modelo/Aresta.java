package carteirochines.modelo;

public class Aresta {
    private final int origem;
    private final int destino;
    private final int peso;
    private final String rua;

    public Aresta(int origem, int destino, int peso, String rua) {
        this.origem = origem;
        this.destino = destino;
        this.peso = peso;
        this.rua = rua;
    }

    public int getOrigem() {
        return origem;
    }

    public int getDestino() {
        return destino;
    }

    public int getPeso() {
        return peso;
    }

    public String getRua() {
        return rua;
    }

    /** Retorna o outro extremo da aresta em relacao ao vertice informado. */
    public int outro(int vertice) {
        if (vertice == origem) {
            return destino;
        }
        if (vertice == destino) {
            return origem;
        }
        throw new IllegalArgumentException(
                "Vertice " + vertice + " nao pertence a aresta " + origem + "-" + destino);
    }

    @Override
    public String toString() {
        return origem + "-" + destino + " (" + peso + " m)";
    }
}
