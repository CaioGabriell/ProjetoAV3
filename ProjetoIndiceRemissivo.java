import java.io.*;

public class ProjetoIndiceRemissivo {

    public static void main(String[] args) {
        // Instancia a estrutura principal (Tabela Hash com Árvores dentro)
        TabelaHash tabelaHash = new TabelaHash();

        // Definição dos nomes dos arquivos (devem estar na raiz do projeto)
        String arquivoTexto = "texto.txt";
        String arquivoChaves = "palavras-chave.txt";
        String arquivoSaida = "indice_remissivo.txt";

        System.out.println("=== INICIANDO PROJETO ÍNDICE REMISSIVO ===");

        // -----------------------------------------------------------
        // PASSO 1: LER O TEXTO E PREENCHER AS ESTRUTURAS (HASH/ABB)
        // -----------------------------------------------------------
        try (BufferedReader br = new BufferedReader(new FileReader(arquivoTexto))) {
            String linhaTexto;
            int numeroLinha = 1;

            System.out.println("[1/3] Lendo texto e montando estruturas...");

            while ((linhaTexto = br.readLine()) != null) {
                // Regex ajustado para Português: aceita letras acentuadas e hífen como parte da palavra
                // Tudo que NÃO for letra ou hífen é considerado separador
                String[] palavras = linhaTexto.split("[^a-zA-ZáàâãéêíóôõúçÁÀÂÃÉÊÍÓÔÕÚÇ-]+");

                for (String p : palavras) {
                    if (!p.trim().isEmpty()) {
                        // Insere na Tabela Hash (que vai jogar para a Árvore correta)
                        tabelaHash.inserir(p.trim(), numeroLinha);
                    }
                }
                numeroLinha++;
            }
        } catch (IOException e) {
            System.err.println("ERRO: O arquivo '" + arquivoTexto + "' não foi encontrado.");
            System.err.println("Verifique se ele está na pasta raiz do projeto (fora da src).");
            return; // Encerra o programa se não achar o texto
        }

        // -----------------------------------------------------------
        // PASSO 2: LER PALAVRAS-CHAVE, ORDENAR E GERAR SAÍDA
        // -----------------------------------------------------------
        try (BufferedReader brChaves = new BufferedReader(new FileReader(arquivoChaves));
             BufferedWriter bwSaida = new BufferedWriter(new FileWriter(arquivoSaida))) {

            System.out.println("[2/3] Processando palavras-chave...");

            // 1. Ler todas as chaves do arquivo para uma única String gigante
            StringBuilder conteudoChaves = new StringBuilder();
            String linhaChave;
            while ((linhaChave = brChaves.readLine()) != null) {
                conteudoChaves.append(linhaChave).append(" ");
            }

            // 2. Criar um vetor (Array) com as palavras separadas
            String[] vetorChaves = conteudoChaves.toString().trim().split("[,\\s]+");

            // 3. ORDENAÇÃO MANUAL (Bubble Sort)
            // Necessário para garantir a saída alfabética (A-Z) sem usar bibliotecas proibidas.
            // O algoritmo empurra as palavras "maiores" para o final da fila.
            for (int i = 0; i < vetorChaves.length; i++) {
                for (int j = 0; j < vetorChaves.length - 1; j++) {
                    // Se a palavra atual for maior que a próxima (alfabeticamente)...
                    if (vetorChaves[j].compareToIgnoreCase(vetorChaves[j+1]) > 0) {
                        // ...troca elas de lugar
                        String temp = vetorChaves[j];
                        vetorChaves[j] = vetorChaves[j+1];
                        vetorChaves[j+1] = temp;
                    }
                }
            }

            // 4. Buscar cada chave (já ordenada) na estrutura e gravar no arquivo
            for (String chave : vetorChaves) {
                if(!chave.trim().isEmpty()) {
                    // Busca na estrutura de dados (Hash -> Árvore)
                    Palavra resultado = tabelaHash.buscar(chave.trim());

                    if (resultado != null) {
                        // Escreve no arquivo: "palavra 1 5 10"
                        bwSaida.write(resultado.texto + " " + resultado.ocorrencias.toString());
                        bwSaida.newLine(); // Pula linha
                    }
                }
            }
            System.out.println("[3/3] SUCESSO! O arquivo '" + arquivoSaida + "' foi criado.");

        } catch (IOException e) {
            System.err.println("ERRO ao manipular arquivo de chaves ou saída: " + e.getMessage());
        }
    }
}