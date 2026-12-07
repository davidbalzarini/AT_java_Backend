package br.edu.infnet.cliente.console;

import br.edu.infnet.cliente.http.OficinaHttpClient;
import br.edu.infnet.cliente.http.RespostaHttp;
import br.edu.infnet.cliente.model.OficinaDados;

import java.io.IOException;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class FluxoCompleto {

    private static final Pattern PADRAO_ID = Pattern.compile("\"id\"\\s*:\\s*(\\d+)");

    private final OficinaHttpClient cliente;
    private final ConsoleSaida saida;

    public FluxoCompleto(OficinaHttpClient cliente, ConsoleSaida saida) {
        this.cliente = cliente;
        this.saida = saida;
    }

    public void executar() throws IOException {
        String url = cliente.getBaseUrl();

        saida.titulo("1. POST: criar oficina");
        RespostaHttp criada = cliente.criar(OficinaDados.exemplo().toJson());
        saida.exibir("POST " + url, criada);

        Optional<String> id = extrairId(criada.corpo());
        if (id.isEmpty()) {
            saida.mensagem("Não foi possível obter o ID da oficina criada. Fluxo interrompido.");
            return;
        }

        saida.titulo("2. GET: listar oficinas");
        saida.exibir("GET " + url, cliente.listar());

        saida.titulo("3. GET: buscar oficina " + id.get());
        saida.exibir("GET " + url + "/" + id.get(), cliente.buscarPorId(id.get()));

        saida.titulo("4. PUT: atualizar oficina " + id.get());
        saida.exibir("PUT " + url + "/" + id.get(),
                cliente.atualizar(id.get(), OficinaDados.exemploAtualizado().toJson()));

        saida.titulo("5. DELETE: remover oficina " + id.get());
        saida.exibir("DELETE " + url + "/" + id.get(), cliente.remover(id.get()));

        saida.titulo("6. GET: confirmar remoção");
        saida.exibir("GET " + url + "/" + id.get(), cliente.buscarPorId(id.get()));
    }

    private Optional<String> extrairId(String json) {
        if (json == null) {
            return Optional.empty();
        }
        Matcher matcher = PADRAO_ID.matcher(json);
        return matcher.find() ? Optional.of(matcher.group(1)) : Optional.empty();
    }
}
