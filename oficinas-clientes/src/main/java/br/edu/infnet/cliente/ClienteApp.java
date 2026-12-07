package br.edu.infnet.cliente;

import br.edu.infnet.cliente.console.ConsoleSaida;
import br.edu.infnet.cliente.console.FluxoCompleto;
import br.edu.infnet.cliente.console.LeitorConsole;
import br.edu.infnet.cliente.console.Menu;
import br.edu.infnet.cliente.http.OficinaHttpClient;

import java.util.Scanner;

public class ClienteApp {

    private static final String URL_PADRAO = "http://localhost:7000/oficinas";

    public static void main(String[] args) {
        String baseUrl = args.length > 0 ? args[0] : URL_PADRAO;

        OficinaHttpClient cliente = new OficinaHttpClient(baseUrl);
        LeitorConsole leitor = new LeitorConsole(new Scanner(System.in));
        ConsoleSaida saida = new ConsoleSaida();
        FluxoCompleto fluxo = new FluxoCompleto(cliente, saida);

        new Menu(cliente, leitor, saida, fluxo).iniciar();
    }
}
