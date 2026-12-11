package br.ufal.loja.model.persistencia;

import br.ufal.loja.model.dominio.Venda;
import br.ufal.loja.model.excecao.PersistenciaException;
import java.nio.file.Path;

public class VendaRepositorio extends RepositorioArquivo<Venda, Integer> {

    public VendaRepositorio(Path arquivo) throws PersistenciaException {
        super(arquivo, "Venda");
    }

    /** Próximo número sequencial de venda, calculado a partir do histórico gravado. */
    public int proximoNumero() {
        return listar().stream().mapToInt(Venda::getNumero).max().orElse(0) + 1;
    }
}
