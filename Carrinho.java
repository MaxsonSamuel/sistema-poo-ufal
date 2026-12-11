package br.ufal.loja.model.dominio;

import br.ufal.loja.model.excecao.DadosInvalidosException;
import br.ufal.loja.model.excecao.EstoqueInsuficienteException;
import br.ufal.loja.model.excecao.LojaException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Itens escolhidos para uma venda em andamento. Valida estoque e validade ao adicionar. */
public class Carrinho {

    /** Par produto + quantidade; imutável, então é seguro devolvê-lo a quem consulta. */
    public record Linha(Produto produto, int quantidade) { }

    private final Map<String, Linha> linhas = new LinkedHashMap<>();

    public void adicionar(Produto produto, int quantidade) throws LojaException {
        if (quantidade <= 0) {
            throw new DadosInvalidosException("Quantidade deve ser maior que zero");
        }
        if (!produto.podeSerVendido()) {
            throw new DadosInvalidosException("Produto indisponível para venda: " + produto.getNome());
        }
        Linha atual = linhas.get(produto.getCodigo());
        int total = quantidade + (atual == null ? 0 : atual.quantidade());
        if (total > produto.getQuantidade()) {
            throw new EstoqueInsuficienteException(produto.getNome(), produto.getQuantidade(), total);
        }
        linhas.put(produto.getCodigo(), new Linha(produto, total));
    }

    public List<Linha> linhas() {
        return List.copyOf(linhas.values());
    }

    public List<ItemVenda> itens() {
        List<ItemVenda> itens = new ArrayList<>();
        for (Linha l : linhas.values()) {
            itens.add(new ItemVenda(l.produto(), l.quantidade()));
        }
        return List.copyOf(itens);
    }

    public BigDecimal subtotal() {
        BigDecimal soma = BigDecimal.ZERO.setScale(2);
        for (ItemVenda item : itens()) {
            soma = soma.add(item.subtotal());
        }
        return soma;
    }

    public int quantidadeTotal() {
        int total = 0;
        for (Linha l : linhas.values()) {
            total += l.quantidade();
        }
        return total;
    }

    public boolean estaVazio() {
        return linhas.isEmpty();
    }

    public void limpar() {
        linhas.clear();
    }
}
