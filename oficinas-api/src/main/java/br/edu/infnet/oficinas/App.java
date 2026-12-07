package br.edu.infnet.oficinas;

import br.edu.infnet.oficinas.controller.OficinaController;
import br.edu.infnet.oficinas.repository.OficinaRepository;
import br.edu.infnet.oficinas.repository.OficinaRepositoryEmMemoria;
import br.edu.infnet.oficinas.service.OficinaService;
import io.javalin.Javalin;
import io.javalin.openapi.plugin.OpenApiPlugin;
import io.javalin.openapi.plugin.swagger.SwaggerPlugin;

import static io.javalin.apibuilder.ApiBuilder.*;

public class App {

    public static Javalin create(OficinaRepository repositorio) {
        OficinaService service = new OficinaService(repositorio);
        OficinaController controller = new OficinaController(service);

        return Javalin.create(config -> {
            config.registerPlugin(new OpenApiPlugin(openApi ->
                    openApi.withDefinitionConfiguration((version, definition) ->
                            definition.info(info -> info.title("API Catálogo de Oficinas")))));
            config.registerPlugin(new SwaggerPlugin());
            config.routes.apiBuilder(() -> {
                path("oficinas", () -> {
                    get(controller::listar);
                    post(controller::criar);
                    path("{id}", () -> {
                        get(controller::buscarPorId);
                        put(controller::atualizar);
                        delete(controller::remover);
                    });
                });
            });
        });
    }

    public static void main(String[] args) {
        create(new OficinaRepositoryEmMemoria()).start(7000);
    }
}