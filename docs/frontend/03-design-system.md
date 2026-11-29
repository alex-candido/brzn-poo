# BRZN POO: design system

Identidade **"Gramado à noite"**: o verde-campo escuro do gramado sob os refletores e o verde-limão elétrico da luz do estádio. A estrutura das telas segue o FANZO (`01-fanzo-mapeamento.md`); a identidade é própria.

Ao vivo: **`/docs/brand`** mostra a logomarca, as cores, as fontes, os componentes e o mapa, renderizados com o código real do app (componentes em `frontend/app/components/docs/`).

## 1. Onde fica cada coisa

Tudo fica em `src/main/resources/assets/`, como no Rails:

| Arquivo | Conteúdo |
|---|---|
| `assets/stylesheets/application.tailwind.css` | **Tokens** (variáveis `--brzn-*` em `:root`) e **componentes base** (`@layer components`, com `@apply`) |
| `tailwind.config.js` | Liga os tokens ao Tailwind (cores, fontes, sombras, texturas) e define onde procurar classes |
| `assets/builds/application.css` | CSS **compilado** (não versionado), servido em `/assets/application.css` |
| `src/main/resources/js/application.js` | **fonte** do JS (importa `htmx.org`, `maplibre-gl` e `lucide` do npm) |
| `assets/builds/application.js` | **bundle** gerado pelo esbuild, servido em `/assets/application.js` |
| `package.json` | versões fixas das dependências de front e scripts `build`/`watch` (esbuild + Tailwind) |
| `assets/images/` | marca e favicon, servidos em `/assets/...` |
| `templates/components/atoms.pug`, `molecules.pug`, `organisms/` | Componentes Pug (mixins) que usam as classes acima |

**Build (como `jsbundling-rails` + `tailwindcss-rails`):** `npm run build` gera os dois arquivos em `assets/builds/`.

**Compilação:**
- no desenvolvimento, `docker compose up assets dev`: o serviço `assets` recompila o JS e o CSS a cada mudança;
- no build, o estágio `assets` do `Dockerfile` roda `npm ci && npm run build` antes do Maven empacotar.

## 2. Tokens

As cores são variáveis CSS no formato `R G B`. O `tailwind.config.js` as lê com `rgb(var(--brzn-x) / <alpha-value>)`, então a opacidade funciona (`bg-pitch-900/80`). **Para mudar a identidade, mude só o `:root` do `application.tailwind.css`.**

### Cores
| Token | Variável | Hex | Uso |
|---|---|---|---|
| `pitch-950` | `--brzn-pitch-950` | `#05110c` | rodapé, fundo mais escuro |
| `pitch-900` | `--brzn-pitch-900` | `#0a1f16` | **cor-base**: header, heroes, botão escuro, pílula de hora, escudo |
| `pitch-800` | `--brzn-pitch-800` | `#0f2e20` | capa gráfica (`.cover`), hover do botão escuro |
| `pitch-700` | `--brzn-pitch-700` | `#16402c` | ícones sobre fundo claro |
| `pitch-600` | `--brzn-pitch-600` | `#1f5a3d` | detalhes |
| `volt-300` | `--brzn-volt-300` | `#dcff6b` | hover do botão primário |
| `volt-400` | `--brzn-volt-400` | `#c8f53a` | **destaque**: CTA, item ativo, hora, pino selecionado, símbolo |
| `volt-500` | `--brzn-volt-500` | `#aedb14` | sublinhado da aba ativa, contorno do card selecionado, estrelas |
| `ink` | `--brzn-ink` | `#121614` | texto principal |
| `mist` | `--brzn-mist` | `#f3f5f1` | fundo da página, fundo de blocos internos |
| `line` | `--brzn-line` | `#e2e7df` | bordas e divisores |
| `muted` | `--brzn-muted` | `#6b756e` | texto secundário, rótulos |
| `live` | `--brzn-live` | `#ff3b30` | selo "AO VIVO" |

**Contraste:** o `volt-400` é usado sobre `pitch-900` ou como fundo com texto `pitch-900`. Nunca é texto sobre branco, porque o contraste fica baixo.

### Tipografia
| Família | Token | Uso |
|---|---|---|
| **Barlow Condensed** 700/800, itálico | `font-display` | títulos (classe `.display`), abas de data, hora, escudos |
| **Barlow** 400/500/600/700 | `font-sans` | texto e interface |

As duas vêm do Google Fonts, carregadas no layout.

### Sombras e texturas
| Token | Uso |
|---|---|
| `shadow-card` | cards em repouso |
| `shadow-lift` | cards no hover |
| `bg-stripes` | "gramado listrado": textura no lugar de fotos que ainda não temos |

## 3. Componentes base (`@apply`)

