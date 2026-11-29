# BRZN POO: design

**Data:** 2026-11-29 · **Status:** aprovado (pelo desenvolvedor em 2026-11-29) · **Projeto:** `projects/brzn-poo`

## 1. Intenção

Trabalho final da disciplina **SMD0017 · Programação Orientada a Objetos**. É uma versão simplificada do BRZN (`projects/brzn`), a plataforma que conecta torcedores a bares que transmitem jogos ao vivo.

O projeto existe para **tirar a nota máxima nos critérios de POO** do enunciado, num domínio real. Ele não reproduz o produto inteiro. Cada critério precisa ser cumprido de forma **genuína**: a herança e as interfaces têm que ser usadas de modo polimórfico para resolver algo do domínio.

A equipe entrega este projeto completo, e depois reimplementa por conta própria, como foi combinado com o professor.

### Critérios de avaliação (enunciado)

| Item | Pontos | Exigência |
|---|---|---|
| a | 2,0 | ≥ 7 classes |
| b | 2,0 | ≥ 3 heranças genuínas (subclasses usadas pela generalização) |
| c | 1,5 | ≥ 5 associações, incluindo ao menos 1 associação simples, 1 dependência, 1 agregação e 1 composição |
| d | 1,5 | 2 classes abstratas ou interfaces que abstraiam uma funcionalidade |
| e | 1,5 | ≥ 3 chamadas polimórficas |
| f | 1,5 | `public`, `protected` e `private` |
| g | 1,0 | ≥ 1 atributo estático e ≥ 1 método estático (o `main` não conta) |
| h | 1,0 | O diagrama de classes representa o código entregue |
| i | 1,0 | Manual de instruções claro e objetivo |

Entrega no SOLAR: um arquivo da equipe (nome, matrícula, papel e quem fez o quê), o diagrama de classes, o código-fonte e o manual.

## 2. Objetivos, não objetivos e antiobjetivos

**Objetivos**
- Ser um monolito Spring Boot que sobe com um único comando (`docker compose up --build`), com todo o ambiente em Docker, e tem páginas navegáveis no estilo do BRZN e do FANZO.
- Cumprir todos os critérios de a a i, com um mapeamento explícito de "critério → arquivo".
- Seguir os nomes e as convenções do `brzn` (`backend/CLAUDE.md`).

**Não objetivos**
- Login e contas, área do cliente (`/app`), área admin (`/admin`) e moderação de locais.
- Sync com provedor esportivo, curadoria de eventos e canais de TV.
- Postgres/PostGIS, Flyway e Testcontainers.
- Geocoding externo (ViaCEP/Nominatim), avaliações, reservas, fotos e planos.

**Antiobjetivos** (o que faria o projeto falhar, mesmo que funcione)
- Herança ou interface "decorativa", sem nenhum código que use o tipo base.
- Um diagrama que não bate com o código.
- Um manual que exija mais do que Docker + um comando, ou que dependa de internet ou de serviço externo para a demonstração (os CDNs de front são a única exceção aceita, ver §9).
- POO escondida pelo framework, ou seja, critérios que só existem graças a anotações do Spring.

## 3. Abordagens consideradas

| Abordagem | Prós | Contras | Decisão |
|---|---|---|---|
| Java puro em linha de comando, com dados em memória | Diagrama limpo e manual trivial | Fica longe do BRZN, e a equipe queria Spring | Descartada |
| **Monolito Spring Boot com telas renderizadas no servidor** | Um projeto e um comando. Reaproveita a stack e os nomes do `brzn`. Telas navegáveis | Exige cuidado para a POO não ficar escondida pelo framework | **Escolhida** |
| Spring Boot (API) + Nuxt separado | Mesma stack de front do `brzn` | Duas aplicações, Node/pnpm, CORS, manual frágil. Front não vale ponto | Descartada |

**Template engine:** Pug (`spring-pug4j`), escolhido pela equipe por ser parecido com o Slim. Thymeleaf e JTE foram considerados; o JTE fica como plano B. A viabilidade do Pug com o Boot 4 foi verificada num teste rápido (ver §8.3).

## 4. Stack

