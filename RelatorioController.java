package br.ufal.loja.controller;

import br.ufal.loja.model.servico.RelatorioServico;

public class RelatorioController {
    private static final int TOP_MAIS_VENDIDOS = 5;
    private final RelatorioServico servico;

    public RelatorioController(RelatorioServico servico) {
        this.servico = servico;
    }

    public RelatorioServico.Resumo resumo() {
        return servico.gerarResumo(TOP_MAIS_VENDIDOS);
    }
}
