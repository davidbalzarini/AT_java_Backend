package br.edu.infnet.oficinas.repository;

import br.edu.infnet.oficinas.model.Oficina;
import java.util.List;
import java.util.Optional;

public interface OficinaRepository {
    Oficina salvar(Oficina oficina);
    List<Oficina> listarTodos();
    Optional<Oficina> buscarPorId(Long id);
    Optional<Oficina> atualizar(Long id, Oficina oficina);
    boolean remover(Long id);
}