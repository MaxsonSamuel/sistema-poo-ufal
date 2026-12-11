package br.ufal.loja.model.persistencia;

import br.ufal.loja.model.dominio.Cliente;
import br.ufal.loja.model.excecao.PersistenciaException;
import java.nio.file.Path;

public class ClienteRepositorio extends RepositorioArquivo<Cliente, String> {

    public ClienteRepositorio(Path arquivo) throws PersistenciaException {
        super(arquivo, "Cliente");
    }
}
