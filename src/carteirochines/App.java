package carteirochines;

import carteirochines.algoritmo.CarteiroChines;
import carteirochines.apresentacao.AnimadorRota;
import carteirochines.apresentacao.ImpressorResultado;
import carteirochines.io.LeitorGrafo;
import carteirochines.modelo.Grafo;
import carteirochines.modelo.Resultado;

import java.io.Console;
import java.io.IOException;

/** Ponto de entrada da aplicacao. */
public class App {

    private static final String ARQUIVO_PADRAO = "dados/centro-nova-cruz.txt";
    private static final long VELOCIDADE_PADRAO = 350;

    public static void main(String[] args) {
        Opcoes opcoes = Opcoes.interpretar(args);

        if (opcoes.ajuda) {
            imprimirAjuda();
            return;
        }
        if (opcoes.erro != null) {
            System.err.println("Erro: " + opcoes.erro);
            System.err.println("Use --ajuda para ver as opcoes.");
            return;
        }

        String caminho = opcoes.getCaminho();
        try {
            Grafo grafo = LeitorGrafo.ler(caminho);
            Resultado resultado = new CarteiroChines().resolver(grafo);

            if (deveAnimar(opcoes)) {
                new AnimadorRota(opcoes.velocidade).animar(grafo, resultado);
            }

            new ImpressorResultado().imprimir(caminho, grafo, resultado);
        } catch (IOException e) {
            System.err.println("Erro ao ler o arquivo: " + e.getMessage());
            System.err.println("Uso: java carteirochines.App [arquivo] [--animado]");
        } catch (IllegalStateException e) {
            System.err.println("Nao foi possivel resolver: " + e.getMessage());
        }
    }

    /** Decide se a animacao sera exibida: opcao explicita ou pergunta no terminal. */
    private static boolean deveAnimar(Opcoes opcoes) {
        if (opcoes.animar != null) {
            return opcoes.animar;
        }

        Console console = System.console();
        if (console == null) {
            return false;
        }

        String resposta = console.readLine("%nDeseja assistir a animacao da rota? [s/N] ");
        if (resposta == null) {
            return false;
        }
        String texto = resposta.trim();
        return texto.equalsIgnoreCase("s") || texto.equalsIgnoreCase("sim");
    }

    private static void imprimirAjuda() {
        System.out.println("Uso: java -cp bin carteirochines.App [arquivo] [opcoes]");
        System.out.println();
        System.out.println("Opcoes:");
        System.out.println("  --animado, -a        anima a rota antes de imprimir o resultado");
        System.out.println("  --sem-animacao, -s   nao anima (padrao em saida nao interativa)");
        System.out.println("  --velocidade=<ms>    duracao de cada trecho na animacao (padrao: "
                + VELOCIDADE_PADRAO + ")");
        System.out.println("  --ajuda, -h          mostra esta ajuda");
        System.out.println();
        System.out.println("Sem opcao de animacao, o terminal pergunta se deseja assistir.");
        System.out.println();
        System.out.println("Exemplos:");
        System.out.println("  java -cp bin carteirochines.App");
        System.out.println("  java -cp bin carteirochines.App --animado");
        System.out.println("  java -cp bin carteirochines.App dados/bairro-exemplo.txt --animado --velocidade=150");
    }

    /** Opcoes de linha de comando. */
    private static final class Opcoes {
        private String caminho;
        private Boolean animar;
        private long velocidade;
        private boolean ajuda;
        private String erro;

        private Opcoes() {
            this.velocidade = VELOCIDADE_PADRAO;
        }

        private static Opcoes interpretar(String[] args) {
            Opcoes opcoes = new Opcoes();

            for (String arg : args) {
                if (arg.equals("--animado") || arg.equals("-a")) {
                    opcoes.animar = Boolean.TRUE;
                } else if (arg.equals("--sem-animacao") || arg.equals("-s")) {
                    opcoes.animar = Boolean.FALSE;
                } else if (arg.equals("--ajuda") || arg.equals("-h") || arg.equals("--help")) {
                    opcoes.ajuda = true;
                } else if (arg.startsWith("--velocidade=")) {
                    opcoes.velocidade = opcoes.lerVelocidade(arg.substring("--velocidade=".length()));
                } else if (arg.equals("--velocidade")) {
                    opcoes.erro = "Use --velocidade=<ms> (ex.: --velocidade=200).";
                } else if (arg.startsWith("-")) {
                    opcoes.erro = "Opcao desconhecida: " + arg;
                } else if (opcoes.caminho == null) {
                    opcoes.caminho = arg;
                } else {
                    opcoes.erro = "Informe apenas um arquivo de entrada.";
                }
            }

            return opcoes;
        }

        private long lerVelocidade(String valor) {
            try {
                long ms = Long.parseLong(valor);
                if (ms < 0) {
                    this.erro = "A velocidade nao pode ser negativa.";
                    return VELOCIDADE_PADRAO;
                }
                return ms;
            } catch (NumberFormatException e) {
                this.erro = "Velocidade invalida: '" + valor + "'.";
                return VELOCIDADE_PADRAO;
            }
        }

        private String getCaminho() {
            return caminho != null ? caminho : ARQUIVO_PADRAO;
        }
    }
}
