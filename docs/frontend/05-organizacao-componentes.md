# Frontend (Nuxt): organização dos componentes

Mesmo padrão da **área de treinamento do saruman** (`components/training-area/`), somado às convenções do `brzn` (`components/ui/` exclusivo do shadcn-vue, API só por `composables/api/`).

## Regras
1. **Uma pasta por funcionalidade** em `app/components/<funcionalidade>/` (kebab-case), com subpastas por sub-área quando crescer.
2. **Nomes curtos nos arquivos; o Nuxt monta o nome pelo caminho** (auto-import por pasta): `fixtures/Card.vue` vira `<FixturesCard>` e `venue/SideCard.vue` vira `<VenueSideCard>`.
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
| `venues/` | `Card`, `CardSkeleton`, `FilterBar`, `LocationPicker`, `Results`, `ResultsSkeleton`, `Map` | busca de bares |
| `venue/` | `Header`, `Cover`, `SideCard`, `Section`, `Nearby`, `LocationMap` | página do bar |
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
