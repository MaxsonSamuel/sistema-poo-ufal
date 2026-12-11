package br.ufal.loja.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import br.ufal.loja.model.desconto.DescontoClienteVip;
import br.ufal.loja.model.desconto.DescontoPorQuantidade;
import br.ufal.loja.model.desconto.SemDesconto;
import br.ufal.loja.model.dominio.Cliente;
import br.ufal.loja.model.dominio.TipoCliente;
import br.ufal.loja.model.excecao.DadosInvalidosException;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class ClienteETDescontoTest {

    @Test
    void cpfComMascaraEhNormalizado() throws Exception {
        Cliente c = new Cliente("123.456.789-01", "Ana", TipoCliente.COMUM);
        assertEquals("12345678901", c.getCpf());
    }

    @Test
    void cpfComTamanhoErradoEhRejeitado() {
        assertThrows(DadosInvalidosException.class, () -> new Cliente("123", "Ana", TipoCliente.COMUM));
    }

    @Test
    void vipRecebeDezPorCento() throws Exception {
        Cliente vip = new Cliente("12345678901", "Ana", TipoCliente.VIP);
        assertEquals(new BigDecimal("10.00"),
                new DescontoClienteVip().calcular(new BigDecimal("100.00"), vip, 1));
    }

    @Test
    void clienteComumNaoRecebeDescontoVip() throws Exception {
        Cliente comum = new Cliente("12345678901", "Ana", TipoCliente.COMUM);
        assertEquals(new BigDecimal("0.00"),
                new DescontoClienteVip().calcular(new BigDecimal("100.00"), comum, 1));
    }

    @Test
    void dezUnidadesOuMaisRecebemCincoPorCento() throws Exception {
        Cliente c = new Cliente("12345678901", "Ana", TipoCliente.COMUM);
        DescontoPorQuantidade regra = new DescontoPorQuantidade();
        assertEquals(new BigDecimal("5.00"), regra.calcular(new BigDecimal("100.00"), c, 10));
        assertEquals(new BigDecimal("0.00"), regra.calcular(new BigDecimal("100.00"), c, 9));
    }

    @Test
    void semDescontoRetornaZero() throws Exception {
        Cliente c = new Cliente("12345678901", "Ana", TipoCliente.VIP);
        assertEquals(new BigDecimal("0.00"), new SemDesconto().calcular(new BigDecimal("50"), c, 99));
    }
}
