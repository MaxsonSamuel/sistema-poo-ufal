package br.ufal.loja.controller;

import br.ufal.loja.model.dominio.Carrinho;
import br.ufal.loja.model.dominio.ItemVenda;
import br.ufal.loja.model.dominio.Venda;
import br.ufal.loja.model.estoque.AlertaEstoqueBaixo;
import br.ufal.loja.model.excecao.LojaException;
import br.ufal.loja.model.persistencia.ClienteRepositorio;
import br.ufal.loja.model.persistencia.ProdutoRepositorio;
import br.ufal.loja.model.persistencia.VendaRepositorio;
import br.ufal.loja.model.servico.VendaServico;
import java.math.BigDecimal;
import java.util.List;

/** Conduz uma venda: monta o carrinho, finaliza e entrega os alertas gerados. */
public class VendaController {
    private final ProdutoRepositorio produtos;
    private final ClienteRepositorio clientes;
    private final VendaRepositorio vendas;
    private final VendaServico servico;
    private final AlertaEstoqueBaixo alertas;
    private Carrinho carrinho = new Carrinho();

    public VendaController(ProdutoRepositorio produtos, ClienteRepositorio clientes,
                           VendaRepositorio vendas, VendaServico servico, AlertaEstoqueBaixo alertas) {
        this.produtos = produtos;
        this.clientes = clientes;
        this.vendas = vendas;
        this.servico = servico;
        this.alertas = alertas;
    }

    public void novoCarrinho() {
        carrinho = new Carrinho();
    }

    public void adicionarAoCarrinho(String codigo, int quantidade) throws LojaException {
        carrinho.adicionar(produtos.obterPorId(codigo.trim().toUpperCase()), quantidade);
    }

    public List<ItemVenda> itensDoCarrinho() {
        return carrinho.itens();
    }

    public BigDecimal subtotalDoCarrinho() {
        return carrinho.subtotal();
    }

    public Venda finalizar(String cpf) throws LojaException {
        return servico.finalizar(clientes.obterPorId(cpf.replaceAll("\\D", "")), carrinho);
    }

    public List<Venda> historico() {
        return vendas.listar();
    }

    public List<String> retirarAlertas() {
        return alertas.retirarAlertas();
    }
}
