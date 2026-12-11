package br.ufal.loja.model.dominio;

import br.ufal.loja.model.excecao.DadosInvalidosException;
import br.ufal.loja.model.excecao.EstoqueInsuficienteException;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Produto da loja. Classe abstrata: o que muda entre os tipos de produto é o preço
 * efetivo de venda e a possibilidade de vender (comportamento polimórfico).
 */
public abstract class Produto implements Identificavel<String>, Serializable {
    private static final long serialVersionUID = 1L;

    private final String codigo;
    private String nome;
    private BigDecimal precoBase;
    private int quantidade;
    private int estoqueMinimo;

    protected Produto(String codigo, String nome, BigDecimal precoBase,
                      int quantidade, int estoqueMinimo) throws DadosInvalidosException {
        this.codigo = validarCodigo(codigo);
        this.nome = validarNome(nome);
        this.precoBase = validarPreco(precoBase);
        this.quantidade = validarQuantidade(quantidade, "Quantidade");
        this.estoqueMinimo = validarQuantidade(estoqueMinimo, "Estoque mínimo");
    }

    private static String validarCodigo(String codigo) throws DadosInvalidosException {
        if (codigo == null || codigo.isBlank()) {
            throw new DadosInvalidosException("Código do produto é obrigatório");
        }
        return codigo.trim().toUpperCase();
    }

    private static String validarNome(String nome) throws DadosInvalidosException {
        if (nome == null || nome.isBlank()) {
            throw new DadosInvalidosException("Nome do produto é obrigatório");
        }
        return nome.trim();
    }

    private static BigDecimal validarPreco(BigDecimal preco) throws DadosInvalidosException {
        if (preco == null || preco.signum() <= 0) {
            throw new DadosInvalidosException("Preço deve ser maior que zero");
        }
        return preco.setScale(2, RoundingMode.HALF_UP);
    }

    private static int validarQuantidade(int valor, String campo) throws DadosInvalidosException {
        if (valor < 0) {
            throw new DadosInvalidosException(campo + " não pode ser negativo(a)");
        }
        return valor;
    }

    /** Preço efetivamente cobrado hoje (pode diferir do preço base conforme o tipo). */
    public abstract BigDecimal precoVenda();

    /** Rótulo do tipo, usado na exibição. */
    public abstract String tipo();

    /** Indica se o produto está apto a ser vendido neste momento. */
    public boolean podeSerVendido() {
        return true;
    }

    public void adicionarEstoque(int unidades) throws DadosInvalidosException {
        if (unidades <= 0) {
            throw new DadosInvalidosException("Quantidade a repor deve ser maior que zero");
        }
        quantidade += unidades;
    }

    public void removerEstoque(int unidades)
            throws DadosInvalidosException, EstoqueInsuficienteException {
        if (unidades <= 0) {
            throw new DadosInvalidosException("Quantidade a retirar deve ser maior que zero");
        }
        if (unidades > quantidade) {
            throw new EstoqueInsuficienteException(nome, quantidade, unidades);
        }
        quantidade -= unidades;
    }

    public boolean estaAbaixoDoMinimo() {
        return quantidade <= estoqueMinimo;
    }

    @Override
    public String getId() {
        return codigo;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public BigDecimal getPrecoBase() {
        return precoBase;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public int getEstoqueMinimo() {
        return estoqueMinimo;
    }

    public void setNome(String nome) throws DadosInvalidosException {
        this.nome = validarNome(nome);
    }

    public void setPrecoBase(BigDecimal precoBase) throws DadosInvalidosException {
        this.precoBase = validarPreco(precoBase);
    }

    public void setEstoqueMinimo(int estoqueMinimo) throws DadosInvalidosException {
        this.estoqueMinimo = validarQuantidade(estoqueMinimo, "Estoque mínimo");
    }

    @Override
    public String toString() {
        return codigo + " - " + nome + " (" + tipo() + ")";
    }
}
