package br.ufal.loja.model.excecao;

/** Lançada quando uma busca obrigatória por identificador não encontra a entidade. */
public class EntidadeNaoEncontradaException extends LojaException {
    private static final long serialVersionUID = 1L;

    public EntidadeNaoEncontradaException(String entidade, Object id) {
        super(entidade + " não encontrado(a): " + id);
    }
}
