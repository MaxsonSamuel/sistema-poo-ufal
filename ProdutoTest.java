package br.ufal.loja.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import br.ufal.loja.model.dominio.Produto;
import br.ufal.loja.model.dominio.ProdutoDuravel;
import br.ufal.loja.model.dominio.ProdutoPerecivel;
import br.ufal.loja.model.excecao.DadosInvalidosException;
import br.ufal.loja.model.excecao.EstoqueInsuficienteException;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class ProdutoTest {

    @Test
    void rejeitaPrecoZeroOuNegativo() {
        assertThrows(DadosInvalidosException.class,
                () -> new ProdutoDuravel("P1", "Caneta", BigDecimal.ZERO, 5, 1));
    }

    @Test
    void rejeitaNomeEmBranco() {
        assertThrows(DadosInvalidosException.class,
                () -> new ProdutoDuravel("P1", "  ", new BigDecimal("2"), 5, 1));
    }

    @Test
    void removerMaisQueOEstoqueLancaExcecaoESemAlterarQuantidade() throws Exception {
        Produto p = new ProdutoDuravel("P1", "Caneta", new BigDecimal("2.50"), 5, 1);
        assertThrows(EstoqueInsuficienteException.class, () -> p.removerEstoque(6));
        assertEquals(5, p.getQuantidade());
    }

    @Test
    void removerEstoqueAtualizaQuantidadeEIndicaEstoqueBaixo() throws Exception {
        Produto p = new ProdutoDuravel("P1", "Caneta", new BigDecimal("2.50"), 5, 2);
        p.removerEstoque(3);
        assertEquals(2, p.getQuantidade());
        assertTrue(p.estaAbaixoDoMinimo());
    }

    @Test
    void duravelCobraPrecoBase() throws Exception {
        Produto p = new ProdutoDuravel("P1", "Caderno", new BigDecimal("20"), 5, 1);
        assertEquals(new BigDecimal("20.00"), p.precoVenda());
    }

    @Test
    void perecivelPertoDoVencimentoTem30PorCentoDeDescontoAutomatico() throws Exception {
        LocalDate hoje = LocalDate.of(2026, 12, 1);
        ProdutoPerecivel p = new ProdutoPerecivel("L1", "Leite", new BigDecimal("10"), 5, 1,
                hoje.plusDays(3));
        assertEquals(new BigDecimal("7.00"), p.precoVenda(hoje));
    }

    @Test
    void perecivelLongeDoVencimentoCobraPrecoBase() throws Exception {
        LocalDate hoje = LocalDate.of(2026, 12, 1);
        ProdutoPerecivel p = new ProdutoPerecivel("L1", "Leite", new BigDecimal("10"), 5, 1,
                hoje.plusDays(30));
        assertEquals(new BigDecimal("10.00"), p.precoVenda(hoje));
    }

    @Test
    void perecivelVencidoNaoPodeSerVendido() throws Exception {
        ProdutoPerecivel p = new ProdutoPerecivel("L1", "Leite", new BigDecimal("10"), 5, 1,
                LocalDate.now().minusDays(1));
        assertFalse(p.podeSerVendido());
    }

    @Test
    void perecivelExigeValidade() {
        assertThrows(DadosInvalidosException.class,
                () -> new ProdutoPerecivel("L1", "Leite", new BigDecimal("10"), 5, 1, null));
    }
}
