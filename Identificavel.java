package br.ufal.loja.model.dominio;

/** Contrato de toda entidade persistível: possui um identificador de negócio imutável. */
public interface Identificavel<ID> {
    ID getId();
}
