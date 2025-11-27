import java.text.Normalizer;

public class TabelaHash {
    private ABB[] tabela;

    public TabelaHash() {
        tabela = new ABB[26];
        for (int i = 0; i < 26; i++) {
            tabela[i] = new ABB();
        }
    }

    private String removerAcentos(String str) {
        return Normalizer.normalize(str, Normalizer.Form.NFD)
                .replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
    }

    private int funcaoHash(String palavra) {
        if (palavra == null || palavra.isEmpty()) return -1;
        String limpa = removerAcentos(palavra);
        char primeiraLetra = Character.toLowerCase(limpa.charAt(0));
        int indice = primeiraLetra - 'a';
        if (indice < 0 || indice > 25) return -1;
        return indice;
    }

    public void inserir(String texto, int linha) {
        if (texto.isEmpty()) return;
        String textoMinusculo = texto.toLowerCase();
        int indice = funcaoHash(textoMinusculo);
        if (indice != -1) {
            tabela[indice].inserir(textoMinusculo, linha);
        }
    }

    public Palavra buscar(String texto) {
        if (texto.isEmpty()) return null;
        String textoMinusculo = texto.toLowerCase();
        int indice = funcaoHash(textoMinusculo);
        if (indice != -1) {
            return tabela[indice].buscar(textoMinusculo);
        }
        return null;
    }
}