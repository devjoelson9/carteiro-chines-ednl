package carteirochines.apresentacao;

import carteirochines.modelo.Grafo;
import carteirochines.modelo.ParEmparelhamento;
import carteirochines.modelo.Resultado;
import carteirochines.modelo.Trecho;

import java.util.List;

/** Formata e imprime o resultado da execucao no console. */
public class ImpressorResultado {

    public void imprimir(String caminho, Grafo grafo, Resultado resultado) {
        System.out.println("============================================================");
        System.out.println(" CARTEIRO CHINES - Percurso minimo de coleta");
        System.out.println("============================================================");
        System.out.println("Arquivo .........: " + caminho);
        System.out.println("Vertices ........: " + grafo.getNumeroVertices());
        System.out.println("Arestas .........: " + grafo.getArestas().size());
        System.out.println("Deposito ........: " + grafo.getDeposito());
        System.out.println();

        imprimirAnalise(resultado);
        imprimirEmparelhamento(resultado);
        imprimirRota(grafo, resultado);
        imprimirResumoRuas(resultado);
        imprimirTotais(grafo, resultado);
    }

    private void imprimirAnalise(Resultado resultado) {
        System.out.println("--- Analise do grafo ---");
        System.out.println("Grafo conexo ....: " + (resultado.isConexo() ? "sim" : "nao"));
        System.out.println("Soma dos trechos : " + resultado.getCustoBase() + " m");

        List<Integer> impares = resultado.getVerticesImpares();
        if (impares.isEmpty()) {
            System.out.println("Vertices impares : nenhum (grafo ja euleriano)");
        } else {
            System.out.println("Vertices impares : " + impares);
        }
        System.out.println();
    }

    private void imprimirEmparelhamento(Resultado resultado) {
        System.out.println("--- Emparelhamento minimo dos impares ---");
        if (resultado.getPares().isEmpty()) {
            System.out.println("Nao foi preciso duplicar trechos.");
        } else {
            for (ParEmparelhamento par : resultado.getPares()) {
                System.out.printf("  %2d <-> %2d  (%d m)%n",
                        par.getOrigem(), par.getDestino(), par.getDistancia());
            }
            System.out.println("Custo de duplicacao: " + resultado.getCustoDuplicacao() + " m");
        }
        System.out.println();
    }

    private void imprimirRota(Grafo grafo, Resultado resultado) {
        System.out.println("--- Percurso otimo ---");

        int atual = grafo.getDeposito();
        for (Trecho trecho : resultado.getRotaTrechos()) {
            int proximo = trecho.outro(atual);
            String marca = trecho.isRepetido() ? "  [REPETIDO]" : "";
            System.out.printf("  %2d --(%-40s %4d m)--> %2d%s%n",
                    atual, trecho.getRua(), trecho.getPeso(), proximo, marca);
            atual = proximo;
        }
        System.out.println();
    }

    private void imprimirResumoRuas(Resultado resultado) {
        System.out.println("--- Resumo por rua ---");
        List<ResumoRuas.Linha> linhas = new ResumoRuas().calcular(resultado.getRotaTrechos());

        System.out.printf("  %-40s %6s %10s%n", "Rua", "Vezes", "Repetidas");
        for (ResumoRuas.Linha linha : linhas) {
            System.out.printf("  %-40s %6d %10d%n",
                    linha.getRua(), linha.getVezes(), linha.getRepetidas());
        }
        System.out.println();
    }

    private void imprimirTotais(Grafo grafo, Resultado resultado) {
        System.out.println("Trechos percorridos: " + resultado.getRotaTrechos().size()
                + " (" + grafo.getArestas().size() + " originais + "
                + resultado.getArestasDuplicadas() + " repetidos)");
        System.out.println("CUSTO TOTAL .......: " + resultado.getCustoTotal() + " m");

        List<Integer> rota = resultado.getRotaVertices();
        boolean voltou = !rota.isEmpty()
                && rota.get(rota.size() - 1) == grafo.getDeposito();
        System.out.println("Retornou ao deposito? " + (voltou ? "sim" : "NAO"));
        System.out.println("============================================================");
    }
}
