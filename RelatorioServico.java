package br.ufal.loja.model.servico;

import br.ufal.loja.model.dominio.ItemVenda;
import br.ufal.loja.model.dominio.Produto;
import br.ufal.loja.model.dominio.Venda;
import br.ufal.loja.model.persistencia.ProdutoRepositorio;
import br.ufal.loja.model.persistencia.VendaRepositorio;
import java.math.BigDecimal;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Processamento além do CRUD: indicadores de vendas e de estoque. */
public class RelatorioServico {

    public record ProdutoVendido(String codigo, String nome, int quantidade) { }

    public record Resumo(int totalVendas, BigDecimal faturamento, BigDecimal totalDescontos,
                         BigDecimal valorEmEstoque, List<ProdutoVendido> maisVendidos,
                         List<Produto> estoqueBaixo) { }

    private final VendaRepositorio vendas;
    private final ProdutoRepositorio produtos;

    public RelatorioServico(VendaRepositorio vendas, ProdutoRepositorio produtos) {
        this.vendas = vendas;
        this.produtos = produtos;
    }

    public Resumo gerarResumo(int limiteMaisVendidos) {
        BigDecimal faturamento = BigDecimal.ZERO.setScale(2);
        BigDecimal descontos = BigDecimal.ZERO.setScale(2);
        Map<String, ProdutoVendido> porProduto = new LinkedHashMap<>();
        List<Venda> todas = vendas.listar();
        for (Venda v : todas) {
            faturamento = faturamento.add(v.total());
            descontos = descontos.add(v.getDesconto());
            for (ItemVenda i : v.getItens()) {
                porProduto.merge(i.getCodigoProduto(),
                        new ProdutoVendido(i.getCodigoProduto(), i.getNomeProduto(), i.getQuantidade()),
                        (a, b) -> new ProdutoVendido(a.codigo(), a.nome(), a.quantidade() + b.quantidade()));
            }
        }
        List<ProdutoVendido> ranking = porProduto.values().stream()
                .sorted(Comparator.comparingInt(ProdutoVendido::quantidade).reversed())
                .limit(limiteMaisVendidos)
                .toList();
        BigDecimal emEstoque = BigDecimal.ZERO.setScale(2);
        for (Produto p : produtos.listar()) {
            emEstoque = emEstoque.add(p.getPrecoBase().multiply(BigDecimal.valueOf(p.getQuantidade())));
        }
        return new Resumo(todas.size(), faturamento, descontos, emEstoque, ranking,
                produtos.abaixoDoMinimo());
    }
}
