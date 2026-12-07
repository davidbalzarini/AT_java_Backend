package br.edu.infnet.cliente.model;

public class OficinaDados {

    private final String nome;
    private final String instrutor;
    private final String dataRealizacao;
    private final String categoria;
    private final String local;
    private final String descricao;
    private final Integer classificacaoEtaria;
    private final Double valorInscricao;
    private final String status;

    public OficinaDados(String nome, String instrutor, String dataRealizacao, String categoria,
                        String local, String descricao, Integer classificacaoEtaria,
                        Double valorInscricao, String status) {
        this.nome = nome;
        this.instrutor = instrutor;
        this.dataRealizacao = dataRealizacao;
        this.categoria = categoria;
        this.local = local;
        this.descricao = descricao;
        this.classificacaoEtaria = classificacaoEtaria;
        this.valorInscricao = valorInscricao;
        this.status = status;
    }

    public static OficinaDados exemplo() {
        return new OficinaDados("Cerâmica para Iniciantes", "Ana Souza", "2026-12-20", "Artes Manuais",
                "Sala 3", "Introdução à modelagem em argila", 12, 50.0, "ABERTA");
    }

    public static OficinaDados exemploAtualizado() {
        return new OficinaDados("Cerâmica Avançada", "Ana Souza", "2026-12-20", "Artes Manuais",
                "Sala 3", "Técnicas avançadas de modelagem em argila", 14, 80.0, "ABERTA");
    }

    public String toJson() {
        return "{"
                + campo("nome", texto(nome)) + ","
                + campo("instrutor", texto(instrutor)) + ","
                + campo("dataRealizacao", texto(dataRealizacao)) + ","
                + campo("categoria", texto(categoria)) + ","
                + campo("local", texto(local)) + ","
                + campo("descricao", texto(descricao)) + ","
                + campo("classificacaoEtaria", numero(classificacaoEtaria)) + ","
                + campo("valorInscricao", numero(valorInscricao)) + ","
                + campo("status", texto(status))
                + "}";
    }

    private static String campo(String nome, String valor) {
        return "\"" + nome + "\":" + valor;
    }

    private static String texto(String valor) {
        if (valor == null) {
            return "null";
        }
        String escapado = valor.replace("\\", "\\\\").replace("\"", "\\\"");
        return "\"" + escapado + "\"";
    }

    private static String numero(Number valor) {
        return valor == null ? "null" : valor.toString();
    }
}
