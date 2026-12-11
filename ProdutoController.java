package br.ufal.loja.controller;

import br.ufal.loja.model.dominio.Produto;
import br.ufal.loja.model.estoque.ControleEstoque;
import br.ufal.loja.model.excecao.DadosInvalidosException;
import br.ufal.loja.model.excecao.LojaException;
import br.ufal.loja.model.fabrica.DadosProduto;
import br.ufal.loja.model.fabrica.TipoProduto;
import br.ufal.loja.model.persistencia.ProdutoRepositorio;
import java.math.BigDecimal;
import java.util.List;

/** Recebe as ações da visão sobre produtos e coordena modelo e persistência. */
public class ProdutoController {
    private final ProdutoRepositorio repositorio;
    private final ControleEstoque estoque;

    public ProdutoController(ProdutoRepositorio repositorio, ControleEstoque estoque) {
        this.repositorio = repositorio;
        this.estoque = estoque;
    }

    public Produto cadastrar(TipoProduto tipo, DadosProduto dados) throws LojaException {
        Produto produto = tipo.criador().criar(dados);
        if (repositorio.existe(produto.getCodigo())) {
            throw new DadosInvalidosException("Já existe produto com o código " + produto.getCodigo());
        }
        repositorio.salvar(produto);
        return produto;
    }

    public List<Produto> listar() {
        return repositorio.listar();
    }

    public List<Produto> buscarPorNome(String termo) {
        return repositorio.buscarPorNome(termo);
    }

    public Produto buscar(String codigo) throws LojaException {
        return repositorio.obterPorId(codigo.trim().toUpperCase());
    }

    public void alterarPreco(String codigo, BigDecimal novoPreco) throws LojaException {
        Produto p = buscar(codigo);
        p.setPrecoBase(novoPreco);
        repositorio.salvar(p);
    }

    public void reporEstoque(String codigo, int unidades) throws LojaException {
        Produto p = buscar(codigo);
        estoque.repor(p, unidades);
        repositorio.salvar(p);
    }

    public void remover(String codigo) throws LojaException {
        repositorio.remover(codigo.trim().toUpperCase());
    }
}
