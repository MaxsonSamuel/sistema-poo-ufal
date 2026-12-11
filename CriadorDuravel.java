package br.ufal.loja.model.fabrica;

import br.ufal.loja.model.dominio.Produto;
import br.ufal.loja.model.dominio.ProdutoDuravel;
import br.ufal.loja.model.excecao.DadosInvalidosException;

public class CriadorDuravel implements ProdutoCriador {
    @Override
    public Produto criar(DadosProduto d) throws DadosInvalidosException {
        return new ProdutoDuravel(d.codigo(), d.nome(), d.preco(), d.quantidade(), d.estoqueMinimo());
    }
}
