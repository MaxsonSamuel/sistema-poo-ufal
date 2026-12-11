package br.ufal.loja.model.desconto;

import br.ufal.loja.model.dominio.Cliente;
import java.math.BigDecimal;

public class SemDesconto implements DescontoStrategy {

    @Override
    public BigDecimal calcular(BigDecimal subtotal, Cliente cliente, int quantidadeItens) {
        return BigDecimal.ZERO.setScale(2);
    }

    @Override
    public String descricao() {
        return "Sem desconto";
    }
}
