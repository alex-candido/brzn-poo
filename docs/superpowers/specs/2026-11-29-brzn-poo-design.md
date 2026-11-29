# BRZN POO: design

**Data:** 2026-11-29 · **Versão:** 2 · **Status:** aprovado (pelo desenvolvedor em 2026-11-29) · **Projeto:** `projects/brzn-poo`

> **v2:** o modelo passou a ser exatamente o do `brzn`, com Postgres + PostGIS + Flyway. As hierarquias inventadas da v1 (`Match`/`Fight`/`Race`, `Bar`/`SportsBar`/`Restaurant`, `Address`/`GeoPoint`, `SearchOrigin`) foram descartadas. Os critérios de POO do trabalho ficam para uma **fase 2**, resolvidos com os padrões que o `brzn` já usa e sem quebrar o modelo.

## 1. Intenção

Trabalho final da disciplina **SMD0017 · Programação Orientada a Objetos**. É uma versão simplificada do BRZN (`projects/brzn`), a plataforma que conecta torcedores a bares que transmitem jogos ao vivo.

**Fase 1 (este design):** construir o produto simplificado seguindo à risca o padrão de desenvolvimento do `brzn`: as mesmas entidades, convenções, stack e organização.

**Fase 2 (depois):** cobrir os critérios de POO do enunciado (heranças, interfaces, polimorfismo, static, associações, diagrama e manual) usando os padrões do próprio `brzn` (classes base em `model/support`, `Archivable`, hierarquia de exceções, adaptadores como o `SportsDataProvider`), **sem criar entidades artificiais**.

A equipe entrega este projeto completo, e depois reimplementa por conta própria, como foi combinado com o professor.

## 2. Objetivos, não objetivos e antiobjetivos

**Objetivos**
- Ser um monolito Spring Boot com páginas Pug no estilo do BRZN e do FANZO, rodando inteiro em Docker com `docker compose up --build`.
- Usar as mesmas entidades, tabelas e convenções do `brzn`.

**Não objetivos**
- Contas e login, permissões, moderação de contas, `OrganizationMember`, área do cliente (`/app`) e área admin (`/admin`).
- Sync com a API-Sports (`TrackedCompetition`, `SyncRun`, `client/`), curadoria (`EventCuration`) e geocoding (ViaCEP/Nominatim).

**Antiobjetivos**
- Entidades que não representam um conceito real (subclasses por esporte ou por tipo de local).
- Divergir do `brzn` em nome, tabela, coluna ou convenção sem um motivo registrado.

## 3. Stack (igual ao `brzn`, sem as partes de fora do recorte)

| Peça | Versão / artefato |
|---|---|
| Java | 25 |
| Spring Boot | 4.1.2 |
| Web | `spring-boot-starter-webmvc` |
| Persistência | `spring-boot-starter-data-jpa`, `hibernate-spatial`, `postgresql` |
| Migrations | `spring-boot-starter-flyway`, `flyway-database-postgresql` |
| Validação | `spring-boot-starter-validation` |
| Documentação | `springdoc-openapi-starter-webmvc-ui` 3.2.0 |
| Templates | `de.neuland-bfi:spring-pug4j` 3.6.0 |
| Testes | `spring-boot-starter-webmvc-test`, `spring-boot-starter-data-jpa-test`, `spring-boot-starter-flyway-test` |
| Banco | `postgis/postgis:16-3.5` (Docker) |
| Front | Tailwind (Play CDN), HTMX, MapLibre GL JS, Lucide e tiles do OpenFreeMap, todos via CDN com versão fixa |

## 4. Convenções do `brzn` (seguidas sem adaptação, salvo onde indicado)

- Pacote raiz `br.com.brzn`, por camada: `config/`, `controller/` (`api/`, `web/`, `support/`), `dto/`, `model/` (`support/`), `repository/`, `service/` (`support/`) e `exception/`.
- Fluxo controller → service → repository. A regra de negócio fica no service. Entidades nunca saem pela API nem chegam ao template: só DTOs `record`.
- Identificadores (D16): PK `bigint` identity, nunca exposto. `public_id` UUID v7 em `organization` e `venue`. `slug` nos catálogos e nas páginas. `code` de 8 caracteres (Base32 Crockford) no evento.
- Bases em `model/support`: `BaseEntity` → `TimestampedEntity` (auditing) → `PublicEntity`, e a interface `Archivable`. Copiadas do `brzn`.
- Schema **só por migration Flyway** (`V{n}__descricao.sql`), com `ddl-auto=validate`. Dados de referência (esportes, comodidades) entram por migration de seed; dados de desenvolvimento entram pelo `config/DevSeeder`.
- Erros: `BusinessException` (422) / `BusinessException.conflict` (409) / `NotFoundException` (404), com textos em `messages.properties`, `ApiExceptionHandler` devolvendo `ProblemDetail` e páginas de erro em Pug.
- Swagger com `@Tag` e `@Operation` em pt-BR. Rotas da API com `ApiPaths.API` (`/api/v1`).
- Código, rotas, parâmetros, tabelas e templates em inglês. Textos de UI e docs em pt-BR.
- `Instant` no domínio, exibido em `America/Sao_Paulo`. O "agora" vem de um bean `Clock`.
- Configuração por variáveis de ambiente, com padrões definidos no `docker-compose.yml`.

