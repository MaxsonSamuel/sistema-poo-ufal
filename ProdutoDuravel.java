package br.ufal.loja.model.dominio;

import br.ufal.loja.model.excecao.DadosInvalidosException;
import java.math.BigDecimal;

/** Produto sem prazo de validade: o preço de venda é o preço base. */
public class ProdutoDuravel extends Produto {
    private static final long serialVersionUID = 1L;

    public ProdutoDuravel(String codigo, String nome, BigDecimal precoBase,
                          int quantidade, int estoqueMinimo) throws DadosInvalidosException {
        super(codigo, nome, precoBase, quantidade, estoqueMinimo);
    }

    @Override
    public BigDecimal precoVenda() {
        return getPrecoBase();
    }

    @Override
    public String tipo() {
        return "Durável";
    }
}
