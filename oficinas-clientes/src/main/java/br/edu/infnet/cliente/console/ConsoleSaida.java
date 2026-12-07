package br.edu.infnet.cliente.console;

import br.edu.infnet.cliente.http.RespostaHttp;

public class ConsoleSaida {

    public void titulo(String texto) {
        System.out.println();
        System.out.println("===== " + texto + " =====");
    }

    public void exibir(String requisicao, RespostaHttp resposta) {
        System.out.println(requisicao);
        System.out.println("Status: " + resposta.status());
        System.out.println("Resposta: " + (resposta.temCorpo() ? resposta.corpo() : "(sem corpo)"));
    }

    public void mensagem(String texto) {
        System.out.println(texto);
    }
}
