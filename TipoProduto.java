package br.ufal.loja.model.fabrica;

/** Cada tipo conhece o seu criador; quem cadastra produtos não usa "new" nas subclasses. */
public enum TipoProduto {
    DURAVEL(new CriadorDuravel()),
    PERECIVEL(new CriadorPerecivel());

    private final ProdutoCriador criador;

    TipoProduto(ProdutoCriador criador) {
        this.criador = criador;
    }

    public ProdutoCriador criador() {
        return criador;
    }
}
