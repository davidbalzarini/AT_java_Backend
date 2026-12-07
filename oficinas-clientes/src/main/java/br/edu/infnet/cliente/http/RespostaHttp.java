package br.edu.infnet.cliente.http;

public record RespostaHttp(int status, String corpo) {

    public boolean temCorpo() {
        return corpo != null && !corpo.isBlank();
    }
}
