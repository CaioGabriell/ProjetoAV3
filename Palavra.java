public class Palavra {
    String texto;
    ListaEncadeada ocorrencias;

    public Palavra(String texto) {
        this.texto = texto;
        this.ocorrencias = new ListaEncadeada();
    }

    public void adicionarOcorrencia(int linha) {
        this.ocorrencias.adicionar(linha);
    }
}