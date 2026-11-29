<p align="center">
  <img src="docs/media/banner.png" alt="BRZN: onde assistir o jogo" width="100%">
</p>

<h1 align="center">BRZN POO</h1>

<p align="center">
  <strong>Onde assistir o jogo.</strong> Os jogos da semana e os bares que vão transmitir cada um, no mapa.<br>
  Trabalho final de Programação Orientada a Objetos (SMD0017), versão simplificada do BRZN.
</p>

<p align="center">
  <a href="#demonstração">Demonstração</a> ·
  <a href="#como-rodar">Como rodar</a> ·
  <a href="#ambientes">Ambientes</a> ·
  <a href="#arquitetura">Arquitetura</a> ·
  <a href="#orientação-a-objetos">Orientação a objetos</a> ·
  <a href="#marca-e-design">Marca e design</a>
</p>

---

## Sobre

O torcedor escolhe o jogo e descobre quais bares perto dele vão transmitir, com telão, som do jogo e o que mais importa. O bar divulga a sua programação de jogos e aparece para quem procura onde assistir.

Este repositório é a **primeira parte** do projeto: o site público do torcedor. As áreas do bar (`/app`) e da operação (`/admin`) vêm em seguida (veja [Ambientes](#ambientes)).

## Demonstração

<p align="center">
  <img src="docs/media/demo.gif" alt="Navegação pelo BRZN: jogos, página do jogo, página do bar, busca com filtros, região e marca" width="100%">
</p>

<p align="center"><a href="docs/media/demo.mp4">Ver em vídeo (MP4)</a></p>

## Funcionalidades

- **Próximos jogos:** destaques e jogos por dia, com competição, horário, canais e "ao vivo".
- **Página do jogo:** os bares que vão transmitir aquele jogo, em lista e no mapa.
- **Busca de bares:** do mais perto ao mais longe a partir de um bairro, da sua localização ou da área visível do mapa ("Buscar nesta área"); filtros por tipo e comodidades; "ver mais" paginado. Os filtros ficam na URL, então a busca pode ser compartilhada.
- **Mapa sincronizado com a lista:** passar o mouse no card destaca o pino; clicar no pino rola até o card.
- **Página do bar:** próximos jogos, horário, comodidades, esportes favoritos, localização e bares próximos.
- **Região:** o site mostra sempre de onde são os dados ("Fortaleza e região") e a região pode ser trocada. As cidades atendidas são configuradas pela plataforma (centro + raio), sem mexer no código.
- **Busca global:** times, bares, bairros e competições, ignorando acentos.
- **Marca e design system** ao vivo em `/docs/brand`.

## Ambientes

O BRZN tem três ambientes, como no projeto original. Este trabalho entrega o primeiro.

| Ambiente | Rota | Para quem | Situação |
|---|---|---|---|
| **Site** | `/` | Torcedor: jogos, bares, mapa, região | ✅ Esta entrega |
| **App** | `/app` | Bar (Organization): seus locais, programação de jogos, membros | 🔜 Próxima etapa |
| **Admin** | `/admin` | Operação da plataforma: moderação, regiões atendidas, configurações | 🔜 Próxima etapa |

## Stack

| Camada | Tecnologias |
|---|---|
| **Backend** | Java 25, Spring Boot 4.1, Spring Data JPA, Hibernate Spatial, Flyway, Bean Validation, springdoc (OpenAPI) |
| **Banco** | PostgreSQL 16 + PostGIS 3.5 (busca por distância, área do mapa e raio da região) |
| **Frontend** | Nuxt 4 (SSR), Vue 3, TypeScript, Tailwind CSS 4, shadcn-vue (reka-ui), Lucide, MapLibre GL + OpenFreeMap |
| **Ferramentas** | Docker Compose, Maven Wrapper, bun, openapi-typescript (tipos do front gerados da API), vue-tsc |

## Como rodar

Só é preciso ter **Docker** (com o Compose). Nada de Java, Node ou banco instalados na máquina.

```bash
cp .env.example .env          # ajuste se quiser (portas, seed)
docker compose up --build     # banco + API + site
```

| Endereço | O que é |
|---|---|
| http://localhost:3000 | Site |
| http://localhost:3000/docs/brand | Marca e design system |
| http://localhost:8080/swagger-ui.html | Documentação da API (OpenAPI) |
| http://localhost:8080/api/v1/events | Exemplo de endpoint |

Na primeira subida, o seed cria bares, jogos e a programação de exemplo (`BRZN_SEED_ENABLED=true`).

### Desenvolvimento

```bash
docker compose up -d db api web-dev                 # front com hot reload em :3000
docker compose run --rm test                        # testes do backend (base brzn_test, separada)
docker compose exec web-dev bun run typecheck       # checagem de tipos do front
docker compose exec web-dev bun run api:types       # regenera os tipos a partir da API
```

As variáveis de ambiente são validadas na subida (`BrznProperties`): se faltar uma, a aplicação não sobe e a mensagem diz qual definir no `.env`.

## Arquitetura

Monorepo com o backend servindo **só a API** e o frontend Nuxt fazendo a renderização. O navegador fala apenas com o Nuxt, que repassa `/api/**` para a API: tudo no mesmo domínio, sem CORS.

```
navegador ──▶ Nuxt (SSR, :3000) ──/api/**──▶ Spring Boot (:8080) ──▶ PostgreSQL + PostGIS
```

```
brzn-poo/
├── backend/                 API Spring Boot
│   └── src/main/
│       ├── java/br/com/brzn/
│       │   ├── model/       entidades (+ support/: hierarquia base)
│       │   ├── repository/  Spring Data, consultas PostGIS
│       │   ├── service/     regras de negócio
│       │   ├── dto/         contratos da API (records)
│       │   ├── controller/  endpoints REST (/api/v1)
│       │   └── config/      propriedades, seed, OpenAPI
│       └── resources/
│           ├── db/migration/  Flyway (V1–V9)
│           └── seed/          CSVs de desenvolvimento
├── frontend/                Nuxt 4
│   └── app/
│       ├── pages/           só instanciam componentes
│       ├── components/      por domínio: shared, site, home, fixtures, bars, bar, about, docs
│       ├── composables/     estado e chamadas da API (api/)
│       └── assets/css/      tokens e primitivas do design system
├── docker/                  init do banco e script de importação do OpenStreetMap
└── docs/                    documentação do frontend e mídia do README
```

## Modelo de domínio

As entidades seguem o BRZN, agrupadas por assunto:

| Grupo | Entidades |
|---|---|
| Catálogo esportivo | `Sport`, `Competition`, `Competitor`, `Event`, `Channel` |
| Clientes e locais | `Organization`, `Venue`, `Place`, `Amenity`, `OpeningPeriod` |
| Programação | `Screening` (o catálogo de exibição do bar: o centro do produto) |
| Plataforma | `Region` (cidades atendidas: centro + raio) |
| Base | `BaseEntity` → `TimestampedEntity` → `PublicEntity`, `Archivable`, `PublicCode` |

<!-- TODO: diagrama de classes (Mermaid + PNG em docs/media/) -->

## Orientação a objetos

Como o projeto atende aos critérios do trabalho final (SMD0017). Seção a completar.

| Critério | Onde está no código |
|---|---|
| Pelo menos 7 classes | <!-- TODO --> |
| Pelo menos 3 heranças | <!-- TODO --> |
| Associações: simples, dependência, agregação e composição | <!-- TODO --> |
| 2 classes abstratas ou interfaces | <!-- TODO --> |
| Pelo menos 3 chamadas polimórficas | <!-- TODO --> |
| `public`, `protected` e `private` | <!-- TODO --> |
| Atributo e método estáticos | <!-- TODO --> |
| Diagrama de classes | <!-- TODO --> |
| Manual | este README |

## Marca e design

Identidade **"Gramado à noite"**: o verde-campo escuro do gramado sob os refletores e o verde-limão elétrico da luz do estádio. O símbolo **Arquibancada** é o estádio visto de cima.

- **Ao vivo:** http://localhost:3000/docs/brand (logomarca, paleta, tipografia, componentes e mapa).
- **Documentação:** [`docs/frontend/`](docs/frontend/) (referência de UX, hierarquia de componentes, design system e organização).
- **Convenção dos componentes:** cada componente tem a classe de rótulo `brzn-<pasta>-<arquivo>` na raiz, para ser achado no inspetor do navegador.

## Dados e créditos

- **Bares e endereços:** © colaboradores do [OpenStreetMap](https://www.openstreetmap.org/copyright), sob a licença ODbL (importados por `docker/seed/fetch_osm_venues.py`).
- **Programação de jogos fictícia:** clubes, competições e canais são reais, mas os jogos, horários e o que cada bar transmite foram criados para a demonstração.
- **Mapa:** [OpenFreeMap](https://openfreemap.org) e [MapLibre](https://maplibre.org).
- A estrutura de UX tem como referência o FANZO. A marca, as cores, os textos e as imagens são próprios.

## Equipe

<!-- Preencher com os integrantes da equipe -->

| Nome | Matrícula |
|---|---|
| | |
