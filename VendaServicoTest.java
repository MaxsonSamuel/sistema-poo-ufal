package br.ufal.loja.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import br.ufal.loja.model.desconto.DescontoClienteVip;
import br.ufal.loja.model.desconto.DescontoPorQuantidade;
import br.ufal.loja.model.desconto.SemDesconto;
import br.ufal.loja.model.dominio.Carrinho;
import br.ufal.loja.model.dominio.Cliente;
import br.ufal.loja.model.dominio.Produto;
import br.ufal.loja.model.dominio.ProdutoDuravel;
import br.ufal.loja.model.dominio.TipoCliente;
import br.ufal.loja.model.dominio.Venda;
import br.ufal.loja.model.estoque.AlertaEstoqueBaixo;
import br.ufal.loja.model.estoque.ControleEstoque;
import br.ufal.loja.model.excecao.EstoqueInsuficienteException;
import br.ufal.loja.model.excecao.DadosInvalidosException;
import br.ufal.loja.model.excecao.EntidadeNaoEncontradaException;
import br.ufal.loja.model.persistencia.ProdutoRepositorio;
import br.ufal.loja.model.persistencia.VendaRepositorio;
import br.ufal.loja.model.servico.VendaServico;
import java.math.BigDecimal;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class VendaServicoTest {
    @TempDir
    Path pasta;

    ProdutoRepositorio produtos;
    VendaRepositorio vendas;
    AlertaEstoqueBaixo alertas;
    VendaServico servico;
    Cliente comum;
    Cliente vip;

    @BeforeEach
    void preparar() throws Exception {
        produtos = new ProdutoRepositorio(pasta.resolve("produtos.dat"));
        vendas = new VendaRepositorio(pasta.resolve("vendas.dat"));
        alertas = new AlertaEstoqueBaixo();
        ControleEstoque estoque = new ControleEstoque();
        estoque.registrar(alertas);
        servico = new VendaServico(vendas, produtos, estoque,
                List.of(new SemDesconto(), new DescontoClienteVip(), new DescontoPorQuantidade()));
        comum = new Cliente("11111111111", "Carlos", TipoCliente.COMUM);
        vip = new Cliente("22222222222", "Vera", TipoCliente.VIP);
        produtos.salvar(new ProdutoDuravel("CAD", "Caderno", new BigDecimal("20.00"), 30, 5));
    }

    @Test
    void vendaBaixaEstoqueEPersiste() throws Exception {
        Produto caderno = produtos.obterPorId("CAD");
        Carrinho c = new Carrinho();
        c.adicionar(caderno, 2);
        Venda v = servico.finalizar(comum, c);

        assertEquals(new BigDecimal("40.00"), v.total());
        assertEquals(28, produtos.obterPorId("CAD").getQuantidade());
        assertEquals(1, v.getNumero());
        assertEquals(2, vendas.proximoNumero());
    }

    @Test
    void clienteVipRecebeDescontoVip() throws Exception {
        Carrinho c = new Carrinho();
        c.adicionar(produtos.obterPorId("CAD"), 2);
        Venda v = servico.finalizar(vip, c);
        assertEquals(new BigDecimal("4.00"), v.getDesconto());
        assertEquals(new BigDecimal("36.00"), v.total());
    }

    @Test
    void escolheOMelhorDescontoEntreAsEstrategias() throws Exception {
        Carrinho c = new Carrinho();
        c.adicionar(produtos.obterPorId("CAD"), 10); // VIP 10% (20,00) vence 5% (10,00)
        Venda v = servico.finalizar(vip, c);
        assertEquals(new BigDecimal("20.00"), v.getDesconto());
    }

    @Test
    void quantidadeSozinhaDaDescontoParaClienteComum() throws Exception {
        Carrinho c = new Carrinho();
        c.adicionar(produtos.obterPorId("CAD"), 10);
        Venda v = servico.finalizar(comum, c);
        assertEquals(new BigDecimal("10.00"), v.getDesconto());
    }

    @Test
    void estoqueBaixoDisparaAlertaParaObservador() throws Exception {
        Carrinho c = new Carrinho();
        c.adicionar(produtos.obterPorId("CAD"), 26); // sobram 4, mínimo 5
        servico.finalizar(comum, c);
        List<String> mensagens = alertas.retirarAlertas();
        assertEquals(1, mensagens.size());
        assertTrue(mensagens.get(0).contains("Caderno"));
        assertTrue(alertas.retirarAlertas().isEmpty());
    }

    @Test
    void carrinhoNaoAceitaMaisQueOEstoqueSomandoAdicoes() throws Exception {
        Carrinho c = new Carrinho();
        Produto caderno = produtos.obterPorId("CAD");
        c.adicionar(caderno, 20);
        assertThrows(EstoqueInsuficienteException.class, () -> c.adicionar(caderno, 11));
    }

    @Test
    void carrinhoVazioNaoViraVenda() {
        assertThrows(DadosInvalidosException.class, () -> servico.finalizar(comum, new Carrinho()));
    }

    @Test
    void dadosSobrevivemAoReiniciarORepositorio() throws Exception {
        Carrinho c = new Carrinho();
        c.adicionar(produtos.obterPorId("CAD"), 3);
        servico.finalizar(comum, c);

        ProdutoRepositorio reaberto = new ProdutoRepositorio(pasta.resolve("produtos.dat"));
        VendaRepositorio vendasReabertas = new VendaRepositorio(pasta.resolve("vendas.dat"));
        assertEquals(27, reaberto.obterPorId("CAD").getQuantidade());
        assertEquals(1, vendasReabertas.listar().size());
    }

    @Test
    void removerInexistenteLancaExcecao() {
        assertThrows(EntidadeNaoEncontradaException.class, () -> produtos.remover("XXX"));
    }

    @Test
    void listaDoRepositorioNaoPermiteAlteracaoExterna() {
        assertThrows(UnsupportedOperationException.class, () -> produtos.listar().clear());
    }
}
