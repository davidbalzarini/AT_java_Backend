package br.edu.infnet.oficinas.model;

import io.javalin.openapi.OpenApiExample;

public class Oficina {

    @OpenApiExample("1")
    private Long id;

    @OpenApiExample("Cerâmica para Iniciantes")
    private String nome;

    @OpenApiExample("Ana Souza")
    private String instrutor;

    @OpenApiExample("2026-12-20")
    private String dataRealizacao;

    @OpenApiExample("Artes Manuais")
    private String categoria;

    @OpenApiExample("Sala 3")
    private String local;

    @OpenApiExample("Introdução à modelagem em argila")
    private String descricao;

    @OpenApiExample("12")
    private Integer classificacaoEtaria;

    @OpenApiExample("50.0")
    private Double valorInscricao;

    @OpenApiExample("ABERTA")
    private String status;

    public Oficina() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getInstrutor() { return instrutor; }
    public void setInstrutor(String instrutor) { this.instrutor = instrutor; }

    public String getDataRealizacao() { return dataRealizacao; }
    public void setDataRealizacao(String dataRealizacao) { this.dataRealizacao = dataRealizacao; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public String getLocal() { return local; }
    public void setLocal(String local) { this.local = local; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public Integer getClassificacaoEtaria() { return classificacaoEtaria; }
    public void setClassificacaoEtaria(Integer classificacaoEtaria) { this.classificacaoEtaria = classificacaoEtaria; }

    public Double getValorInscricao() { return valorInscricao; }
    public void setValorInscricao(Double valorInscricao) { this.valorInscricao = valorInscricao; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}