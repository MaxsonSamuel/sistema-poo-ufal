package br.ufal.loja.model.estoque;

import br.ufal.loja.model.dominio.Produto;
import br.ufal.loja.model.excecao.LojaException;
import java.util.ArrayList;
import java.util.List;

/** Padrão Observer (Subject): movimenta o estoque e avisa os observadores quando fica baixo. */
public class ControleEstoque {
    private final List<EstoqueObserver> observadores = new ArrayList<>();

    public void registrar(EstoqueObserver observador) {
        observadores.add(observador);
    }

    public void baixar(Produto produto, int unidades) throws LojaException {
        produto.removerEstoque(unidades);
        if (produto.estaAbaixoDoMinimo()) {
            for (EstoqueObserver o : observadores) {
                o.estoqueBaixo(produto);
            }
        }
    }

    public void repor(Produto produto, int unidades) throws LojaException {
        produto.adicionarEstoque(unidades);
    }
}
