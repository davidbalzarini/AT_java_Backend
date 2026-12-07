package br.edu.infnet.oficinas.controller;

import br.edu.infnet.oficinas.doubles.FakeOficinaRepository;
import br.edu.infnet.oficinas.fixtures.OficinaFixtures;
import br.edu.infnet.oficinas.model.Oficina;
import br.edu.infnet.oficinas.service.OficinaService;
import io.javalin.http.Context;
import org.junit.jupiter.api.*;
import org.mockito.ArgumentCaptor;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class OficinaControllerTest {

    private FakeOficinaRepository repositorio;
    private OficinaController controller;
    private Context ctx;

    @BeforeEach
    void preparar() {
        repositorio = new FakeOficinaRepository();
        controller = new OficinaController(new OficinaService(repositorio));
        ctx = mock(Context.class);
    }

    @AfterEach
    void limpar() {
        repositorio.limpar();
    }

    @Test
    void deveRetornar200_quandoCatalogoVazio(){
        controller.listar(ctx);

        verify(ctx).status(200);

        ArgumentCaptor<Object> enviado = ArgumentCaptor.forClass(Object.class);
        verify(ctx).json(enviado.capture());
        assertTrue(((java.util.List<?>) enviado.getValue()).isEmpty());


    }

    @Test
    void deveRetornar201_quandoCriarOficinaValida() {
        when(ctx.bodyAsClass(Oficina.class)).thenReturn(OficinaFixtures.oficinaValida());

        controller.criar(ctx);

        verify(ctx).status(201);
        assertEquals(1, repositorio.listarTodos().size());
    }

    @Test
    void deveRetornar400_quandoCriarSemNome() {
        Oficina semNome = OficinaFixtures.oficinaValida();
        semNome.setNome("");
        when(ctx.bodyAsClass(Oficina.class)).thenReturn(semNome);

        controller.criar(ctx);

        verify(ctx).status(400);
        assertTrue(repositorio.listarTodos().isEmpty());
    }

    @Test
    void deveRetornar200_quandoBuscarIdExistente() {
        repositorio.salvar(OficinaFixtures.oficinaValida());
        when(ctx.pathParam("id")).thenReturn("1");

        controller.buscarPorId(ctx);

        verify(ctx).status(200);

        ArgumentCaptor<Oficina> enviado = ArgumentCaptor.forClass(Oficina.class);
        verify(ctx).json(enviado.capture());
        assertEquals("Cerâmica para Iniciantes", enviado.getValue().getNome());
    }

    @Test
    void deveRetornar404_quandoBuscarIdInexistente(){
        repositorio.salvar(OficinaFixtures.oficinaValida());
        when(ctx.pathParam("id")).thenReturn("99");

        controller.buscarPorId(ctx);

        verify(ctx).status(404);
    }

    @Test
    void deveRetornar200_quandoListarComItens(){
        repositorio.salvar(OficinaFixtures.oficinaValida());

        controller.listar(ctx);

        verify(ctx).status(200);

        ArgumentCaptor<Object> enviado = ArgumentCaptor.forClass(Object.class);
        verify(ctx).json(enviado.capture());
        assertFalse(((java.util.List<?>) enviado.getValue()).isEmpty());
    }

    @Test
    void deveRetornar200_quandoAtualizarExistente(){
        repositorio.salvar(OficinaFixtures.oficinaValida());

        Oficina novosDados = OficinaFixtures.oficinaValida();
        novosDados.setNome("Ceramica avancada");
        when(ctx.pathParam("id")).thenReturn("1");
        when(ctx.bodyAsClass(Oficina.class)).thenReturn(novosDados);

        controller.atualizar(ctx);

        verify(ctx).status(200);

        assertEquals("Ceramica avancada", repositorio.buscarPorId(1L).get().getNome());


    }

    @Test
    void deveRetornar404_quandoAtualizarInexistente(){
        when(ctx.pathParam("id")).thenReturn("99");
        when(ctx.bodyAsClass(Oficina.class)).thenReturn(OficinaFixtures.oficinaValida());
        controller.atualizar(ctx);

        verify(ctx).status(404);
    }



    @Test
    void deveRetornar204_quandoRemoverExistente(){
        repositorio.salvar(OficinaFixtures.oficinaValida());
        when(ctx.pathParam("id")).thenReturn("1");

        controller.remover(ctx);

        verify(ctx).status(204);
        assertTrue(repositorio.listarTodos().isEmpty());
    }

    @Test
    void deveRetornar404_quandoRemoverInexistente(){
        repositorio.salvar(OficinaFixtures.oficinaValida());
        when(ctx.pathParam("id")).thenReturn("2");

        controller.remover(ctx);

        verify(ctx).status(404);
    }

    @Test
    void deveRetornar400_quandoIdNaoNumerico(){
        when(ctx.pathParam("id")).thenReturn("abc");

        controller.buscarPorId(ctx);

        verify(ctx).status(400);
    }

}