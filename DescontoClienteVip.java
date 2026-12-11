package br.ufal.loja.model.desconto;

import br.ufal.loja.model.dominio.Cliente;
import br.ufal.loja.model.dominio.TipoCliente;
import java.math.BigDecimal;
import java.math.RoundingMode;

/** 10% de desconto para clientes VIP. */
public class DescontoClienteVip implements DescontoStrategy {
    private static final BigDecimal PERCENTUAL = new BigDecimal("0.10");

    @Override
    public BigDecimal calcular(BigDecimal subtotal, Cliente cliente, int quantidadeItens) {
        if (cliente.getTipo() != TipoCliente.VIP) {
            return BigDecimal.ZERO.setScale(2);
        }
        return subtotal.multiply(PERCENTUAL).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String descricao() {
        return "Cliente VIP (10%)";
    }
}
