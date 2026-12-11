package br.ufal.loja.model.estoque;

import br.ufal.loja.model.dominio.Produto;

/** Padrão Observer: quem quiser ser avisado de estoque baixo implementa esta interface. */
public interface EstoqueObserver {
    void estoqueBaixo(Produto produto);
}
