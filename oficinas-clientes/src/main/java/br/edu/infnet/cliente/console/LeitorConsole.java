package br.edu.infnet.cliente.console;

import java.util.Scanner;

public class LeitorConsole {

    private final Scanner scanner;

    public LeitorConsole(Scanner scanner) {
        this.scanner = scanner;
    }

    public String lerTexto(String rotulo) {
        System.out.print(rotulo + ": ");
        return scanner.nextLine().trim();
    }

    public String lerTextoOpcional(String rotulo) {
        String valor = lerTexto(rotulo);
        return valor.isEmpty() ? null : valor;
    }

    public Integer lerInteiroOpcional(String rotulo) {
        while (true) {
            String valor = lerTexto(rotulo);
            if (valor.isEmpty()) {
                return null;
            }
            try {
                return Integer.parseInt(valor);
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro ou deixe em branco.");
            }
        }
    }

    public Double lerDecimalOpcional(String rotulo) {
        while (true) {
            String valor = lerTexto(rotulo);
            if (valor.isEmpty()) {
                return null;
            }
            try {
                return Double.parseDouble(valor.replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("Digite um número (ex.: 50.0) ou deixe em branco.");
            }
        }
    }

    public boolean confirmar(String pergunta) {
        String resposta = lerTexto(pergunta + " (s/n)");
        return resposta.equalsIgnoreCase("s");
    }
}
