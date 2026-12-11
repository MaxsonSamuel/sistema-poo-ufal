package br.ufal.loja.view;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;
import java.util.Scanner;

/** Entrada e saída de console: lê valores tipados (repetindo até o usuário acertar) e formata saídas. */
public class ConsoleIO {
    public static final DateTimeFormatter DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final Locale PT_BR = Locale.forLanguageTag("pt-BR");

    private final Scanner entrada = new Scanner(System.in);

    public String lerTexto(String rotulo) {
        System.out.print(rotulo + ": ");
        return entrada.hasNextLine() ? entrada.nextLine().trim() : "";
    }

    public int lerInteiro(String rotulo) {
        while (true) {
            try {
                return Integer.parseInt(lerTexto(rotulo));
            } catch (NumberFormatException e) {
                erro("Digite um número inteiro.");
            }
        }
    }

    public BigDecimal lerDecimal(String rotulo) {
        while (true) {
            try {
                return new BigDecimal(lerTexto(rotulo).replace(',', '.'));
            } catch (NumberFormatException e) {
                erro("Digite um valor numérico (ex.: 12,50).");
            }
        }
    }

    public LocalDate lerData(String rotulo) {
        while (true) {
            try {
                return LocalDate.parse(lerTexto(rotulo + " (dd/mm/aaaa)"), DATA);
            } catch (DateTimeParseException e) {
                erro("Data inválida.");
            }
        }
    }

    public boolean confirmar(String pergunta) {
        return lerTexto(pergunta + " (s/n)").equalsIgnoreCase("s");
    }

    public void exibir(String texto) {
        System.out.println(texto);
    }

    public void erro(String mensagem) {
        System.out.println("[ERRO] " + mensagem);
    }

    public static String dinheiro(BigDecimal valor) {
        return String.format(PT_BR, "R$ %,.2f", valor);
    }
}
