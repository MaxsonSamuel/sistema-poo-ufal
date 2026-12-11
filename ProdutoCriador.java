package br.ufal.loja.model.fabrica;

import br.ufal.loja.model.dominio.Produto;
import br.ufal.loja.model.excecao.DadosInvalidosException;

/** Padrão Factory Method: cada criador decide qual subclasse de Produto instanciar. */
public interface ProdutoCriador {
    Produto criar(DadosProduto dados) throws DadosInvalidosException;
}
