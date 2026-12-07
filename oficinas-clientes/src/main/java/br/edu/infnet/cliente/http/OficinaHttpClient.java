package br.edu.infnet.cliente.http;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class OficinaHttpClient {

    private final String baseUrl;

    public OficinaHttpClient(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public String getBaseUrl() {
        return baseUrl;
    }

    public RespostaHttp listar() throws IOException {
        return enviar("GET", baseUrl, null);
    }

    public RespostaHttp buscarPorId(String id) throws IOException {
        return enviar("GET", urlComId(id), null);
    }

    public RespostaHttp criar(String json) throws IOException {
        return enviar("POST", baseUrl, json);
    }

    public RespostaHttp atualizar(String id, String json) throws IOException {
        return enviar("PUT", urlComId(id), json);
    }

    public RespostaHttp remover(String id) throws IOException {
        return enviar("DELETE", urlComId(id), null);
    }

    private String urlComId(String id) {
        return baseUrl + "/" + URLEncoder.encode(id, StandardCharsets.UTF_8);
    }

    private RespostaHttp enviar(String metodo, String url, String corpoJson) throws IOException {
        HttpURLConnection conexao = (HttpURLConnection) URI.create(url).toURL().openConnection();
        try {
            conexao.setRequestMethod(metodo);
            conexao.setRequestProperty("Accept", "application/json");

            if (corpoJson != null) {
                conexao.setDoOutput(true);
                conexao.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
                try (OutputStream saida = conexao.getOutputStream()) {
                    saida.write(corpoJson.getBytes(StandardCharsets.UTF_8));
                }
            }

            int status = conexao.getResponseCode();
            return new RespostaHttp(status, lerCorpo(conexao, status));
        } finally {
            conexao.disconnect();
        }
    }

    private String lerCorpo(HttpURLConnection conexao, int status) throws IOException {
        InputStream entrada = status >= 400 ? conexao.getErrorStream() : conexao.getInputStream();
        if (entrada == null) {
            return "";
        }
        try (entrada) {
            return new String(entrada.readAllBytes(), StandardCharsets.UTF_8);
        }
    }
}
