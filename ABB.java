public class ABB {
    NoArvore raiz;

    public void inserir(String texto, int linha) {
        raiz = inserirRecursivo(raiz, texto, linha);
    }

    private NoArvore inserirRecursivo(NoArvore no, String texto, int linha) {
        if (no == null) {
            Palavra novaPalavra = new Palavra(texto);
            novaPalavra.adicionarOcorrencia(linha);
            return new NoArvore(novaPalavra);
        }

        int comparacao = texto.compareTo(no.palavra.texto);

        if (comparacao < 0) {
            no.esquerda = inserirRecursivo(no.esquerda, texto, linha);
        } else if (comparacao > 0) {
            no.direita = inserirRecursivo(no.direita, texto, linha);
        } else {
            no.palavra.adicionarOcorrencia(linha);
        }
        return no;
    }

    public Palavra buscar(String texto) {
        return buscarRecursivo(raiz, texto);
    }

    private Palavra buscarRecursivo(NoArvore no, String texto) {
        if (no == null) return null;
        int comparacao = texto.compareTo(no.palavra.texto);
        if (comparacao == 0) return no.palavra;
        if (comparacao < 0) return buscarRecursivo(no.esquerda, texto);
        return buscarRecursivo(no.direita, texto);
    }
}