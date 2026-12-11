package br.ufal.loja.view;

import br.ufal.loja.controller.VendaController;
import br.ufal.loja.model.dominio.ItemVenda;
import br.ufal.loja.model.dominio.Venda;

public class VendaView extends TelaBase {
    private final VendaController controller;

    public VendaView(ConsoleIO console, VendaController controller) {
        super(console);
        this.controller = controller;
    }

    @Override
    public void exibirMenu() {
        boolean voltar = false;
        while (!voltar) {
            console.exibir("\n--- VENDAS ---\n1) Nova venda  2) Histórico  0) Voltar");
            switch (console.lerInteiro("Opção")) {
                case 1 -> novaVenda();
                case 2 -> controller.historico().forEach(this::resumo);
                case 0 -> voltar = true;
                default -> console.erro("Opção inválida.");
            }
        }
    }

    private void novaVenda() {
        controller.novoCarrinho();
        do {
            executar(() -> controller.adicionarAoCarrinho(console.lerTexto("Código do produto"),
                    console.lerInteiro("Quantidade")));
        } while (console.confirmar("Adicionar outro item?"));

        for (ItemVenda i : controller.itensDoCarrinho()) {
            console.exibir(String.format("  %dx %s  %s", i.getQuantidade(), i.getNomeProduto(),
                    ConsoleIO.dinheiro(i.subtotal())));
        }
        console.exibir("Subtotal: " + ConsoleIO.dinheiro(controller.subtotalDoCarrinho()));
        executar(() -> {
            Venda v = controller.finalizar(console.lerTexto("CPF do cliente"));
            console.exibir("\nVenda #" + v.getNumero() + " concluída.");
            console.exibir("Desconto aplicado: " + v.getRegraDesconto() + " = "
                    + ConsoleIO.dinheiro(v.getDesconto()));
            console.exibir("TOTAL: " + ConsoleIO.dinheiro(v.total()));
        });
        controller.retirarAlertas().forEach(a -> console.exibir("(!) " + a));
    }

    private void resumo(Venda v) {
        console.exibir(String.format("#%d | %s | %s | %s", v.getNumero(),
                v.getDataHora().format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")),
                v.getNomeCliente(), ConsoleIO.dinheiro(v.total())));
    }
}