| Grupo | Classes | Para quê |
|---|---|---|
| Layout | `.container-page`, `.section`, `.section-dark` | largura máxima e respiro; seção clara ou escura |
| Tipografia | `.display`, `.page-title`, `.section-title`, `.card-title`, `.eyebrow`, `.lead` | títulos condensados; rótulo pequeno em caixa alta; texto de apoio |
| Superfícies | `.card`, `.card-hover`, `.card-selected`, `.panel`, `.cover` | cards (com e sem respiro), estados de hover e seleção, capa gráfica |
| Botões | `.btn-primary`, `.btn-dark`, `.btn-outline`, `.btn-ghost`, `.btn-sm`, `.btn-icon` | CTA (limão), escuro, contorno, discreto, pequeno, redondo só com ícone |
| Pílulas | `.pill`, `.pill-time`, `.pill-live` + `.live-dot`, `.tag` | hora, ao vivo, tags de comodidade |
| Filtros | `.chip`, `.chip-active` | chips de comodidade (alternáveis) |
| Selos | `.badge-premium`, `.badge-bookable` | selos sobre a foto do bar **(futuro)** |
| Formulários | `.input-pill`, `.select-pill` | busca e seleção em pílula |
| Navegação | `.nav-link`, `.nav-link-active`, `.date-tab`, `.date-tab-active`, `.breadcrumb`, `.breadcrumb-item` | header, abas de data, trilha |
| Times | `.crest`, `.crest-lg`, `.versus` | escudo (monograma enquanto não há imagem) e o "x" |
| Mapa | `.map-frame`, `.map-pin`, `.map-control` | moldura do mapa, pinos, botões sobre o mapa |

**Regras:**
1. Um padrão que se repete em dois lugares vira classe aqui, e não uma lista de utilitários copiada.
2. Utilitários soltos só para ajustes de layout pontuais (`mt-3`, `grid-cols-2`...).
3. Estados (`-active`, `-selected`) são classes separadas, para o template só alternar a classe.

## 4. Marca

| Peça | Descrição |
|---|---|
| **Símbolo** | **"Arquibancada"**: o estádio visto de cima, com dois anéis de arquibancada em volta do gramado, inclinado (-12°) para dar movimento. É abstrato, em uma cor (`currentColor`): limão sobre o escuro e verde-campo sobre o claro. Mixin `+symbol(cls)` e o arquivo `assets/images/brzn-symbol.svg` |
| **Wordmark** | `BRZN` em Barlow Condensed ExtraBold Itálico |
| **Selo** (`+brandMark`) | duas barras inclinadas em limão (velocidade), ao lado dos títulos grandes |
| **Ícone de app / favicon** | o símbolo em limão sobre um quadrado arredondado verde-campo (`assets/images/favicon.svg`) |

## 5. Ícones
**Lucide**, com o mesmo traço fino e monocromático dos ícones do FANZO. Uso: `+icon('map-pin', 'h-4 w-4')`.

| Conceito | Ícone |
|---|---|
| Telão / várias TVs | `monitor`, `tv` |
| Som do jogo | `volume-2` |
| Área externa | `trees` |
| Wi-Fi | `wifi` |
| Serve comida | `utensils` |
| Pet friendly | `paw-print` |
| Ar-condicionado | `snowflake` |
| Acessível | `accessibility` |
| Estacionamento | `square-parking` |

## 6. Stack de comportamento

| Camada | Ferramenta | Responsável por |
|---|---|---|
| Servidor → tela | **HTMX** | filtros, painel de jogos, busca global, autocomplete de bairros, "ver mais" (fragmentos Pug) |
| Estado na tela | **Alpine.js** + plugins **Focus** e **Collapse** | gaveta do menu, overlay de busca, acordeões, carrossel, sincronia entre card e pino do mapa |
| Nativo | `<dialog>`, `<details>`, CSS scroll-snap | modais simples, acordeões sem estado, carrosséis |

Tudo entra no bundle `assets/builds/application.js` (esbuild), com versões fixas no `package.json`. Não há CDN. Os componentes de referência são o **Pines UI** (Alpine + Tailwind), adaptados ao nosso visual.

## 7. Mapa

| Item | Escolha |
|---|---|
| Biblioteca | **MapLibre GL** (vetorial, aberta) |
| Estilo | **OpenFreeMap · Positron**: claro e dessaturado, sem chave e sem limite (`js/map/styles.js`, `BRZN_MAP_STYLE`). Comparação ao vivo no `/styleguide` |
| Pinos | gota com o símbolo Arquibancada: **padrão** (branco), **destaque** (verde-campo, no hover do card), **selecionado** (limão, maior), **agrupamento** (bolha com a quantidade) e **você está aqui** (ponto azul pulsante). Mesmo desenho no Pug (`+mapPin`) e no JS (`js/map/pins.js`) |
| Interações | zoom cooperativo (Ctrl + rolagem), "Buscar nesta área", sincronia entre card e pino, recentralizar |
