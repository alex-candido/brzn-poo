# Frontend do BRZN: hierarquia atômica (equivalente ao FANZO)

Base: o mapeamento em `01-fanzo-mapeamento.md`. A estrutura e o comportamento seguem o FANZO; a **identidade visual é própria** (cores, logo, tipografia, ícone da marca). Nenhum ativo, texto ou imagem do FANZO é usado.

**Regra:** todo componente já nasce com os **slots dos dados que ainda não temos** (fotos, nota, selos, escudos, banners). Quando o dado não existe, o componente mostra um *fallback* bonito, e não um buraco.

Cada componente é um mixin Pug em `templates/components/{átomo|molécula|organismo}/`. Entre colchetes: o dado do BRZN que ele consome, ou **(futuro)**, com o fallback que usa enquanto isso.

---

## Átomos

| Átomo | Variações | Uso |
|---|---|---|
| `logo` | horizontal (símbolo + BRZN), só o símbolo, claro/escuro | header, rodapé, favicon |
| `brandMark` | o "selo" da marca ao lado dos títulos grandes (o equivalente ao anel do FANZO, com desenho próprio) | títulos de seção e de página |
| `icon(name)` | Lucide, tamanhos 16/20/24 | em todo lugar |
| `heading(level)` | display (condensada, caixa alta, 36–72px) e título de card | títulos |
| `pill` | neutra, ativa (marca), escura (hora), com contorno | chips, tags, horários |
| `timePill` | fundo escuro com texto na cor de destaque: "16:00" | card de jogo, bloco de próximo jogo |
| `liveBadge` | ponto pulsando + "AO VIVO" | jogo ao vivo |
| `badge` | `premium`, `bookable`, patrocínio **(futuro)** | sobre a foto do card do bar |
| `button` | primário (marca), secundário (contorno), escuro, só ícone, com chevron "›" | CTAs |
| `iconButton` | redondo, com borda | setas de carrossel e abas, compartilhar |
| `input` | busca em pílula com ícone | busca global, localização |
| `checkbox-chip` | chip que alterna (comodidade) | filtros |
| `rating` | estrelas + "(n)" **(futuro: sem nota, não aparece)** | card e página do bar |
| `distance` | "0,4 km" | card do bar |
| `crest` | escudo **(futuro)**, com fallback: monograma do `short_name` num círculo | card de jogo, hero |
| `channelLabel` | "PREMIERE · GLOBO" em caixa alta pequena | card de jogo |
| `soundIcon`, `screenIcon` | o jogo passa com som e telão [`game_sound`, `big_screen`] | card do bar |
| `divider` | linha e o "x" entre os times | card de jogo |
| `skeleton` | blocos de carregamento | listas (HTMX) |
| `mapPin` | padrão (contorno), destaque (hover), selecionado (preenchido) e premium **(futuro)**; SVG próprio | mapa |

## Moléculas

| Molécula | Composição | Dados |
|---|---|---|
| `navLink` | link do header, com separador e estado ativo | — |
| `breadcrumbs` | pílulas pequenas `BRZN › BARES › BAIRRO › BAR` | rota |
| `searchField` | `input` + ícone + limpar | — |
| `locationField` | `input` + **autocomplete** de bairros + "usar minha localização" | `Neighborhoods` |
| `dateTab` | rótulo da data ("HOJE", "AMANHÃ", "TER 1"), ativo e sublinhado | `DayButton` |
| `sportTab` | esporte + contagem | `SportTab` |
| `teamRow` | `crest` + nome do time | `Competitor` |
| `fixtureMini` | "PRÓXIMO JOGO", data + `timePill`, `teamRow` x `teamRow` | `FixtureSummary` |
| `venueMeta` | `distance` · bairro · faixa de preço **(futuro)** + `soundIcon`/`screenIcon` | `VenueCard` |
| `imageCarousel` | fotos com pontos e setas **(futuro)**; fallback: capa gráfica com o tipo do local e uma textura | card e página do bar |
| `actionPill` | ícone + rótulo: Site, Telefone, Como chegar | página do bar |
| `facilityItem` | ícone + rótulo ("8 telas", "Som do jogo", "Wi-Fi") | `Amenity` |
| `openingRow` | dia + horário | `OpeningPeriod` |
| `searchResultItem` | `crest`/ícone + nome + subtítulo + chevron | busca global |
| `searchShortcut` | "Ver locais para '{termo}'" / "Ver jogos para '{termo}'" | busca global |
| `footerColumn` | título + lista de links | rodapé |
| `socialLinks` | ícones de redes sociais | rodapé |
| `emptyState` | ícone + texto + ação ("Ver jogos de quarta") | listas vazias |
| `loadMore` | "Ver mais bares" (HTMX, paginação incremental) | listas |

## Organismos

