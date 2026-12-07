# Catálogo de Oficinas Culturais — DR3 AT
David Balzarini Pereira

## Estrutura
- `oficinas-api/` — API REST com Javalin (Controller → Service → Repository) e testes JUnit
- `oficinas-clientes/` — Cliente Java com HttpURLConnection e menu interativo no console
- `prints/` — Capturas de tela

## Como executar
1. Abra `oficinas-api` no IntelliJ e rode `br.edu.infnet.oficinas.App`
    - A API sobe na porta **7000** (a 7070 conflitava com o AnyDesk na minha máquina)
2. Com a API rodando, abra `oficinas-clientes` e rode `br.edu.infnet.cliente.ClienteApp`
3. Testes: em `oficinas-api`, botão direito em `src/test/java` → Run 'All Tests'

## Cliente (oficinas-clientes)
Menu interativo no console:

| Opção | Operação |
|---|---|
| 1 | Listar oficinas (GET) |
| 2 | Buscar oficina por ID (GET) |
| 3 | Cadastrar oficina (POST) |
| 4 | Atualizar oficina (PUT) |
| 5 | Remover oficina (DELETE) |
| 6 | Fluxo completo: POST → GET → GET/{id} → PUT → DELETE → GET (confirma a remoção com 404) |
| 0 | Sair |

- Em cada operação, o console mostra a requisição, o código HTTP e o corpo da resposta.
- No cadastro e na atualização, é possível usar dados de exemplo ou digitar os campos.
- A opção 6 usa o ID retornado na criação para as operações seguintes.

Organização das classes:
- `ClienteApp` — ponto de entrada (`main`)
- `http/OficinaHttpClient` — requisições com HttpURLConnection
- `http/RespostaHttp` — status e corpo da resposta
- `model/OficinaDados` — dados da oficina e conversão para JSON
- `console/Menu`, `LeitorConsole`, `ConsoleSaida`, `FluxoCompleto` — interação com o usuário

## Documentação da API
- Swagger UI: http://localhost:7000/swagger
- Documento OpenAPI (JSON): http://localhost:7000/openapi?v=default

## Endpoints
| Método | Rota | Sucesso | Erros |
|---|---|---|---|
| GET | /oficinas | 200 | — |
| POST | /oficinas | 201 | 400 |
| GET | /oficinas/{id} | 200 | 400, 404 |
| PUT | /oficinas/{id} | 200 | 400, 404 |
| DELETE | /oficinas/{id} | 204 | 400, 404 |

## Consulta pela linha de comando
    curl -i http://localhost:7000/oficinas

## Exemplo de JSON (POST/PUT)
    {
      "nome": "Cerâmica para Iniciantes",
      "instrutor": "Ana Souza",
      "dataRealizacao": "2026-12-20",
      "categoria": "Artes Manuais",
      "local": "Sala 3",
      "descricao": "Introdução à modelagem em argila",
      "classificacaoEtaria": 12,
      "valorInscricao": 50.0,
      "status": "ABERTA"
    }
O `id` é gerado pelo sistema e não deve ser enviado na criação.

## Testes
- Service: Fake do repositório + um Mock (verify da interação)
- Controller: Stub do `Context` (Mockito), verificando os status HTTP
- Organização: preparação (`@BeforeEach` + `OficinaFixtures`), execução, verificação e limpeza (`@AfterEach`)

## Prints
- `testes.png` — execução dos 17 testes (JUnit)
- `swagger.png` — Swagger UI com os endpoints
- `swagger-post.png` — requisição POST executada pelo Swagger
- `openapi.png` — documento OpenAPI
- `cliente.png` — execução do cliente
- `curl.png` — listagem pela linha de comando
