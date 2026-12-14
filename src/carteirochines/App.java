package carteirochines;

import carteirochines.algoritmo.CarteiroChines;
import carteirochines.apresentacao.ImpressorResultado;
import carteirochines.io.LeitorGrafo;
import carteirochines.modelo.Grafo;
import carteirochines.modelo.Resultado;

import java.io.IOException;

/** Ponto de entrada da aplicacao. */
public class App {

    public static void main(String[] args) {
        String caminho = args.length > 0 ? args[0] : "dados/centro-nova-cruz.txt";

        try {
            Grafo grafo = LeitorGrafo.ler(caminho);
            Resultado resultado = new CarteiroChines().resolver(grafo);
            new ImpressorResultado().imprimir(caminho, grafo, resultado);
        } catch (IOException e) {
            System.err.println("Erro ao ler o arquivo: " + e.getMessage());
            System.err.println("Uso: java carteirochines.App <arquivo-de-entrada>");
        } catch (IllegalStateException e) {
            System.err.println("Nao foi possivel resolver: " + e.getMessage());
        }
    }
}