| Peça | Versão / artefato | Papel |
|---|---|---|
| Java | 25 | Igual ao `brzn` |
| Spring Boot | 4.1.2 (`spring-boot-starter-parent`) | Igual ao `brzn` |
| Maven Wrapper | `./mvnw` | Build sem Maven instalado |
| `spring-boot-starter-webmvc` | — | Controllers de página e de API, Tomcat embutido |
| `spring-boot-starter-data-jpa` | — | Hibernate e repositories |
| `spring-boot-starter-validation` | — | `@Valid` nos DTOs de entrada |
| `com.h2database:h2` | runtime | Banco em memória, com console em `/h2-console` |
| `springdoc-openapi-starter-webmvc-ui` | 3.2.0 | Swagger UI |
| `de.neuland-bfi:spring-pug4j` | 3.6.0 | Templates Pug |
| `spring-boot-starter-webmvc-test`, `spring-boot-starter-data-jpa-test` | test | JUnit 5, AssertJ, MockMvc, `@DataJpaTest` |
| Tailwind CSS (Play CDN), HTMX, MapLibre GL JS, Lucide | CDN, com versão fixa | Visual, filtros sem recarregar a página, mapa e ícones |
| OpenFreeMap | URL de tiles | Mapa base gratuito e sem chave |

Fica de fora do `brzn`: Security/OAuth2, Flyway, PostGIS/hibernate-spatial, Testcontainers, Datafaker, WireMock, Actuator e RestClient.

## 5. Convenções herdadas do `brzn`

- Pacote raiz `br.com.brzn`, organizado por camada: `config/`, `controller/` (com `controller/support/`), `dto/`, `model/` (com `model/support/`), `repository/`, `service/` (com `service/support/`) e `exception/`. Não se cria pacote vazio nem pacote `util`.
- Fluxo controller → service → repository. O controller nunca usa repository diretamente. A regra de negócio fica no service.
- As entidades não saem pela API nem chegam ao template: o controller recebe e devolve DTOs (`record`).
- Rotas da API com `ApiPaths.API` (`/api/v1`).
- Identificadores: PK `bigint` interno, que nunca aparece em URL nem em DTO. O local usa `slug` e o evento usa `code` (8 caracteres, Base32 Crockford) mais `slug` decorativo.
- Erros: `BusinessException("chave")` (422), `BusinessException.conflict("chave")` (409) e `NotFoundException("chave")` (404), com textos em `messages.properties`. O `ApiExceptionHandler` devolve `ProblemDetail`. As páginas mostram uma página de erro em Pug.
- Swagger: `@Tag` e `@Operation(summary)` em pt-BR.
- Injeção por construtor. Código, tabelas e endpoints em inglês; páginas, docs e mensagens em pt-BR. Datas como `Instant` no domínio, exibidas em `America/Sao_Paulo`.
- Dados de desenvolvimento no `config/DevSeeder` (`CommandLineRunner`), idempotente e com dados fixos e legíveis.
- Testes com nomes que descrevem o comportamento (`shouldSortVenuesByDistance`).

**Adaptações conscientes**, que serão documentadas no README:
- H2 em vez de Postgres. O schema é gerado pelo JPA (`ddl-auto=create-drop`), sem Flyway. Os testes também rodam em H2.
- Distância calculada em Java (Haversine), em vez do PostGIS.
- `Place` deixa de ser uma entidade compartilhada e vira o `Address` embutido no `Venue`.
- `Sport` vira enum. `Competitor` vira texto (`homeTeam`/`awayTeam`) no `Match`.

## 6. Modelo de domínio

### 6.1 Diagrama conceitual

```mermaid
classDiagram
    class BaseEntity { <<abstract>> -Long id }
    class Competition { -String slug -String name -Sport sport }
    class Event { <<abstract>> -String code -String slug -Instant startsAt -EventStatus status +getDisplayTitle()* String }
    class Match { -String homeTeam -String awayTeam }
    class Fight { -String title -String mainEvent }
    class Race { -String title -String circuit }
    class Venue { <<abstract>> -String slug -String name -String description -String phone +describe()* String +distanceTo(GeoPoint) double }
    class Bar
    class SportsBar { -int screenCount }
    class Restaurant { -boolean servesFullMeals }
    class Address { <<embeddable>> -String street -String number -String neighborhood -String city -String state }
    class GeoPoint { <<embeddable>> +double EARTH_RADIUS_KM$ -double latitude -double longitude +distanceKm(GeoPoint, GeoPoint)$ double }
    class Amenity { -String slug -String name }
    class Screening { -Instant createdAt }

    BaseEntity <|-- Competition
    BaseEntity <|-- Event
    BaseEntity <|-- Venue
    BaseEntity <|-- Amenity
    BaseEntity <|-- Screening
    Event <|-- Match
    Event <|-- Fight
    Event <|-- Race
    Venue <|-- Bar
    Venue <|-- SportsBar
    Venue <|-- Restaurant

    Event "N" --> "1" Competition : competition
    Venue "1" *-- "1" Address : address
    Address "1" *-- "1" GeoPoint : location
    Venue "N" o-- "N" Amenity : amenities
    Screening "N" --> "1" Venue : venue
    Screening "N" --> "1" Event : event
```

