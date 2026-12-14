package carteirochines.io;

import carteirochines.modelo.Aresta;
import carteirochines.modelo.Grafo;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Le um grafo de um arquivo de texto.
 *
 * Formato:
 *   - Linhas iniciadas por '#' sao comentarios.
 *   - "DEPOSITO <vertice>" define o vertice de partida/chegada.
 *   - "<origem> <destino> <peso>" define uma aresta (peso em metros).
 *
 * O comentario imediatamente anterior a uma aresta vira o nome da rua.
 */
public class LeitorGrafo {

    public static Grafo ler(String caminho) throws IOException {
        Path arquivo = Paths.get(caminho);
        if (!Files.exists(arquivo)) {
            throw new IOException("Arquivo nao encontrado: " + caminho);
        }

        List<String> linhas = Files.readAllLines(arquivo, StandardCharsets.UTF_8);
        return interpretar(linhas);
    }

    private static Grafo interpretar(List<String> linhas) throws IOException {
        List<Aresta> arestas = new ArrayList<>();
        int maiorVertice = 0;
        int deposito = -1;
        String ruaAtual = null;

        int numeroLinha = 0;
        for (String linha : linhas) {
            numeroLinha++;
            String texto = linha.trim();
            if (texto.isEmpty()) {
                continue;
            }

            if (texto.startsWith("#")) {
                String comentario = texto.substring(1).trim();
                // Ignora linhas decorativas (apenas '=' ou '-') e comentarios vazios.
                if (!comentario.isEmpty() && !comentario.matches("[=\\-\\s]+")) {
                    ruaAtual = comentario;
                }
                continue;
            }

            String[] partes = texto.split("\\s+");
            if (partes[0].equalsIgnoreCase("DEPOSITO")
                    || partes[0].equalsIgnoreCase("DEP\u00d3SITO")) {
                if (partes.length < 2) {
                    throw new IOException("Linha " + numeroLinha + ": DEPOSITO sem vertice.");
                }
                deposito = inteiro(partes[1], numeroLinha);
                maiorVertice = Math.max(maiorVertice, deposito);
                continue;
            }

            if (partes.length < 3) {
                throw new IOException("Linha " + numeroLinha + ": esperado 'origem destino peso'.");
            }

            int origem = inteiro(partes[0], numeroLinha);
            int destino = inteiro(partes[1], numeroLinha);
            int peso = inteiro(partes[2], numeroLinha);
            validarAresta(origem, destino, peso, numeroLinha);

            maiorVertice = Math.max(maiorVertice, Math.max(origem, destino));
            arestas.add(new Aresta(origem, destino, peso,
                    ruaAtual != null ? ruaAtual : "rua sem nome"));
        }

        if (arestas.isEmpty()) {
            throw new IOException("Nenhuma aresta encontrada no arquivo.");
        }
        if (deposito == -1) {
            throw new IOException("DEPOSITO nao informado no arquivo.");
        }

        Grafo grafo = new Grafo(maiorVertice);
        for (Aresta aresta : arestas) {
            grafo.adicionarAresta(aresta);
        }
        grafo.setDeposito(deposito);
        return grafo;
    }

    private static void validarAresta(int origem, int destino, int peso, int numeroLinha)
            throws IOException {
        if (origem <= 0 || destino <= 0) {
            throw new IOException("Linha " + numeroLinha + ": vertices devem ser >= 1.");
        }
        if (origem == destino) {
            throw new IOException("Linha " + numeroLinha + ": lacos nao sao suportados.");
        }
        if (peso <= 0) {
            throw new IOException("Linha " + numeroLinha + ": o peso deve ser positivo.");
        }
    }

    private static int inteiro(String valor, int numeroLinha) throws IOException {
        try {
            return Integer.parseInt(valor);
        } catch (NumberFormatException e) {
            throw new IOException("Linha " + numeroLinha + ": valor inteiro invalido ('" + valor + "').");
        }
    }
}
