package br.ufal.loja.model.servico;

import br.ufal.loja.model.desconto.DescontoStrategy;
import br.ufal.loja.model.dominio.Carrinho;
import br.ufal.loja.model.dominio.Cliente;
import br.ufal.loja.model.dominio.Venda;
import br.ufal.loja.model.estoque.ControleEstoque;
import br.ufal.loja.model.excecao.DadosInvalidosException;
import br.ufal.loja.model.excecao.EstoqueInsuficienteException;
import br.ufal.loja.model.excecao.LojaException;
import br.ufal.loja.model.persistencia.ProdutoRepositorio;
import br.ufal.loja.model.persistencia.VendaRepositorio;
import java.math.BigDecimal;
import java.util.List;

/** Regra de negócio central: transforma um carrinho em venda, aplica desconto e baixa o estoque. */
public class VendaServico {
    private final VendaRepositorio vendas;
    private final ProdutoRepositorio produtos;
    private final ControleEstoque estoque;
    private final List<DescontoStrategy> estrategias;

    public VendaServico(VendaRepositorio vendas, ProdutoRepositorio produtos,
                        ControleEstoque estoque, List<DescontoStrategy> estrategias) {
        this.vendas = vendas;
        this.produtos = produtos;
        this.estoque = estoque;
        this.estrategias = List.copyOf(estrategias);
    }

    public Venda finalizar(Cliente cliente, Carrinho carrinho) throws LojaException {
        if (carrinho.estaVazio()) {
            throw new DadosInvalidosException("Carrinho vazio");
        }
        // 1) confere tudo antes de alterar qualquer coisa (evita baixa parcial)
        for (Carrinho.Linha l : carrinho.linhas()) {
            if (l.quantidade() > l.produto().getQuantidade()) {
                throw new EstoqueInsuficienteException(l.produto().getNome(),
                        l.produto().getQuantidade(), l.quantidade());
            }
        }
        // 2) aplica a melhor estratégia de desconto para este cliente e esta compra
        BigDecimal subtotal = carrinho.subtotal();
        int unidades = carrinho.quantidadeTotal();
        DescontoStrategy melhor = null;
        BigDecimal melhorValor = BigDecimal.ZERO.setScale(2);
        for (DescontoStrategy e : estrategias) {
            BigDecimal valor = e.calcular(subtotal, cliente, unidades);
            if (melhor == null || valor.compareTo(melhorValor) > 0) {
                melhor = e;
                melhorValor = valor;
            }
        }
        String regra = melhor == null ? "Sem desconto" : melhor.descricao();
        Venda venda = new Venda(vendas.proximoNumero(), cliente, carrinho.itens(), melhorValor, regra);
        // 3) baixa o estoque (o Observer avisa se ficar baixo) e grava
        for (Carrinho.Linha l : carrinho.linhas()) {
            estoque.baixar(l.produto(), l.quantidade());
            produtos.salvar(l.produto());
        }
        vendas.salvar(venda);
        carrinho.limpar();
        return venda;
    }
}