Enums: `Sport` (FOOTBALL, MMA, FORMULA_1) e `EventStatus` (SCHEDULED, LIVE, FINISHED, POSTPONED, CANCELLED).

### 6.2 Entidades

| Entidade | Pacote | Notas |
|---|---|---|
| `BaseEntity` | `model/support` | `@MappedSuperclass` abstrata: `private Long id` (identity), `equals`/`hashCode` por id, seguro com proxies |
| `Competition` | `model` | `slug`, `name`, `sport` |
| `Event` | `model` | Abstrata, `@Inheritance(SINGLE_TABLE)` com discriminador `type`. Campos: `code` (gerado), `slug`, `competition` (N:1), `startsAt`, `status`. Métodos abstratos `getDisplayTitle()` e `getExpectedDuration()`. Métodos concretos `hasStarted(Instant now)` e `hasEnded(Instant now)` (`startsAt + getExpectedDuration()`) |
| `Match` / `Fight` / `Race` | `model` | Títulos: "Fortaleza x Ceará" · "UFC 320: Pereira x Ankalaev" · "GP de São Paulo · Interlagos". Duração esperada: 2h · 5h (card inteiro) · 2h |
| `Venue` | `model` | Abstrata, `@Inheritance(SINGLE_TABLE)` com discriminador `type` (BAR, SPORTS_BAR, RESTAURANT), a mesma coluna do `VenueType` do `brzn`. Campos: `slug`, `name`, `description`, `phone`, `instagram`, `@Embedded address` e `@ManyToMany amenities`. Método abstrato `describe()`. Métodos concretos `distanceTo(GeoPoint)` e `hasAmenity(String slug)`. Construtor `protected` |
| `Bar` / `SportsBar` / `Restaurant` | `model` | `describe()` próprio, por exemplo "Sports bar com 8 telões" ou "Restaurante com cardápio completo" |
| `Address` | `model` | `@Embeddable`: `street`, `number`, `neighborhood`, `city`, `state` e `@Embedded location` |
| `GeoPoint` | `model` | `@Embeddable`: `latitude`, `longitude`. `public static final double EARTH_RADIUS_KM = 6371.0` e `public static double distanceKm(GeoPoint a, GeoPoint b)` (Haversine) |
| `Amenity` | `model` | `slug`, `name`. Lista fixa do seed: `big_screen` (Telão), `outdoor_screen` (Tela na área externa), `outdoor_area` (Área externa), `wifi` (Wi-Fi), `serves_food` (Serve comida), `pet_friendly` (Pet friendly) |
| `Screening` | `model` | `venue` (N:1), `event` (N:1), `createdAt`. Unicidade (`venue`, `event`) |

### 6.3 Código fora do modelo de dados

