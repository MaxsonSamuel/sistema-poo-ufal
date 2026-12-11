package br.ufal.loja.view;

import br.ufal.loja.controller.ProdutoController;
import br.ufal.loja.model.dominio.Produto;
import br.ufal.loja.model.dominio.ProdutoPerecivel;
import br.ufal.loja.model.fabrica.DadosProduto;
import br.ufal.loja.model.fabrica.TipoProduto;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class ProdutoView extends TelaBase {
    private final ProdutoController controller;

    public ProdutoView(ConsoleIO console, ProdutoController controller) {
        super(console);
        this.controller = controller;
    }

    @Override
    public void exibirMenu() {
        boolean voltar = false;
        while (!voltar) {
            console.exibir("\n--- PRODUTOS ---\n1) Cadastrar  2) Listar  3) Buscar por nome\n"
                    + "4) Alterar preço  5) Repor estoque  6) Remover  0) Voltar");
            switch (console.lerInteiro("Opção")) {
                case 1 -> executar(this::cadastrar);
                case 2 -> listar(controller.listar());
                case 3 -> listar(controller.buscarPorNome(console.lerTexto("Nome contém")));
                case 4 -> executar(() -> controller.alterarPreco(console.lerTexto("Código"),
                        console.lerDecimal("Novo preço")));
                case 5 -> executar(() -> controller.reporEstoque(console.lerTexto("Código"),
                        console.lerInteiro("Unidades")));
                case 6 -> executar(() -> controller.remover(console.lerTexto("Código")));
                case 0 -> voltar = true;
                default -> console.erro("Opção inválida.");
            }
        }
    }

    private void cadastrar() throws br.ufal.loja.model.excecao.LojaException {
        boolean perecivel = console.confirmar("O produto é perecível?");
        String codigo = console.lerTexto("Código");
        String nome = console.lerTexto("Nome");
        BigDecimal preco = console.lerDecimal("Preço");
        int quantidade = console.lerInteiro("Quantidade em estoque");
        int minimo = console.lerInteiro("Estoque mínimo");
        LocalDate validade = perecivel ? console.lerData("Validade") : null;
        TipoProduto tipo = perecivel ? TipoProduto.PERECIVEL : TipoProduto.DURAVEL;
        Produto p = controller.cadastrar(tipo,
                new DadosProduto(codigo, nome, preco, quantidade, minimo, validade));
        console.exibir("Cadastrado: " + p);
    }

    private void listar(List<Produto> produtos) {
        if (produtos.isEmpty()) {
            console.exibir("Nenhum produto encontrado.");
            return;
        }
        for (Produto p : produtos) {
            String extra = p instanceof ProdutoPerecivel pp
                    ? " | val. " + pp.getValidade().format(ConsoleIO.DATA) : "";
            console.exibir(String.format("%-8s %-22s %-10s %12s | estoque %d%s%s",
                    p.getCodigo(), p.getNome(), p.tipo(), ConsoleIO.dinheiro(p.precoVenda()),
                    p.getQuantidade(), extra, p.estaAbaixoDoMinimo() ? "  (!) baixo" : ""));
        }
    }
}
