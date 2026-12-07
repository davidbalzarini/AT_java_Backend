package br.edu.infnet.oficinas.exception;


public class ErroResposta {
    private final String erro;

    public ErroResposta(String erro) { this.erro = erro; }

    public String getErro() { return erro; }
}