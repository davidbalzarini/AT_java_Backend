package br.edu.infnet.oficinas.doubles;

import br.edu.infnet.oficinas.model.Oficina;
import br.edu.infnet.oficinas.repository.OficinaRepository;
import java.util.*;

public class FakeOficinaRepository implements OficinaRepository {
    private final List<Oficina> dados = new ArrayList<>();
    private long proximoId = 1;

    @Override
    public Oficina salvar(Oficina oficina) {
        oficina.setId(proximoId++);
        dados.add(oficina);
        return oficina;
    }

    @Override
    public List<Oficina> listarTodos() {
        return new ArrayList<>(dados);
    }

    @Override
    public Optional<Oficina> buscarPorId(Long id) {
        return dados.stream()
                .filter(o -> o.getId().equals(id))
                .findFirst();
    }

    @Override
    public Optional<Oficina> atualizar(Long id, Oficina oficina) {
        for (int i = 0; i < dados.size(); i++) {
            if (dados.get(i).getId().equals(id)) {
                oficina.setId(id);
                dados.set(i, oficina);
                return Optional.of(oficina);
            }
        }
        return Optional.empty();
    }

    @Override
    public boolean remover(Long id) {
        return dados.removeIf(o -> o.getId().equals(id));
    }

    public void limpar() { dados.clear(); }
}