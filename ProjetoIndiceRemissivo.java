import java.io.*;
import java.util.Arrays;

public class ProjetoIndiceRemissivo {

    public static void main(String[] args) {
        TabelaHash tabelaHash = new TabelaHash();

        String arquivoTexto = "texto.txt";
        String arquivoChaves = "palavras-chave.txt";
        String arquivoSaida = "indice_remissivo.txt";

        System.out.println("INICIANDO PROJETO");


        try (BufferedReader br = new BufferedReader(new FileReader(arquivoTexto))) {
            String linhaTexto;
            int numeroLinha = 1;


            while ((linhaTexto = br.readLine()) != null) {
                String[] palavras = linhaTexto.split("[^a-zA-ZáàâãéêíóôõúçÁÀÂÃÉÊÍÓÔÕÚÇ-]+");
                for (String p : palavras) {
                    if (!p.trim().isEmpty()) {
                        tabelaHash.inserir(p.trim(), numeroLinha);
                    }
                }
                numeroLinha++;
            }
        } catch (IOException e) {
            System.err.println("Erro ao ler texto.txt: " + e.getMessage());
            return;
        }


        try (BufferedReader brChaves = new BufferedReader(new FileReader(arquivoChaves));
             BufferedWriter bwSaida = new BufferedWriter(new FileWriter(arquivoSaida))) {




            StringBuilder conteudo = new StringBuilder();
            String linha;
            while ((linha = brChaves.readLine()) != null) {
                conteudo.append(linha).append(" ");
            }


            String[] vetorChaves = conteudo.toString().trim().split("[,\\s]+");

            // ORDENAÇÃO
            Arrays.sort(vetorChaves, String.CASE_INSENSITIVE_ORDER);


            for (String chave : vetorChaves) {
                if(!chave.trim().isEmpty()) {
                    Palavra resultado = tabelaHash.buscar(chave.trim());
                    if (resultado != null) {
                        bwSaida.write(resultado.texto + " " + resultado.ocorrencias.toString());
                        bwSaida.newLine();
                    }
                }
            }
            System.out.println("Arquivo gerado.");

        } catch (IOException e) {
            System.err.println("Erro na saída: " + e.getMessage());
        }
    }
}
