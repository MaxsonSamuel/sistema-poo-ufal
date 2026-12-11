package br.ufal.loja.model.fabrica;

import br.ufal.loja.model.dominio.Produto;
import br.ufal.loja.model.dominio.ProdutoPerecivel;
import br.ufal.loja.model.excecao.DadosInvalidosException;

public class CriadorPerecivel implements ProdutoCriador {
    @Override
    public Produto criar(DadosProduto d) throws DadosInvalidosException {
        return new ProdutoPerecivel(d.codigo(), d.nome(), d.preco(), d.quantidade(),
                d.estoqueMinimo(), d.validade());
    }
}