| Classe | Pacote | Papel |
|---|---|---|
| `VenueFilter` (interface) | `service/support` | `boolean matches(Venue venue)`. Padrão Strategy |
| `AmenityFilter`, `VenueTypeFilter`, `EventFilter` | `service/support` | Implementações. O `EventFilter` recebe o conjunto de ids de locais que têm `Screening` do evento |
| `VenueFilters` | `service/support` | Fábrica estática: `static List<VenueFilter> from(SearchCriteria criteria, ...)` |
| `VenueSearchService` | `service` | `search(SearchCriteria)`: carrega os candidatos, aplica `filters.allMatch(f -> f.matches(v))` (dependência de `VenueFilter`), calcula a distância a partir da origem, ordena e monta o `VenueCard` com o próximo jogo |
| `EventService` | `service` | Painel: eventos por esporte e período, agrupados por competição. Página do jogo por `code` |
| `ScreeningService` | `service` | Adiciona e remove jogos do catálogo de exibição de um local, aplicando as regras de §7.4 |
| `PublicCode` | `model/support` | `static generate()` para o `code` do evento, igual ao `brzn` |
| `Neighborhoods` | `service/support` | Bairros fixos de Fortaleza com o centro em `GeoPoint`, usados no campo de localização |
| `SearchOrigin` (abstrata) | `service/support` | De onde parte a busca. `getPoint()` e `getLabel()` são abstratos. Subclasses: `NeighborhoodOrigin` ("Aldeota"), `DeviceLocationOrigin` ("Sua localização") e `DefaultOrigin` ("Centro de Fortaleza"). O `VenueSearchService` só conhece `SearchOrigin`. É a **terceira hierarquia genuína** (ver §6.4) |

### 6.4 Mapa dos critérios

| Critério | Onde |
|---|---|
| a) ≥ 7 classes | Só o domínio, os services e os filtros já somam mais de 25 classes. DTOs, controllers e config não são necessários para a contagem |
| b) heranças | Três hierarquias usadas polimorficamente: `Venue` → `Bar`/`SportsBar`/`Restaurant`; `Event` → `Match`/`Fight`/`Race`; `SearchOrigin` → `NeighborhoodOrigin`/`DeviceLocationOrigin`/`DefaultOrigin`. `BaseEntity` → entidades é herança de infraestrutura e **não entra na contagem** |
| c) associações | Associação simples: `Event` → `Competition`, `Screening` → `Venue`, `Screening` → `Event`. Composição: `Venue` ◆ `Address` ◆ `GeoPoint`. Agregação: `Venue` ◇ `Amenity`. Dependência: `VenueSearchService` ⇢ `VenueFilter` |
| d) abstratas/interfaces | `Venue`, `Event` e `SearchOrigin` (abstratas) e `VenueFilter` (interface) |
| e) polimorfismo | `event.getDisplayTitle()` no painel e nos cards; `event.getExpectedDuration()` na regra de "terminou"; `venue.describe()` na busca e na página do local; `filter.matches(venue)` e `origin.getPoint()` na busca |
| f) modificadores | Campos `private`; construtores JPA e `id` acessível via `protected` nas bases; API `public` |
| g) static | Atributos: `GeoPoint.EARTH_RADIUS_KM`, mais `PublicCode.ALPHABET` e `PublicCode.RANDOM`. Métodos: `GeoPoint.distanceKm(..)`, `PublicCode.generate()` e `VenueFilters.from(..)`. Há várias opções para o caso de o professor não aceitar uma constante |
| h) diagrama | `docs/diagrama-classes.md` (Mermaid) + PNG, gerados a partir do código final. Cobre o domínio (`model`), os services e `service/support` (filtros, `SearchOrigin`, `VenueFilters`), incluindo a dependência `VenueSearchService` ⇢ `VenueFilter`. Controllers, DTOs e config ficam de fora para não poluir |
| i) manual | `README.md` |

## 7. Funcionalidades

### 7.1 Páginas (seguem o BRZN: home = painel de jogos)

| Rota | Página | Origem no `brzn` |
|---|---|---|
Rotas, parâmetros e nomes de template em **inglês**, como manda a constituição do `brzn` (código, tabelas e endpoints em inglês). Só os textos da interface ficam em pt-BR.

| Rota | Página | Origem no `brzn` |
|---|---|---|
| `/` | **Painel de transmissões**: abas por esporte (só os que têm jogos na janela), filtro Hoje · Amanhã · próximos 7 dias, jogos agrupados por competição e em ordem de horário, card com competição, horário, título polimórfico e botão "Ver bares", e a seção "Como funciona" | UC01 / spec 002 |
| `/events/{code}/{slug}` | **Onde assistir este jogo**: o jogo em destaque, a lista de locais que têm esse jogo no catálogo ordenada por distância, o mapa e os filtros de localização, tipo e comodidades | UC02 |
| `/venues` | **Bares por região**, sem jogo escolhido: a mesma busca, com o card mostrando o próximo jogo de cada local | RF08 |
| `/venues/{slug}` | **Página do local**: dados, `describe()`, endereço com mapa, comodidades e programação dos próximos jogos | UC03 |

