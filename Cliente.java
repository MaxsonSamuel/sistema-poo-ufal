package br.ufal.loja.model.dominio;

import br.ufal.loja.model.excecao.DadosInvalidosException;
import java.io.Serializable;

/** Cliente da loja. O CPF é o identificador e nunca muda depois de criado. */
public class Cliente implements Identificavel<String>, Serializable {
    private static final long serialVersionUID = 1L;

    private final String cpf;
    private String nome;
    private TipoCliente tipo;

    public Cliente(String cpf, String nome, TipoCliente tipo) throws DadosInvalidosException {
        this.cpf = validarCpf(cpf);
        this.nome = validarNome(nome);
        this.tipo = validarTipo(tipo);
    }

    private static String validarCpf(String cpf) throws DadosInvalidosException {
        if (cpf == null) {
            throw new DadosInvalidosException("CPF é obrigatório");
        }
        String digitos = cpf.replaceAll("\\D", "");
        if (digitos.length() != 11) {
            throw new DadosInvalidosException("CPF deve ter 11 dígitos");
        }
        return digitos;
    }

    private static String validarNome(String nome) throws DadosInvalidosException {
        if (nome == null || nome.isBlank()) {
            throw new DadosInvalidosException("Nome do cliente é obrigatório");
        }
        return nome.trim();
    }

    private static TipoCliente validarTipo(TipoCliente tipo) throws DadosInvalidosException {
        if (tipo == null) {
            throw new DadosInvalidosException("Tipo do cliente é obrigatório");
        }
        return tipo;
    }

    @Override
    public String getId() {
        return cpf;
    }

    public String getCpf() {
        return cpf;
    }

    public String getNome() {
        return nome;
    }

    public TipoCliente getTipo() {
        return tipo;
    }

    public void setNome(String nome) throws DadosInvalidosException {
        this.nome = validarNome(nome);
    }

    public void setTipo(TipoCliente tipo) throws DadosInvalidosException {
        this.tipo = validarTipo(tipo);
    }

    @Override
    public String toString() {
        return nome + " (CPF " + cpf + ", " + tipo + ")";
    }
}
