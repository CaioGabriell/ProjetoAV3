public class ListaEncadeada {
    NoLista inicio;
    NoLista fim;

    public void adicionar(int linha) {
        if (fim != null && fim.linha == linha) {
            return;
        }
        NoLista novo = new NoLista(linha);
        if (inicio == null) {
            inicio = novo;
            fim = novo;
        } else {
            fim.proximo = novo;
            fim = novo;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        NoLista atual = inicio;
        while (atual != null) {
            sb.append(atual.linha).append(" ");
            atual = atual.proximo;
        }
        return sb.toString().trim();
    }
}