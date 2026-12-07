package br.edu.infnet.oficinas.controller;

import br.edu.infnet.oficinas.exception.DadosInvalidosException;
import br.edu.infnet.oficinas.exception.ErroResposta;
import br.edu.infnet.oficinas.exception.OficinaNaoEncontradaException;
import br.edu.infnet.oficinas.model.Oficina;
import br.edu.infnet.oficinas.service.OficinaService;
import io.javalin.http.Context;
import io.javalin.openapi.HttpMethod;
import io.javalin.openapi.*;

import java.util.Map;

public class OficinaController {

    private final OficinaService service;

    public OficinaController(OficinaService service) {
        this.service = service;
    }

    @OpenApi(path = "/oficinas", methods = HttpMethod.GET, tags = "Oficinas",
            summary = "Lista todas as oficinas",
            responses = @OpenApiResponse(status = "200", description = "Lista de oficinas (vazia se não houver)",
                    content = @OpenApiContent(from = Oficina[].class)))
    public void listar(Context ctx) {
        ctx.status(200);
        ctx.json(service.listar());
    }

    @OpenApi(path = "/oficinas/{id}", methods = HttpMethod.GET, tags = "Oficinas",
            summary = "Busca uma oficina pelo ID",
            pathParams = @OpenApiParam(name = "id", type = Long.class, required = true, description = "ID da oficina"),
            responses = {
                    @OpenApiResponse(status = "200", content = @OpenApiContent(from = Oficina.class)),
                    @OpenApiResponse(status = "400", description = "ID inválido", content = @OpenApiContent(from = ErroResposta.class)),
                    @OpenApiResponse(status = "404", description = "Oficina não encontrada", content = @OpenApiContent(from = ErroResposta.class))
            })
    public void buscarPorId(Context ctx) {
        try {
            Oficina oficina = service.buscarPorId(lerId(ctx));
            ctx.status(200);
            ctx.json(oficina);
        } catch (DadosInvalidosException e) {
            responderErro(ctx, 400, e.getMessage());
        } catch (OficinaNaoEncontradaException e) {
            responderErro(ctx, 404, e.getMessage());
        }
    }

    @OpenApi(path = "/oficinas", methods = HttpMethod.POST, tags = "Oficinas",
            summary = "Cria uma oficina",
            description = "O ID é gerado pelo sistema. Se enviado no corpo, é ignorado.",
            requestBody = @OpenApiRequestBody(required = true, content = @OpenApiContent(from = Oficina.class)),
            responses = {
                    @OpenApiResponse(status = "201", description = "Oficina criada", content = @OpenApiContent(from = Oficina.class)),
                    @OpenApiResponse(status = "400", description = "Dados inválidos", content = @OpenApiContent(from = ErroResposta.class))
            })
    public void criar(Context ctx) {
        try {
            Oficina criada = service.criar(lerCorpo(ctx));
            ctx.status(201);
            ctx.json(criada);
        } catch (DadosInvalidosException e) {
            responderErro(ctx, 400, e.getMessage());
        }
    }

    @OpenApi(path = "/oficinas/{id}", methods = HttpMethod.PUT, tags = "Oficinas",
            summary = "Atualiza uma oficina",
            pathParams = @OpenApiParam(name = "id", type = Long.class, required = true, description = "ID da oficina"),
            requestBody = @OpenApiRequestBody(required = true, content = @OpenApiContent(from = Oficina.class)),
            responses = {
                    @OpenApiResponse(status = "200", description = "Oficina atualizada", content = @OpenApiContent(from = Oficina.class)),
                    @OpenApiResponse(status = "400", description = "Dados ou ID inválidos", content = @OpenApiContent(from = ErroResposta.class)),
                    @OpenApiResponse(status = "404", description = "Oficina não encontrada", content = @OpenApiContent(from = ErroResposta.class))
            })
    public void atualizar(Context ctx) {
        try {
            Oficina atualizada = service.atualizar(lerId(ctx), lerCorpo(ctx));
            ctx.status(200);
            ctx.json(atualizada);
        } catch (DadosInvalidosException e) {
            responderErro(ctx, 400, e.getMessage());
        } catch (OficinaNaoEncontradaException e) {
            responderErro(ctx, 404, e.getMessage());
        }
    }

    @OpenApi(path = "/oficinas/{id}", methods = HttpMethod.DELETE, tags = "Oficinas",
            summary = "Remove uma oficina",
            pathParams = @OpenApiParam(name = "id", type = Long.class, required = true, description = "ID da oficina"),
            responses = {
                    @OpenApiResponse(status = "204", description = "Removida com sucesso"),
                    @OpenApiResponse(status = "400", description = "ID inválido", content = @OpenApiContent(from = ErroResposta.class)),
                    @OpenApiResponse(status = "404", description = "Oficina não encontrada", content = @OpenApiContent(from = ErroResposta.class))
            })
    public void remover(Context ctx) {
        try {
            service.remover(lerId(ctx));
            ctx.status(204);
        } catch (DadosInvalidosException e) {
            responderErro(ctx, 400, e.getMessage());
        } catch (OficinaNaoEncontradaException e) {
            responderErro(ctx, 404, e.getMessage());
        }
    }

    private Long lerId(Context ctx) {
        try {
            return Long.parseLong(ctx.pathParam("id"));
        } catch (NumberFormatException e) {
            throw new DadosInvalidosException("ID inválido: " + ctx.pathParam("id"));
        }
    }

    private Oficina lerCorpo(Context ctx) {
        try {
            return ctx.bodyAsClass(Oficina.class);
        } catch (Exception e) {
            throw new DadosInvalidosException("JSON inválido");
        }
    }

    private void responderErro(Context ctx, int status, String mensagem) {
        ctx.status(status);
        ctx.json(new ErroResposta(mensagem));
    }
}