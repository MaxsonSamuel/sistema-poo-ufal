package br.ufal.loja.view;

import br.ufal.loja.model.excecao.LojaException;

/** Base das telas: guarda o console e centraliza o tratamento de erros do domínio. */
public abstract class TelaBase {
    protected final ConsoleIO console;

    /** Ação da tela que pode falhar com uma exceção do domínio. */
    @FunctionalInterface
    protected interface Acao {
        void executar() throws LojaException;
    }

    protected TelaBase(ConsoleIO console) {
        this.console = console;
    }

    /** Ponto de tratamento: mostra a mensagem ao usuário e mantém o programa em execução. */
    protected void executar(Acao acao) {
        try {
            acao.executar();
        } catch (LojaException e) {
            console.erro(e.getMessage());
        }
    }

    public abstract void exibirMenu();
}