- Cabeçalho com os links **Jogos** (`/`) e **Bares** (`/venues`).
- Parâmetros da busca: `?neighborhood=aldeota`, `?lat=..&lng=..` ("usar minha localização", pelo navegador), `?type=SPORTS_BAR` e `?amenities=big_screen,wifi`. Na home: `?sport=FOOTBALL&day=today|tomorrow|YYYY-MM-DD`.
- Os filtros usam HTMX: a mesma URL, com o cabeçalho `HX-Request`, devolve só o fragmento da lista, e `hx-push-url` mantém a URL compartilhável.
- Sem localização informada, a origem padrão é o centro de Fortaleza.
- Os componentes são mixins Pug em `templates/components/`: `venueCard`, `eventCard`, `fixture`, `badge`, `amenityChip` e `map`. O layout fica em `templates/layouts/default.pug`.

### 7.2 API REST (`/api/v1`)

| Método e rota | Função |
|---|---|
| `GET /api/v1/events?sport=&day=` | Painel de eventos |
| `GET /api/v1/venues?lat=&lng=&type=&amenities=&event=` | Busca de locais |
| `GET /api/v1/venues/{slug}` | Página do local |
| `POST /api/v1/venues/{slug}/screenings` `{ eventCode }` | Adiciona um jogo ao catálogo de exibição |
| `DELETE /api/v1/venues/{slug}/screenings/{eventCode}` | Remove um jogo do catálogo |

As páginas e a API usam os mesmos services e DTOs.

### 7.3 Utilitários
`/swagger-ui.html` e `/h2-console`.

### 7.4 Regras de negócio (subconjunto do `brzn`)
- Só é possível adicionar ao catálogo um evento que ainda não começou (RN23). Caso contrário, 422 `screening.event.started`.
- O mesmo evento não entra duas vezes no catálogo de um local. Caso contrário, 409 `screening.duplicate`.
- Local ou evento inexistente devolve 404.
- O painel não mostra eventos `POSTPONED`, `CANCELLED` nem `FINISHED`, nem eventos que já terminaram pelo horário (`hasEnded(now)`). Um evento que já começou e ainda não terminou recebe o selo "Ao vivo".
- "Terminou" é decidido pelo horário (`startsAt + getExpectedDuration()`), e não pelo status, porque nada atualiza o status sozinho e o seed é relativo ao momento em que a aplicação sobe. O status só serve para excluir `POSTPONED` e `CANCELLED`.
- Horários exibidos em `America/Sao_Paulo`.
- O "próximo jogo" de um local é o `Screening` com o menor `startsAt` entre os eventos visíveis que ainda não terminaram.
- **Filtro de período da home**, como na spec 002 do `brzn`: um botão para Hoje, um para Amanhã e um para cada um dos 5 dias seguintes. Parâmetro `day=today|tomorrow|YYYY-MM-DD`, com padrão `today`. Um dia sem jogos mostra "Nenhum jogo neste dia" e um atalho para o próximo dia que tenha jogos. As abas de esporte consideram a janela inteira de 7 dias. A API `GET /api/v1/events` usa o mesmo contrato.

### 7.5 Dados iniciais (`DevSeeder`)
- **Competições:** Brasileirão, Copa do Brasil, UFC e Fórmula 1.
- **Eventos:** cerca de 10, distribuídos entre hoje e os próximos 7 dias, relativos ao momento em que a aplicação sobe, para que a demonstração sempre tenha jogos futuros.
- **Locais:** cerca de 8 em Fortaleza (Aldeota, Meireles, Benfica, Varjota, Praia de Iracema, Centro), dos três tipos, com comodidades variadas e programações sobrepostas.

## 8. Estrutura, versionamento e verificações

### 8.1 Pastas
```
brzn-poo/
├── pom.xml, mvnw, .mvn/
├── Dockerfile, docker-compose.yml, .dockerignore
├── README.md                 ← manual
├── EQUIPE.txt                ← equipe e mapeamento critério → arquivo
├── docs/diagrama-classes.md (+ .png)
└── src/main/java/br/com/brzn/{config,controller,controller/support,controller/web,dto,exception,model,model/support,repository,service,service/support}
    src/main/resources/{application.properties,messages.properties,templates/{layouts,components,pages}}
```
Os controllers de página ficam em `controller/web/` e os de API em `controller/api/`, seguindo a ideia de subpacote por área do `brzn`.