**Adaptações registradas:**
- Os campos de sync (`provider`, `external_id`, `logo_source_url`) e de geocoding (`place.provider`, `provider_place_id`) não existem, porque os dados vêm de seed.
- As migrations foram renumeradas a partir de `V1`, só com as tabelas do recorte, mas com o mesmo conteúdo das do `brzn`.
- Os testes de persistência rodam contra um Postgres/PostGIS do compose (serviço `db`, base `brzn_test`), e não por Testcontainers, porque os testes já rodam dentro de um container.
- O `SchemaAnnotationTest` (annotate) não entra.
- Os locais do seed já nascem `APPROVED`, porque não há moderação.

## 5. Modelo (o DER do `brzn`, recortado)

| Grupo | Entidades | Base |
|---|---|---|
| Catálogo esportivo | `Sport`, `Competition`, `Competitor`, `Event` | `Sport` → `BaseEntity`; os demais → `TimestampedEntity` |
| Operação | `Channel` + junção `event_broadcast` (`Event.channels`, `@ManyToMany`) | `BaseEntity` |
| Cliente | `Organization`, `Venue`, `Screening` | `Organization` e `Venue` → `PublicEntity` + `Archivable`; `Screening` → `BaseEntity` |
| Geografia | `Place` (`location` geography Point 4326) | `TimestampedEntity` |
| Taxonomia | `Amenity` + junção `venue_amenity` (`Venue.amenities`) | `BaseEntity` |

Enums: `CompetitorType`, `EventStatus`, `ChannelType`, `VenueType` (BAR, PUB, SPORTS_BAR, RESTAURANT, BREWERY, GYM, OTHER) e `VenueStatus`. Value object: `OpeningPeriod` (JSON em `venue.opening_hours`).

```mermaid
erDiagram
    SPORT ||--o{ COMPETITION : "tem"
    SPORT ||--o{ COMPETITOR : "tem"
    COMPETITION ||--o{ EVENT : "tem"
    COMPETITOR ||--o{ EVENT : "mandante / visitante"
    EVENT ||--o{ EVENT_BROADCAST : "passa em"
    CHANNEL ||--o{ EVENT_BROADCAST : "transmite"
    ORGANIZATION ||--o{ VENUE : "possui"
    PLACE ||--o{ VENUE : "abriga"
    VENUE ||--o{ VENUE_AMENITY : "oferece"
    AMENITY ||--o{ VENUE_AMENITY : ""
    VENUE ||--o{ SCREENING : "catálogo de exibição"
    EVENT ||--o{ SCREENING : "exibido em"
```

As colunas, restrições e índices são os das migrations V4–V10 e V12 do `brzn`, menos os campos de sync e geocoding. O seed de `sport` (futebol, mma, f1, basquete) e o de `amenity` (as 10 comodidades da V7 do `brzn`) são migrations.

**Regras de domínio** (do `brzn`):
- Um `Event` tem `title` **ou** mandante + visitante. O título de exibição é `title`, ou `"{home.name} x {away.name}"`.
- Só aparecem ao público os locais `APPROVED` e não arquivados (`Venue.isPublic()`).
- Só é possível adicionar ao catálogo um evento que ainda não começou (RN23). O mesmo evento não entra duas vezes no catálogo de um local.

## 6. Funcionalidades

### 6.1 Páginas (a home é o painel de jogos, como no BRZN)

| Rota | Página | Origem no `brzn` |
|---|---|---|
| `/` | **Painel de transmissões:** abas por esporte (`Sport.displayOrder`, só os visíveis e com jogos na janela), filtro Hoje · Amanhã · 5 dias seguintes, jogos agrupados por competição em ordem de horário, card com competição, horário, título, canais e "Ver bares", e a seção "Como funciona" | UC01 / spec 002 |
| `/events/{code}/{slug}` | **Onde assistir este jogo:** o jogo em destaque, a lista de locais públicos com o jogo no catálogo ordenada por distância, o mapa e os filtros de localização, tipo e comodidades | UC02 |
| `/venues` | **Locais por região**, sem jogo escolhido, com o próximo jogo de cada um | RF08 |
| `/venues/{slug}` | **Página do local:** dados, tipo, endereço, mapa, comodidades, horário e programação | UC03 |

