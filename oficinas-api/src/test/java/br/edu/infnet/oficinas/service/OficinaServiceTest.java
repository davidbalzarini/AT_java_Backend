package br.edu.infnet.oficinas.service;

import br.edu.infnet.oficinas.doubles.FakeOficinaRepository;
import br.edu.infnet.oficinas.exception.DadosInvalidosException;
import br.edu.infnet.oficinas.exception.OficinaNaoEncontradaException;
import br.edu.infnet.oficinas.fixtures.OficinaFixtures;
import br.edu.infnet.oficinas.model.Oficina;
import br.edu.infnet.oficinas.repository.OficinaRepository;
import org.junit.jupiter.api.*;
import static org.mockito.Mockito.*;

import static org.junit.jupiter.api.Assertions.*;

class OficinaServiceTest {

    private FakeOficinaRepository repositorio;
    private OficinaService service;

    @BeforeEach                       // PREPARAÇÃO comum: roda antes de CADA teste
    void preparar() {
        repositorio = new FakeOficinaRepository();
        service = new OficinaService(repositorio);   // injeção pelo construtor
    }

    @AfterEach                        // LIMPEZA: roda depois de CADA teste
    void limpar() {
        repositorio.limpar();
    }

    @Test
    void deveGerarIdESalvar_quandoCriarOficinaValida() {
        // Arrange (preparação específica deste teste)
        Oficina nova = OficinaFixtures.oficinaValida();

        // Act (execução)
        Oficina criada = service.criar(nova);

        // Assert (verificação)
        assertNotNull(criada.getId());
        assertEquals("Cerâmica para Iniciantes", criada.getNome());
        assertEquals(1, repositorio.listarTodos().size());
    }

    @Test
    void deveLancarDadosInvalidos_quandoNomeVazio(){
        Oficina nova = OficinaFixtures.oficinaValida();
        nova.setNome("");
        DadosInvalidosException erro = assertThrows(DadosInvalidosException.class, () -> service.criar(nova));
        assertEquals("nome é obrigatório", erro.getMessage());
        assertTrue(repositorio.listarTodos().isEmpty());
    }

    @Test
    void deveLancarDadosInvalidos_quandoValorNegativo(){
        Oficina of = OficinaFixtures.oficinaValida();
        of.setValorInscricao(-10.0);

        DadosInvalidosException erro = assertThrows(
                DadosInvalidosException.class, () -> service.criar(of)
        );
        assertEquals("Valor não pode ser negativo", erro.getMessage());
        assertTrue(repositorio.listarTodos().isEmpty());
    }

    @Test
    void deveRetornarOficina_quandoBuscarIdExistente(){
        Oficina of = OficinaFixtures.oficinaValida();
        Oficina criada = service.criar(of);
        Oficina encontrada = service.buscarPorId(criada.getId());
        assertEquals(criada.getNome(), encontrada.getNome());
        assertEquals(criada.getId(), encontrada.getId());
    }

    @Test
    void deveLancarNaoEncontrada_quandoBuscarIdInexistente(){
        Oficina of = OficinaFixtures.oficinaValida();
        service.criar(of);

        OficinaNaoEncontradaException erro = assertThrows(
                OficinaNaoEncontradaException.class, () -> service.buscarPorId(-12L)
        );

        assertEquals("Oficina -12 não encontrada", erro.getMessage());
    }

    @Test
    void deveChamarRepositorioParaRemover_quandoIdExistente() {
        OficinaRepository repoMock = mock(OficinaRepository.class);
        when(repoMock.remover(1L)).thenReturn(true);
        OficinaService serviceComMock = new OficinaService(repoMock);

        serviceComMock.remover(1L);

        verify(repoMock).remover(1L);
    }
}