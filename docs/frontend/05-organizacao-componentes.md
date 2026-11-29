# Frontend (Nuxt): organização dos componentes

Mesmo padrão da **área de treinamento do saruman** (`components/training-area/`), somado às convenções do `brzn` (`components/ui/` exclusivo do shadcn-vue, API só por `composables/api/`).

## Regras
1. **Uma pasta por funcionalidade** em `app/components/<funcionalidade>/` (kebab-case), com subpastas por sub-área quando crescer.
2. **Nomes curtos nos arquivos; o Nuxt monta o nome pelo caminho** (auto-import por pasta): `fixtures/Card.vue` vira `<FixturesCard>` e `bar/SideCard.vue` vira `<BarSideCard>`.
3. **Todo bloco que depende de dados tem um `*Skeleton.vue` irmão** (`Board.vue` + `BoardSkeleton.vue`). O componente recebe os dados como prop que pode ser nula e mostra o skeleton enquanto ela vem nula.
4. **A página só orquestra:** busca os dados com `useLazyAsyncData` usando os composables de `composables/api/` e passa as props para poucos componentes de seção. Componentes não chamam `$fetch`.
5. **Composables por funcionalidade** (`useFixtures`, `useVenues`...), devolvendo funções `fetchX()` com os tipos da API (gerados do OpenAPI do backend, em `app/types/api.d.ts`).
6. **Primitivos compartilhados** em `shared/` (marca, escudo, pílula de hora, estado vazio, pino do mapa). `ui/` é só do shadcn-vue.

## Mapa de pastas
| Pasta | Componentes | Origem (hierarquia atômica) |
|---|---|---|
| `ui/` | gerados pelo shadcn-vue (Sheet, Dialog, Accordion, Carousel, Popover…) | — |
| `shared/` | `BrandSymbol`, `BrandLogo`, `BrandMark`, `Crest`, `TimePill`, `LiveBadge`, `EmptyState`, `MapPin` | átomos |
| `site/` | `Header`, `SideMenu`, `SearchDialog`, `SearchResults`, `Footer` | organismos globais |
| `home/` | `Banner`, `HowItWorks`, `VenueCta` | seções da home |
| `fixtures/` | `Card`, `CardSkeleton`, `Board`, `BoardSkeleton`, `DateTabs`, `TeamRow`, `Mini`, `Hero` | jogos |
| `bars/` | `Card`, `CardSkeleton`, `Cover`, `FilterBar`, `LocationPicker`, `Results`, `Map`, `Search`, `PageHeader` | busca de bares (`/venues`) |
| `bar/` | `Body`, `Header`, `SideCard`, `Amenities`, `Nearby`, `LocationMap` | página do bar (`/venues/{slug}`) |
| `about/` | `Hero`, `AudienceCard`, `PitchLines`, `Credits` | About |

## Composables (`app/composables/api/`)
| Composable | Endpoint |
|---|---|
| `useFixtures` | `GET /api/v1/events` (painel) e `GET /api/v1/events/{code}` |
| `useVenues` | `GET /api/v1/venues` (busca paginada) e `GET /api/v1/search-options` |
| `useVenue` | `GET /api/v1/venues/{slug}` |
| `useSite` | `GET /api/v1/navigation` e `GET /api/v1/search` |

## Páginas só instanciam componentes
O `<template>` de uma página **não tem markup próprio** (seções, títulos, grids): só a lista de componentes de seção, com as props e os `v-model`. O `<script setup>` da página cuida da rota, do SEO e da busca de dados. Exemplo (`pages/index.vue`):
```vue
<template>
  <div>
    <HomeBanner />
    <HomeFixtures v-model:day="day" v-model:sport="sport" :panel="panel" :pending="pending" />
    <HomeHowItWorks />
    <HomeVenueCta />
  </div>
</template>
```

## "Bar" no frontend, "venue" no contrato
Nos componentes e rótulos, o local se chama **bar** (`bar/` é a página de um bar, `bars/` é a busca). Pubs, cervejarias e restaurantes continuam diferenciados pelo tipo (`typeLabel`). As rotas (`/venues`), a API e os tipos gerados (`VenueCard`, `VenueDetail`) seguem o brzn e **não mudam**.

## Rótulos (para achar o componente no inspetor)
Padrão da área de treinamento do saruman, com o prefixo do projeto:

1. **A raiz de todo componente tem a classe de rótulo** `brzn-` + o caminho em kebab-case: `bar/SideCard.vue` → `brzn-bar-side-card`; `fixtures/Card.vue` → `brzn-fixtures-card`; `shared/Breadcrumbs.vue` → `brzn-shared-breadcrumbs`. No inspetor, o nome da classe diz qual arquivo abrir.
2. **Elementos internos têm nome semântico composto**, prefixado pelo nome curto do componente (`side-card-head`, `side-card-action`). Nunca um nome igual a um utilitário do Tailwind ou nosso (`card`, `cover`, `panel`, `container`, `hidden`...).
3. **Estados com `is-*`**: `is-selected`, `is-active`, `is-live`, `is-disabled`.
4. **O estilo mora no componente**, num `<style>` (sem `scoped`) aninhado sob o rótulo, com `@apply`:
   ```vue
   <style>
   @reference "~/assets/css/main.css";

   .brzn-bar-side-card {
     @apply panel lg:sticky lg:top-24;
     .side-card-action { @apply flex flex-col items-center gap-1 text-[11px] font-semibold; }
   }
   </style>
   ```
   O `@reference` dá acesso aos tokens e aos utilitários do `main.css` sem duplicar CSS.
5. **Utilitários no template só para ajuste pontual** de layout (`mt-3`, `w-full`). Um conjunto de classes que descreve uma peça vira elemento nomeado.
6. **O `main.css` guarda só tokens e primitivas** usadas no site inteiro: `btn-*`, `pill-*`, `chip`, `display`, `*-title`, `panel`, `icon`, `meta`...

## Peças reutilizáveis (`shared/`)
| Componente | Para quê |
|---|---|
| `SharedHero` | seção escura com a textura de gramado (About, jogo, erro) |
| `SharedBreadcrumbs` | trilha em pílulas (`items`, `tone="light\|dark"`) |
| `SharedExternalLink` | link externo (`target="_blank" rel="noopener"`) |
| `SharedIconBadge` | ícone num círculo (comodidades, busca) |
| `SharedIconAction` | ícone com rótulo embaixo (Compartilhar, Rotas) |
| `SharedCarousel` | trilho horizontal com setas (bares próximos) |
| `SharedPanel` | card branco com título display (seções da página do bar) |
