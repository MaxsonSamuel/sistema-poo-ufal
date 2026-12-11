package br.ufal.loja.model.persistencia;

import br.ufal.loja.model.dominio.Identificavel;
import br.ufal.loja.model.excecao.EntidadeNaoEncontradaException;
import br.ufal.loja.model.excecao.PersistenciaException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Repositório genérico que mantém os dados em memória e os grava em arquivo (serialização Java)
 * a cada alteração. A gravação usa um arquivo temporário para não corromper o original.
 */
public class RepositorioArquivo<T extends Identificavel<ID> & Serializable, ID>
        implements Repositorio<T, ID> {

    private final Path arquivo;
    private final String nomeEntidade;
    private Map<ID, T> dados = new LinkedHashMap<>();

    public RepositorioArquivo(Path arquivo, String nomeEntidade) throws PersistenciaException {
        this.arquivo = arquivo;
        this.nomeEntidade = nomeEntidade;
        carregar();
    }

    @SuppressWarnings("unchecked")
    private void carregar() throws PersistenciaException {
        if (!Files.exists(arquivo)) {
            return;
        }
        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(arquivo))) {
            dados = (Map<ID, T>) in.readObject();
        } catch (IOException | ClassNotFoundException | ClassCastException e) {
            throw new PersistenciaException("Falha ao ler " + arquivo, e);
        }
    }

    private void persistir() throws PersistenciaException {
        try {
            Path pasta = arquivo.toAbsolutePath().getParent();
            Files.createDirectories(pasta);
            Path temporario = pasta.resolve(arquivo.getFileName() + ".tmp");
            try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(temporario))) {
                out.writeObject(dados);
            }
            Files.move(temporario, arquivo, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new PersistenciaException("Falha ao gravar " + arquivo, e);
        }
    }

    @Override
    public void salvar(T entidade) throws PersistenciaException {
        dados.put(entidade.getId(), entidade);
        persistir();
    }

    @Override
    public Optional<T> buscarPorId(ID id) {
        return Optional.ofNullable(dados.get(id));
    }

    @Override
    public T obterPorId(ID id) throws EntidadeNaoEncontradaException {
        return buscarPorId(id).orElseThrow(() -> new EntidadeNaoEncontradaException(nomeEntidade, id));
    }

    @Override
    public boolean existe(ID id) {
        return dados.containsKey(id);
    }

    @Override
    public List<T> listar() {
        return List.copyOf(dados.values());
    }

    @Override
    public void remover(ID id) throws EntidadeNaoEncontradaException, PersistenciaException {
        if (!dados.containsKey(id)) {
            throw new EntidadeNaoEncontradaException(nomeEntidade, id);
        }
        dados.remove(id);
        persistir();
    }
}