### 8.2 Versionamento
Repositório git próprio em `projects/brzn-poo`. Commits na `main` seguindo o padrão do `brzn` (Conventional Commits em pt-BR), com o **número da etapa** entre colchetes, de `[001]` a `[007]`. Exemplo: `feat(model): Venue abstrata com Bar, SportsBar e Restaurant [002]`. Os commits ficam no nome do autor configurado no git, com a linha `Co-Authored-By` do Claude. Tag `v1.0-entrega` no final.

Os portões de aprovação do `brzn` (G0–G4) **não valem aqui**. Este projeto segue o fluxo de design → plano → execução, e o plano define os pontos de parada.

O `EQUIPE.txt` traz o mapeamento "critério → arquivo", que o Claude preenche, e deixa **em branco** os campos de nome, matrícula, papel e "quem fez o quê", para a equipe preencher. O Claude não inventa autoria.

Etapas:
1. Setup
2. Modelo de domínio e seed
3. Busca
4. API REST
5. Telas em Pug
6. Entregáveis (diagrama, README, EQUIPE.txt)
7. Revisão dos critérios

### 8.3 Achados do teste do Pug (Boot 4.1.2 + spring-pug4j 3.6.0 + Java 25)
- A auto-configuração do pug4j não registra o `PugViewResolver`, porque o Boot 4 sempre tem um bean `viewResolver` e a condição `@ConditionalOnMissingBean(name = "viewResolver")` falha. Correção: declarar o `PugViewResolver` em `config/PugConfig`, injetando o `PugEngine` da auto-configuração.
- Nos templates, `obj.name()` (chamada de método) **repete o valor do primeiro item** dentro de loops. Use sempre o acesso por propriedade (`obj.name`), que funciona com `record` e com getters.
- Os acentos saem como entidades HTML (`&aacute;`), e o navegador exibe normalmente.
- Mixins com `include` funcionam como componentes.

### 8.4 Verificações
- `docker compose run --rm test` (`mvn verify`) verde, com testes de domínio (`getDisplayTitle`, `describe`, Haversine), de busca (filtros, ordenação, próximo jogo), da API (404/409/422) e das páginas (renderizam e contêm os dados esperados).
- Um checklist final dos critérios a–i contra o código, que também alimenta o `EQUIPE.txt`.

### 8.5 Docker: todo o ambiente roda em containers
A única exigência na máquina é **Docker com Compose**. Não é preciso JDK nem Maven.

- **`Dockerfile`** em dois estágios:
  - `build`: `maven:3-eclipse-temurin-25`, com cache das dependências (`dependency:go-offline` antes de copiar o `src`), roda `mvn package`;
  - `runtime`: `eclipse-temurin:25-jre`, com usuário não root, executa `java -jar app.jar` e expõe a porta 8080.
- **`docker-compose.yml`** com os serviços:
  - `app`: a imagem final em `8080:8080`. É o comando do manual: `docker compose up --build`;
  - `dev`: `maven:3-eclipse-temurin-25` com o código montado (`./:/app`) e o volume `m2` para o cache do Maven. Roda `mvn spring-boot:run` e permite editar templates Pug sem recriar a imagem (cache do Pug desligado nesse perfil);
  - `test`: o mesmo container do `dev`, rodando `mvn verify`. Uso: `docker compose run --rm test`.
- O H2 continua em memória, dentro do container `app`, sem serviço de banco separado.
- O README documenta só os comandos Docker. Rodar sem Docker, com JDK 25 local e `./mvnw`, fica como nota secundária.

## 9. Restrições e riscos
- **Docker com Compose é obrigatório** na máquina de quem for executar (ver §8.5).
- **CDNs do front:** sem internet, as páginas funcionam sem estilo e sem mapa. A API e o Swagger continuam funcionando. Fica registrado no README.
- **spring-pug4j com Boot 4** não é oficialmente documentado. Mitigação: o teste da §8.3 e o JTE como plano B.

## 10. Deixado para quem implementar
- O visual exato (paleta e tipografia), dentro de uma identidade própria e sem copiar ativos do FANZO.
- A lista exata de bairros e os dados do seed.
- A divisão exata dos testes.
