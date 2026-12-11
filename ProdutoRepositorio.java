package br.ufal.loja.model.persistencia;

import br.ufal.loja.model.dominio.Produto;
import br.ufal.loja.model.excecao.PersistenciaException;
import java.nio.file.Path;
import java.util.List;

public class ProdutoRepositorio extends RepositorioArquivo<Produto, String> {

    public ProdutoRepositorio(Path arquivo) throws PersistenciaException {
        super(arquivo, "Produto");
    }

    /** Busca com filtro: nome contém o termo (sem diferenciar maiúsculas). */
    public List<Produto> buscarPorNome(String termo) {
        String t = termo == null ? "" : termo.trim().toLowerCase();
        return listar().stream().filter(p -> p.getNome().toLowerCase().contains(t)).toList();
    }

    public List<Produto> abaixoDoMinimo() {
        return listar().stream().filter(Produto::estaAbaixoDoMinimo).toList();
    }
}
