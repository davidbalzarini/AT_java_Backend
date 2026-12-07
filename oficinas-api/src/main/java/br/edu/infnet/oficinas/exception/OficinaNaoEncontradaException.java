package br.edu.infnet.oficinas.exception;

public class OficinaNaoEncontradaException extends RuntimeException {
    public OficinaNaoEncontradaException(Long id) {
        super("Oficina " + id + " não encontrada");
    }
}