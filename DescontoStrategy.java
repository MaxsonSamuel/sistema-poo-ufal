package br.ufal.loja.model.desconto;

import br.ufal.loja.model.dominio.Cliente;
import java.math.BigDecimal;

/** Padrão Strategy: cada regra de desconto é uma estratégia intercambiável. */
public interface DescontoStrategy {

    /** Valor do desconto em reais (zero quando a regra não se aplica). */
    BigDecimal calcular(BigDecimal subtotal, Cliente cliente, int quantidadeItens);

    String descricao();
}
