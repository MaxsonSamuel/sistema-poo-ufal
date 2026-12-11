package br.ufal.loja;

import br.ufal.loja.controller.ClienteController;
import br.ufal.loja.controller.ProdutoController;
import br.ufal.loja.controller.RelatorioController;
import br.ufal.loja.controller.VendaController;
import br.ufal.loja.model.desconto.DescontoClienteVip;
import br.ufal.loja.model.desconto.DescontoPorQuantidade;
import br.ufal.loja.model.desconto.SemDesconto;
import br.ufal.loja.model.estoque.AlertaEstoqueBaixo;
import br.ufal.loja.model.estoque.ControleEstoque;
import br.ufal.loja.model.excecao.PersistenciaException;
import br.ufal.loja.model.persistencia.ClienteRepositorio;
import br.ufal.loja.model.persistencia.ProdutoRepositorio;
import br.ufal.loja.model.persistencia.VendaRepositorio;
import br.ufal.loja.model.servico.RelatorioServico;
import br.ufal.loja.model.servico.VendaServico;
import br.ufal.loja.view.ClienteView;
import br.ufal.loja.view.ConsoleIO;
import br.ufal.loja.view.MenuPrincipal;
import br.ufal.loja.view.ProdutoView;
import br.ufal.loja.view.RelatorioView;
import br.ufal.loja.view.VendaView;
import java.nio.file.Path;
import java.util.List;

/** Ponto de entrada: monta os objetos (repositórios, serviços, controllers, telas) e inicia o menu. */
public class Main {
    public static void main(String[] args) {
        Path pasta = Path.of("dados");
        try {
            ProdutoRepositorio produtos = new ProdutoRepositorio(pasta.resolve("produtos.dat"));
            ClienteRepositorio clientes = new ClienteRepositorio(pasta.resolve("clientes.dat"));
            VendaRepositorio vendas = new VendaRepositorio(pasta.resolve("vendas.dat"));

            AlertaEstoqueBaixo alertas = new AlertaEstoqueBaixo();
            ControleEstoque estoque = new ControleEstoque();
            estoque.registrar(alertas);

            VendaServico vendaServico = new VendaServico(vendas, produtos, estoque,
                    List.of(new SemDesconto(), new DescontoClienteVip(), new DescontoPorQuantidade()));
            RelatorioServico relatorioServico = new RelatorioServico(vendas, produtos);

            ConsoleIO console = new ConsoleIO();
            MenuPrincipal menu = new MenuPrincipal(console,
                    new ProdutoView(console, new ProdutoController(produtos, estoque)),
                    new ClienteView(console, new ClienteController(clientes)),
                    new VendaView(console, new VendaController(produtos, clientes, vendas,
                            vendaServico, alertas)),
                    new RelatorioView(console, new RelatorioController(relatorioServico)));
            menu.exibirMenu();
        } catch (PersistenciaException e) {
            System.err.println("Não foi possível abrir os dados: " + e.getMessage());
        }
    }
}
