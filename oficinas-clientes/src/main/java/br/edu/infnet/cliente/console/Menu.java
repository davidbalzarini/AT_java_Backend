package br.edu.infnet.cliente.console;

import br.edu.infnet.cliente.http.OficinaHttpClient;
import br.edu.infnet.cliente.model.OficinaDados;

import java.io.IOException;

public class Menu {

    private final OficinaHttpClient cliente;
    private final LeitorConsole leitor;
    private final ConsoleSaida saida;
    private final FluxoCompleto fluxo;

    public Menu(OficinaHttpClient cliente, LeitorConsole leitor, ConsoleSaida saida, FluxoCompleto fluxo) {
        this.cliente = cliente;
        this.leitor = leitor;
        this.saida = saida;
        this.fluxo = fluxo;
    }

    public void iniciar() {
        saida.mensagem("Cliente do Catálogo de Oficinas - API em " + cliente.getBaseUrl());

        boolean continuar = true;
        while (continuar) {
            exibirOpcoes();
            String opcao = leitor.lerTexto("Escolha uma opção");
            try {
                continuar = executar(opcao);
            } catch (IOException e) {
                saida.mensagem("Não foi possível conectar à API em " + cliente.getBaseUrl()
                        + ". Verifique se ela está rodando.");
            }
        }
        saida.mensagem("Encerrando o cliente.");
    }

    private void exibirOpcoes() {
        saida.titulo("MENU");
        saida.mensagem("1 - Listar oficinas (GET)");
        saida.mensagem("2 - Buscar oficina por ID (GET)");
        saida.mensagem("3 - Cadastrar oficina (POST)");
        saida.mensagem("4 - Atualizar oficina (PUT)");
        saida.mensagem("5 - Remover oficina (DELETE)");
        saida.mensagem("6 - Executar fluxo completo (POST -> GET -> GET/{id} -> PUT -> DELETE)");
        saida.mensagem("0 - Sair");
    }

    private boolean executar(String opcao) throws IOException {
        switch (opcao) {
            case "1" -> listar();
            case "2" -> buscar();
            case "3" -> cadastrar();
            case "4" -> atualizar();
            case "5" -> remover();
            case "6" -> fluxo.executar();
            case "0" -> {
                return false;
            }
            default -> saida.mensagem("Opção inválida.");
        }
        return true;
    }

    private void listar() throws IOException {
        saida.titulo("Listar oficinas");
        saida.exibir("GET " + cliente.getBaseUrl(), cliente.listar());
    }

    private void buscar() throws IOException {
        saida.titulo("Buscar oficina");
        String id = leitor.lerTexto("ID da oficina");
        saida.exibir("GET " + cliente.getBaseUrl() + "/" + id, cliente.buscarPorId(id));
    }

    private void cadastrar() throws IOException {
        saida.titulo("Cadastrar oficina");
        OficinaDados dados = lerDados();
        saida.exibir("POST " + cliente.getBaseUrl(), cliente.criar(dados.toJson()));
    }

    private void atualizar() throws IOException {
        saida.titulo("Atualizar oficina");
        String id = leitor.lerTexto("ID da oficina");
        OficinaDados dados = lerDados();
        saida.exibir("PUT " + cliente.getBaseUrl() + "/" + id, cliente.atualizar(id, dados.toJson()));
    }

    private void remover() throws IOException {
        saida.titulo("Remover oficina");
        String id = leitor.lerTexto("ID da oficina");
        saida.exibir("DELETE " + cliente.getBaseUrl() + "/" + id, cliente.remover(id));
    }

    private OficinaDados lerDados() {
        if (leitor.confirmar("Usar dados de exemplo?")) {
            return OficinaDados.exemplo();
        }
        return new OficinaDados(
                leitor.lerTextoOpcional("Nome"),
                leitor.lerTextoOpcional("Instrutor"),
                leitor.lerTextoOpcional("Data de realização (AAAA-MM-DD)"),
                leitor.lerTextoOpcional("Categoria"),
                leitor.lerTextoOpcional("Local"),
                leitor.lerTextoOpcional("Descrição"),
                leitor.lerInteiroOpcional("Classificação etária"),
                leitor.lerDecimalOpcional("Valor da inscrição"),
                leitor.lerTextoOpcional("Status (ex.: ABERTA)"));
    }
}
