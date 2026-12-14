package carteirochines.modelo;

/**
 * Uma travessia de aresta na rota final.
 * "Repetido" indica que o trecho foi duplicado para fechar o circuito de Euler.
 */
public class Trecho {
    private final Aresta aresta;
    private final boolean repetido;

    public Trecho(Aresta aresta, boolean repetido) {
        this.aresta = aresta;
        this.repetido = repetido;
    }

    public Aresta getAresta() {
        return aresta;
    }

    public boolean isRepetido() {
        return repetido;
    }

    public int getPeso() {
        return aresta.getPeso();
    }

    public String getRua() {
        return aresta.getRua();
    }

    public int outro(int vertice) {
        return aresta.outro(vertice);
    }
}
