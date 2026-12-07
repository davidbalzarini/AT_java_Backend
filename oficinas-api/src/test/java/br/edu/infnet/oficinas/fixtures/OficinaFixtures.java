package br.edu.infnet.oficinas.fixtures;

import br.edu.infnet.oficinas.model.Oficina;

public final class OficinaFixtures {
    private OficinaFixtures() {}

    public static Oficina oficinaValida() {
        Oficina o = new Oficina();
        o.setNome("Cerâmica para Iniciantes");
        o.setInstrutor("Ana Souza");
        o.setDataRealizacao("2026-12-20");
        o.setCategoria("Artes Manuais");
        o.setLocal("Sala 3");
        o.setDescricao("Introdução à modelagem em argila");
        o.setClassificacaoEtaria(12);
        o.setValorInscricao(50.0);
        o.setStatus("ABERTA");
        return o;
    }
}