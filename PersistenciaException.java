package br.ufal.loja.model.excecao;

/** Lançada quando a leitura ou a gravação dos dados falha (encapsula a causa técnica). */
public class PersistenciaException extends LojaException {
    private static final long serialVersionUID = 1L;

    public PersistenciaException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
