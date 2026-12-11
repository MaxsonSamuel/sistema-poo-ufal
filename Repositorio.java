package br.ufal.loja.model.persistencia;

import br.ufal.loja.model.dominio.Identificavel;
import br.ufal.loja.model.excecao.EntidadeNaoEncontradaException;
import br.ufal.loja.model.excecao.PersistenciaException;
import java.util.List;
import java.util.Optional;

/** Contrato de acesso a dados (padrão Repository/DAO): o resto do sistema só conhece esta interface. */
public interface Repositorio<T extends Identificavel<ID>, ID> {

    void salvar(T entidade) throws PersistenciaException;

    Optional<T> buscarPorId(ID id);

    T obterPorId(ID id) throws EntidadeNaoEncontradaException;

    boolean existe(ID id);

    List<T> listar();

    void remover(ID id) throws EntidadeNaoEncontradaException, PersistenciaException;
}
