package br.edu.infnet.oficinas.service;

import br.edu.infnet.oficinas.exception.DadosInvalidosException;
import br.edu.infnet.oficinas.exception.OficinaNaoEncontradaException;
import br.edu.infnet.oficinas.model.Oficina;
import br.edu.infnet.oficinas.repository.OficinaRepository;

import java.util.List;

public class OficinaService {

    private final OficinaRepository repositorio;

    public OficinaService(OficinaRepository repositorio) {
        this.repositorio = repositorio;
    }

    private void validar(Oficina oficina){
        if(oficina.getNome() == null || oficina.getNome().isBlank()){
            throw new DadosInvalidosException("nome é obrigatório");
        }
        if (oficina.getValorInscricao() == null || oficina.getValorInscricao() < 0){
            throw new DadosInvalidosException("Valor não pode ser negativo");
        }
    }

    public Oficina criar(Oficina oficina) {
        validar(oficina);
        return repositorio.salvar(oficina);
    }

    public Oficina buscarPorId(Long id){
        return repositorio.buscarPorId(id)
                .orElseThrow(() -> new OficinaNaoEncontradaException(id));
    }

    public Oficina atualizar(Long id, Oficina oficina) {
        validar(oficina);
        return repositorio.atualizar(id, oficina)
                .orElseThrow(() -> new OficinaNaoEncontradaException(id));
    }

    public void remover(Long id) {
        if (!repositorio.remover(id)) {
            throw new OficinaNaoEncontradaException(id);
        }
    }

    public List<Oficina> listar() {
        return repositorio.listarTodos();
    }
}