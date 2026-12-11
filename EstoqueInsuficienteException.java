package br.ufal.loja.model.excecao;

/** Lançada ao tentar retirar (ou reservar) mais unidades do que existem em estoque. */
public class EstoqueInsuficienteException extends LojaException {
    private static final long serialVersionUID = 1L;

    private final int disponivel;
    private final int solicitado;

    public EstoqueInsuficienteException(String produto, int disponivel, int solicitado) {
        super("Estoque insuficiente de \"" + produto + "\": disponível " + disponivel
                + ", solicitado " + solicitado);
        this.disponivel = disponivel;
        this.solicitado = solicitado;
    }

    public int getDisponivel() {
        return disponivel;
    }

    public int getSolicitado() {
        return solicitado;
    }
}
