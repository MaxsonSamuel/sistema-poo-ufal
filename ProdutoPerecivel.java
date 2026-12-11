package br.ufal.loja.model.dominio;

import br.ufal.loja.model.excecao.DadosInvalidosException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Produto com validade. Regras próprias: perto do vencimento recebe promoção automática
 * e, vencido, não pode mais ser vendido.
 */
public class ProdutoPerecivel extends Produto {
    private static final long serialVersionUID = 1L;

    private static final int DIAS_PARA_PROMOCAO = 7;
    private static final BigDecimal FATOR_PROMOCAO = new BigDecimal("0.70");

    private final LocalDate validade;

    public ProdutoPerecivel(String codigo, String nome, BigDecimal precoBase,
                            int quantidade, int estoqueMinimo, LocalDate validade)
            throws DadosInvalidosException {
        super(codigo, nome, precoBase, quantidade, estoqueMinimo);
        if (validade == null) {
            throw new DadosInvalidosException("Validade é obrigatória para produto perecível");
        }
        this.validade = validade;
    }

    public LocalDate getValidade() {
        return validade;
    }

    public boolean estaVencido(LocalDate hoje) {
        return hoje.isAfter(validade);
    }

    public boolean estaVencido() {
        return estaVencido(LocalDate.now());
    }

    public BigDecimal precoVenda(LocalDate hoje) {
        long dias = ChronoUnit.DAYS.between(hoje, validade);
        if (dias <= DIAS_PARA_PROMOCAO) {
            return getPrecoBase().multiply(FATOR_PROMOCAO).setScale(2, RoundingMode.HALF_UP);
        }
        return getPrecoBase();
    }

    @Override
    public BigDecimal precoVenda() {
        return precoVenda(LocalDate.now());
    }

    @Override
    public boolean podeSerVendido() {
        return !estaVencido();
    }

    @Override
    public String tipo() {
        return "Perecível";
    }
}
