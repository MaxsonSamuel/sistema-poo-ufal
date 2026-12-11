package br.ufal.loja.model.fabrica;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Dados brutos para criar um produto; a validade só é usada por perecíveis. */
public record DadosProduto(String codigo, String nome, BigDecimal preco,
                           int quantidade, int estoqueMinimo, LocalDate validade) { }