| Organismo | Composição | Comportamento |
|---|---|---|
| `siteHeader` | menu (hambúrguer) + `logo` + `navLink`s + `searchField` (abre o overlay) + CTA "Cadastre seu bar" | fixo no topo |
| `sideMenu` | gaveta lateral escura: links principais, um destaque, acordeões "Bares por competição / por esporte / por time" | abre e fecha; acordeões |
| `searchOverlay` | painel no topo: campo, filtros "Tudo / Times / Locais / Jogos", grupos de `searchResultItem` com "Ver todos", `searchShortcut`s, "Fechar" | busca ao digitar (HTMX, com debounce); Esc fecha |
| `fixtureCard` | faixa da competição; data + `timePill`/`liveBadge`; `teamRow` x `teamRow` (ou o título, para luta e corrida); CTA "Ver bares ›"; rodapé com os canais | o card inteiro é clicável |
| `promoCard` | card de banner intercalado na grade **(futuro)** | — |
| `fixturesBoard` | barra rolável de `dateTab` com setas + grade de `fixtureCard` (4 colunas) + `promoCard` | abas via HTMX, atualizando a URL |
| `venueCard` | `imageCarousel` + `badge`s; nome + `rating`; `venueMeta`; `fixtureMini`; tags de comodidade (rolagem horizontal) | hover destaca o pino; borda de destaque quando selecionado |
| `filterBar` | `locationField` + separador + `checkbox-chip`s de comodidade (+ tipo de local) | fixa ao rolar; mudanças via HTMX |
| `venueMap` | MapLibre (estilo claro) + `mapPin`s + "Buscar nesta área" + recentralizar + zoom cooperativo | sincroniza com a lista (ver abaixo) |
| `venueResults` | coluna da lista (`venueCard`s + `loadMore`) + coluna do `venueMap` (fixo) | lista e mapa no desktop; botão "Lista / Mapa" no mobile |
| `fixtureHero` | fundo com imagem desfocada **(futuro)** ou textura da marca; breadcrumbs; "COMPETIÇÃO \| DATA \| HORA"; `crest` + "CASA X FORA" gigante; canais; "Atualizado em" | — |
| `venueHeader` | breadcrumbs + título gigante + `brandMark` + `actionPill`s + `rating` | — |
| `venueGallery` | galeria horizontal com contador "1/6" e setas **(futuro)**; fallback: capa gráfica | — |
| `venueSideCard` | nome, endereço, Compartilhar, Como chegar, CTA "Reservar mesa" **(futuro: desabilitado, "em breve")** | fixo ao rolar |
| `venueSection` | card branco com título display: Sobre, Avaliações **(futuro)**, Próximos jogos, Horário, Comodidades, Esportes favoritos | — |
| `nearbyVenues` | carrossel de `venueCard`s próximos (PostGIS) | setas |
| `venueLocationMap` | mapa em largura total com um card de informação | — |
| `audienceCard` | card escuro com título display e a barra "Saiba mais ›" | — |
| `pitchLines` | desenho de um campo em linhas finas (SVG próprio), usado como fundo decorativo | — |
| `siteFooter` | `logo` + `socialLinks`; colunas Esportes, Times, Bairros, Competições, BRZN, Outros; barra legal; crédito do OSM | links reais para as páginas filtradas |

### Comportamento do `venueMap` (igual ao FANZO)
| Evento | Ação |
|---|---|
| hover no `venueCard` | o pino vira "destaque" |
| clique no pino | o card correspondente fica selecionado e a lista rola até ele; o pino vira "selecionado" |
| mover ou dar zoom no mapa | aparece o botão "Buscar nesta área"; ao clicar, refaz a busca com `bounds` (HTMX) |
| rolagem sobre o mapa | zoom só com Ctrl (`cooperativeGestures`) |
| recentralizar | volta para a origem da busca |
| a lista muda (HTMX) | os pinos são redesenhados e o mapa se ajusta (`fitBounds`) |

## Templates

| Template | Estrutura |
|---|---|
| `layouts/default` | `siteHeader` + `sideMenu` + `searchOverlay` + `main` + `siteFooter` |
| `templates/search` | título de página + subtítulo + `filterBar` + `venueResults` |
| `templates/detail` | duas colunas: conteúdo (seções) + coluna lateral fixa (`venueSideCard`) |

## Páginas

| Rota | Composição |
|---|---|
| `/` | banner de destaque **(futuro: promo; fallback: hero da marca)** + `fixturesBoard` ("Próximos jogos") + "Como funciona" + `siteFooter` |
| `/events/{code}/{slug}` | `fixtureHero` + `templates/search` filtrado pelo jogo |
| `/venues` | `templates/search` ("Bares para assistir jogos em Fortaleza") |
| `/venues/{slug}` | `venueHeader` + `venueGallery` + `templates/detail` (Sobre, Próximos jogos com `fixturesBoard`, Horário, Comodidades, Esportes favoritos) + `venueLocationMap` + `nearbyVenues` |
| `/about` | `aboutHero` (foto **(futuro)**, com fallback de textura e degradê) + `audienceGrid` (cards por público: Torcedor, Bar que transmite, Marca **(futuro)**) sobre o desenho de um campo + `whySection` (texto + imagem) + `partnersStrip` (carrossel de logos **(futuro)**; fallback: créditos de dados, como o OpenStreetMap) |
| busca global | `searchOverlay` (rota de fragmento: `/search?q=`) |
| erro | `emptyState` em página cheia |

## O que muda no backend para sustentar isso
- `GET /search?q=`: busca global em times, competições, locais e bairros (fragmento HTMX).
- Busca de locais com `bounds` ("Buscar nesta área") e paginação (`page`), para o "Ver mais bares".
- `nearbyVenues(slug)`: os locais mais próximos de um local (PostGIS).
- "Esportes favoritos" do local, derivados dos esportes dos jogos no seu catálogo.
- Dados futuros (fotos, nota, preço, selos, escudos) **não entram agora**: os componentes só têm os slots e os fallbacks.
