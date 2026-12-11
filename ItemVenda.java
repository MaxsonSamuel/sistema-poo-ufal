package br.ufal.loja.model.dominio;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * Linha de uma venda. Guarda uma cópia (código, nome e preço) do produto no momento da venda,
 * para que o histórico não mude se o produto for alterado ou removido depois.
 */
public final class ItemVenda implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String codigoProduto;
    private final String nomeProduto;
    private final BigDecimal precoUnitario;
    private final int quantidade;

    public ItemVenda(Produto produto, int quantidade) {
        this.codigoProduto = produto.getCodigo();
        this.nomeProduto = produto.getNome();
        this.precoUnitario = produto.precoVenda();
        this.quantidade = quantidade;
    }

    public BigDecimal subtotal() {
        return precoUnitario.multiply(BigDecimal.valueOf(quantidade));
    }

    public String getCodigoProduto() {
        return codigoProduto;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public BigDecimal getPrecoUnitario() {
        return precoUnitario;
    }

    public int getQuantidade() {
        return quantidade;
    }
}
