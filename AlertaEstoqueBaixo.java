package br.ufal.loja.model.estoque;

import br.ufal.loja.model.dominio.Produto;
import java.util.ArrayList;
import java.util.List;

/** Observador concreto: acumula mensagens que a visão pode exibir depois. */
public class AlertaEstoqueBaixo implements EstoqueObserver {
    private final List<String> mensagens = new ArrayList<>();

    @Override
    public void estoqueBaixo(Produto produto) {
        mensagens.add("Estoque baixo: " + produto.getNome() + " (restam " + produto.getQuantidade()
                + ", mínimo " + produto.getEstoqueMinimo() + ")");
    }

    /** Entrega os alertas pendentes e zera a lista. */
    public List<String> retirarAlertas() {
        List<String> copia = List.copyOf(mensagens);
        mensagens.clear();
        return copia;
    }
}
