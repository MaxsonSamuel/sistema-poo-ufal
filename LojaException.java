package br.ufal.loja.model.excecao;

/** Raiz das exceções do domínio da loja (verificada: o chamador é obrigado a tratar). */
public class LojaException extends Exception {
    private static final long serialVersionUID = 1L;

    public LojaException(String mensagem) {
        super(mensagem);
    }

    public LojaException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
