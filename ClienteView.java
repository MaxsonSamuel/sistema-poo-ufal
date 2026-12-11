package br.ufal.loja.view;

import br.ufal.loja.controller.ClienteController;
import br.ufal.loja.model.dominio.Cliente;
import br.ufal.loja.model.dominio.TipoCliente;

public class ClienteView extends TelaBase {
    private final ClienteController controller;

    public ClienteView(ConsoleIO console, ClienteController controller) {
        super(console);
        this.controller = controller;
    }

    @Override
    public void exibirMenu() {
        boolean voltar = false;
        while (!voltar) {
            console.exibir("\n--- CLIENTES ---\n1) Cadastrar  2) Listar  3) Alterar  4) Remover  0) Voltar");
            switch (console.lerInteiro("Opção")) {
                case 1 -> executar(() -> console.exibir("Cadastrado: " + controller.cadastrar(
                        console.lerTexto("CPF"), console.lerTexto("Nome"), lerTipo())));
                case 2 -> {
                    if (controller.listar().isEmpty()) {
                        console.exibir("Nenhum cliente cadastrado.");
                    }
                    for (Cliente c : controller.listar()) {
                        console.exibir(c.toString());
                    }
                }
                case 3 -> executar(() -> controller.alterar(console.lerTexto("CPF"),
                        console.lerTexto("Novo nome"), lerTipo()));
                case 4 -> executar(() -> controller.remover(console.lerTexto("CPF")));
                case 0 -> voltar = true;
                default -> console.erro("Opção inválida.");
            }
        }
    }

    private TipoCliente lerTipo() {
        return console.confirmar("Cliente VIP?") ? TipoCliente.VIP : TipoCliente.COMUM;
    }
}
