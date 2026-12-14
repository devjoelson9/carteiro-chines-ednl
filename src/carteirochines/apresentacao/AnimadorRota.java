package carteirochines.apresentacao;

import carteirochines.modelo.Grafo;
import carteirochines.modelo.Resultado;
import carteirochines.modelo.Trecho;

import java.util.List;

/**
 * Anima no console o caminhao percorrendo a rota calculada.
 * A animacao e apenas visual: nao altera o resultado do algoritmo.
 */
public class AnimadorRota {

    private static final int LARGURA_BARRA = 30;
    private static final int PASSOS = 18;
    private static final int LARGURA_RUA = 20;

    private final long velocidadeMs;

    public AnimadorRota(long velocidadeMs) {
        this.velocidadeMs = Math.max(0, velocidadeMs);
    }

    public void animar(Grafo grafo, Resultado resultado) {
        List<Trecho> rota = resultado.getRotaTrechos();
        imprimirCabecalho(grafo, resultado);

        int atual = grafo.getDeposito();
        int indice = 0;
        for (Trecho trecho : rota) {
            int proximo = trecho.outro(atual);
            indice++;
            animarTrecho(indice, rota.size(), trecho, atual, proximo);
            atual = proximo;
        }

        System.out.println();
        System.out.println("Rota concluida: " + rota.size() + " trechos, "
                + resultado.getCustoTotal() + " m. Retorno ao deposito " + grafo.getDeposito() + ".");
        System.out.println();
    }

    private void imprimirCabecalho(Grafo grafo, Resultado resultado) {
        System.out.println("============================================================");
        System.out.println(" ANIMACAO DA ROTA - Caminhao de coleta");
        System.out.println("============================================================");
        System.out.println("Deposito " + grafo.getDeposito()
                + " | " + resultado.getRotaTrechos().size() + " trechos"
                + " | " + resultado.getCustoTotal() + " m no total");
        System.out.println("O simbolo '>' e o caminhao. '*' marca trecho repetido.");
        System.out.println("Ajuste a velocidade com --velocidade=<ms> (0 = instantaneo).");
        System.out.println();
    }

    private void animarTrecho(int indice, int total, Trecho trecho, int origem, int destino) {
        String rua = abreviar(trecho.getRua(), LARGURA_RUA);
        String marca = trecho.isRepetido() ? " *" : "  ";

        if (velocidadeMs == 0) {
            System.out.println(linha(indice, total, rua, origem, destino,
                    trecho.getPeso(), LARGURA_BARRA, marca));
            return;
        }

        long pausa = Math.max(1, velocidadeMs / PASSOS);
        for (int passo = 1; passo <= PASSOS; passo++) {
            int preenchido = Math.max(1, (LARGURA_BARRA * passo) / PASSOS);
            System.out.print("\r" + linha(indice, total, rua, origem, destino,
                    trecho.getPeso(), preenchido, marca));
            System.out.flush();
            if (passo < PASSOS) {
                dormir(pausa);
            }
        }
        System.out.println();
    }

    private String linha(int indice, int total, String rua, int origem, int destino,
                         int peso, int preenchido, String marca) {
        StringBuilder barra = new StringBuilder(LARGURA_BARRA);
        for (int i = 0; i < LARGURA_BARRA; i++) {
            if (i < preenchido - 1) {
                barra.append('#');
            } else if (i == preenchido - 1) {
                barra.append('>');
            } else {
                barra.append('-');
            }
        }

        return String.format("[%s] %02d/%02d %-20s %2d->%2d %4d m%s",
                barra, indice, total, rua, origem, destino, peso, marca);
    }

    private String abreviar(String texto, int limite) {
        if (texto.length() <= limite) {
            return texto;
        }
        return texto.substring(0, limite - 1) + ".";
    }

    private void dormir(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
