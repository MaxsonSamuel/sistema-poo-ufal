package br.ufal.loja.model.desconto;

import br.ufal.loja.model.dominio.Cliente;
import java.math.BigDecimal;
import java.math.RoundingMode;

/** 5% de desconto em compras com 10 unidades ou mais. */
public class DescontoPorQuantidade implements DescontoStrategy {
    private static final int MINIMO_UNIDADES = 10;
    private static final BigDecimal PERCENTUAL = new BigDecimal("0.05");

    @Override
    public BigDecimal calcular(BigDecimal subtotal, Cliente cliente, int quantidadeItens) {
        if (quantidadeItens < MINIMO_UNIDADES) {
            return BigDecimal.ZERO.setScale(2);
        }
        return subtotal.multiply(PERCENTUAL).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String descricao() {
        return "Compra de 10+ unidades (5%)";
    }
}
