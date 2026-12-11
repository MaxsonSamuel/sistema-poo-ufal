package br.ufal.loja.model.excecao;

/** Lançada quando um dado viola uma regra do domínio (CPF inválido, preço negativo etc.). */
public class DadosInvalidosException extends LojaException {
    private static final long serialVersionUID = 1L;

    public DadosInvalidosException(String mensagem) {
        super(mensagem);
    }
}