- Cabeçalho com os links Jogos (`/`) e Bares (`/venues`).
- Parâmetros: `neighborhood` (lista fixa de bairros de Fortaleza com coordenadas), `lat`/`lng` ("usar minha localização"), `type` e `amenities`. Na home: `sport` (slug) e `day` (`today|tomorrow|YYYY-MM-DD`).
- Os filtros usam HTMX: a mesma URL, com o cabeçalho `HX-Request`, devolve só o fragmento. `hx-push-url` mantém a URL compartilhável.
- Sem localização informada, a origem é o centro de Fortaleza.
- **Distância e ordenação calculadas no PostGIS** (`ST_Distance` sobre `place.location`), como no `brzn`.
- Componentes como mixins Pug em `templates/components/`.

### 6.2 API REST (`/api/v1`)

| Método e rota | Função |
|---|---|
| `GET /api/v1/events?sport=&day=` | Painel |
| `GET /api/v1/venues?neighborhood=&lat=&lng=&type=&amenities=&event=` | Busca de locais |
| `GET /api/v1/venues/{slug}` | Página do local |
| `POST /api/v1/venues/{slug}/screenings` `{ eventCode }` | Adiciona um jogo ao catálogo de exibição |
| `DELETE /api/v1/venues/{slug}/screenings/{eventCode}` | Remove um jogo do catálogo |

Utilitários: `/swagger-ui.html`.

### 6.3 Regras de exibição
- O painel esconde eventos `POSTPONED`, `CANCELLED` e `FINISHED`. Um evento `LIVE` recebe o selo "Ao vivo".
- O "próximo jogo" de um local é o `Screening` com o menor `startsAt` entre os eventos visíveis que ainda não começaram ou estão `LIVE`.
- Horários exibidos em `America/Sao_Paulo`.

### 6.4 Dados de desenvolvimento (`DevSeeder`)
Uma organização por grupo de bares, cerca de 8 locais em Fortaleza (Aldeota, Meireles, Varjota, Benfica, Praia de Iracema, Centro), competições (Brasileirão, Copa do Brasil, UFC, Fórmula 1), competidores, cerca de 10 eventos relativos ao momento em que a aplicação sobe, canais (Globo, Premiere, SporTV, Band, Prime Video...) e um catálogo de exibição sobreposto. O seeder é idempotente.

## 7. Docker

- `docker-compose.yml` com os serviços:
  - `db`: `postgis/postgis:16-3.5`, com healthcheck;
  - `app`: a imagem final, depende do `db` saudável. Comando do manual: `docker compose up --build`;
  - `dev`: Maven com o código montado e os templates recarregados;
  - `test`: Maven rodando `mvn verify` contra o `db`, na base `brzn_test`.
- Os serviços Maven rodam com o usuário do host (`UID:GID`) e cache do Maven num volume.
- `Dockerfile` em dois estágios (Maven + JDK 25 → JRE 25).

## 8. Versionamento
Commits na `main` no padrão do `brzn` (Conventional Commits em pt-BR, com a etapa entre colchetes) e a tag `v1.0-entrega` no fim da fase 2.

## 9. Fase 2: critérios de POO (a definir depois da fase 1)
Direções já levantadas, todas usando padrões do `brzn`:
- **Herança:** `BaseEntity` → `TimestampedEntity` → `PublicEntity`, e a hierarquia de exceções de domínio.
- **Interfaces:** `Archivable` e um adaptador de dados esportivos (`SportsDataProvider`, com um provedor manual).
- **Static:** `PublicCode.generate()` e o fator de ponto geográfico do `Place`.
- **Associações:** as que o modelo já tem (`Venue` → `Place`, `Organization` → `Venue`, `Venue` ↔ `Amenity`, `Screening` → `Venue`/`Event`).
- **Diagrama de classes, README como manual e `EQUIPE.txt`.**

## 10. Achados técnicos (teste do Pug com Boot 4.1.2 e spring-pug4j 3.6.0)
- O `PugViewResolver` precisa ser declarado manualmente (`config/PugConfig`).
- Nos templates, use acesso por propriedade (`obj.name`), nunca chamada de método (`obj.name()`), que repete o primeiro valor dentro de loops.
- Os acentos saem como entidades HTML.
