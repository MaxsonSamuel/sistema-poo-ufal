package br.ufal.loja.model.dominio;

import br.ufal.loja.model.excecao.DadosInvalidosException;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/** Venda concluída. Depois de criada não muda: é um registro histórico. */
public class Venda implements Identificavel<Integer>, Serializable {
    private static final long serialVersionUID = 1L;

    private final int numero;
    private final String cpfCliente;
    private final String nomeCliente;
    private final LocalDateTime dataHora;
    private final List<ItemVenda> itens;
    private final BigDecimal desconto;
    private final String regraDesconto;

    public Venda(int numero, Cliente cliente, List<ItemVenda> itens,
                 BigDecimal desconto, String regraDesconto) throws DadosInvalidosException {
        this(numero, cliente, itens, desconto, regraDesconto, LocalDateTime.now());
    }

    public Venda(int numero, Cliente cliente, List<ItemVenda> itens, BigDecimal desconto,
                 String regraDesconto, LocalDateTime dataHora) throws DadosInvalidosException {
        if (cliente == null) {
            throw new DadosInvalidosException("Venda exige um cliente");
        }
        if (itens == null || itens.isEmpty()) {
            throw new DadosInvalidosException("Venda exige ao menos um item");
        }
        this.itens = List.copyOf(itens);
        BigDecimal subtotal = somar(this.itens);
        if (desconto == null || desconto.signum() < 0 || desconto.compareTo(subtotal) > 0) {
            throw new DadosInvalidosException("Desconto inválido para esta venda");
        }
        this.numero = numero;
        this.cpfCliente = cliente.getCpf();
        this.nomeCliente = cliente.getNome();
        this.desconto = desconto;
        this.regraDesconto = regraDesconto;
        this.dataHora = dataHora;
    }

    private static BigDecimal somar(List<ItemVenda> itens) {
        BigDecimal soma = BigDecimal.ZERO.setScale(2);
        for (ItemVenda item : itens) {
            soma = soma.add(item.subtotal());
        }
        return soma;
    }

    public BigDecimal subtotal() {
        return somar(itens);
    }

    public BigDecimal total() {
        return subtotal().subtract(desconto);
    }

    @Override
    public Integer getId() {
        return numero;
    }

    public int getNumero() {
        return numero;
    }

    public String getCpfCliente() {
        return cpfCliente;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public List<ItemVenda> getItens() {
        return itens; // já é imutável (List.copyOf)
    }

    public BigDecimal getDesconto() {
        return desconto;
    }

    public String getRegraDesconto() {
        return regraDesconto;
    }
}
