package br.ufal.loja.view;

import br.ufal.loja.controller.RelatorioController;
import br.ufal.loja.model.dominio.Produto;
import br.ufal.loja.model.servico.RelatorioServico;

public class RelatorioView extends TelaBase {
    private final RelatorioController controller;

    public RelatorioView(ConsoleIO console, RelatorioController controller) {
        super(console);
        this.controller = controller;
    }

    @Override
    public void exibirMenu() {
        RelatorioServico.Resumo r = controller.resumo();
        console.exibir("\n--- RELATÓRIO ---");
        console.exibir("Vendas realizadas: " + r.totalVendas());
        console.exibir("Faturamento: " + ConsoleIO.dinheiro(r.faturamento()));
        console.exibir("Descontos concedidos: " + ConsoleIO.dinheiro(r.totalDescontos()));
        console.exibir("Valor em estoque (preço base): " + ConsoleIO.dinheiro(r.valorEmEstoque()));
        console.exibir("Mais vendidos:");
        r.maisVendidos().forEach(p -> console.exibir("  " + p.quantidade() + "x " + p.nome()));
        console.exibir("Estoque baixo:");
        for (Produto p : r.estoqueBaixo()) {
            console.exibir("  " + p.getNome() + " (" + p.getQuantidade() + "/mín. " + p.getEstoqueMinimo() + ")");
        }
    }
}
