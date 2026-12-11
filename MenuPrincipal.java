package br.ufal.loja.view;

/** Tela inicial: só roteia para as outras telas. */
public class MenuPrincipal extends TelaBase {
    private final ProdutoView produtos;
    private final ClienteView clientes;
    private final VendaView vendas;
    private final RelatorioView relatorio;

    public MenuPrincipal(ConsoleIO console, ProdutoView produtos, ClienteView clientes,
                         VendaView vendas, RelatorioView relatorio) {
        super(console);
        this.produtos = produtos;
        this.clientes = clientes;
        this.vendas = vendas;
        this.relatorio = relatorio;
    }

    @Override
    public void exibirMenu() {
        boolean sair = false;
        while (!sair) {
            console.exibir("\n=== ESTOQUE FÁCIL ===\n1) Produtos  2) Clientes  3) Vendas  4) Relatório  0) Sair");
            switch (console.lerInteiro("Opção")) {
                case 1 -> produtos.exibirMenu();
                case 2 -> clientes.exibirMenu();
                case 3 -> vendas.exibirMenu();
                case 4 -> relatorio.exibirMenu();
                case 0 -> sair = true;
                default -> console.erro("Opção inválida.");
            }
        }
        console.exibir("Até logo!");
    }
}
