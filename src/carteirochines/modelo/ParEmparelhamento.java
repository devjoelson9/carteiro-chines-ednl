package carteirochines.modelo;

/** Par de vertices impares escolhido no emparelhamento minimo. */
public class ParEmparelhamento {
    private final int origem;
    private final int destino;
    private final long distancia;

    public ParEmparelhamento(int origem, int destino, long distancia) {
        this.origem = origem;
        this.destino = destino;
        this.distancia = distancia;
    }

    public int getOrigem() {
        return origem;
    }

    public int getDestino() {
        return destino;
    }

    public long getDistancia() {
        return distancia;
    }
}
