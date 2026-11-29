# Frontend do FANZO: mapeamento (referência para o BRZN)

Levantado em 2026-11-29, navegando em fanzo.com (home, busca de bares, página do jogo e página do bar) e inspecionando o DOM. Serve de **referência de UX**. O BRZN não copia marca, cores, logos, imagens nem textos (RNF04 do `brzn`).

## 1. Stack e fundamentos

| Item | FANZO |
|---|---|
| Framework | Next.js (SSR) + Tailwind |
| Mapa | **Google Maps JS** com **Advanced Markers** (`gmp-advanced-marker`) e marcadores em imagem própria (padrão, premium e selecionado) |
| Ícones | SVG inline próprios (`fill-current`), traço simples e monocromático |
| Tipografia | Duas famílias: **"Condensed"** (display, caixa alta, títulos de 36–72px) e **"Regular"** (texto, com pesos de 100 a 900). Uma grotesca geométrica |
| Cores (tokens `:root`) | `--primary #fed900` (amarelo da marca), `--darkGrey #332f2c` (texto), `--offWhite #fafafa` (fundo), `--veryLightGrey #efeeee` (bordas), `--positive #00c89c` (selo "premium"), `--errorRed` |
| Raio e sombra | Cards com raio pequeno (4–8px) e sombra suave. CTAs em pílula. Tempo em "pill" preto com texto amarelo |
| Toasts e carrossel | react-toastify e Swiper |

## 2. Estrutura global

- **Header fixo**, chapado na cor da marca: menu hambúrguer (mega-menu com competições por esporte), logo, links (Matches, Bars, App, TV Guide, About), **busca global** em pílula ("times, competições e locais") e o CTA "Sign up".
- **Breadcrumbs** em pílulas pequenas no topo das páginas internas.
- **Títulos de seção** em fonte condensada, caixa alta e muito grandes, acompanhados de um ícone da marca (o "anel").

## 3. Páginas

### 3.1 Home (`/`)
1. Banner de campanha, grande e com imagem.
2. **"Upcoming fixtures"**:
   - abas de data numa barra rolável com setas: `BIG FIXTURES · TODAY · TOMORROW · TUE 1 · WED 2…`, com a ativa sublinhada;
   - **grade de cards de jogo** em 4 colunas, com cards de publicidade intercalados.
3. Notícias e estudos de caso. Rodapé.

**Card de jogo:**
- faixa da competição no topo (caixa alta, cinza);
- data à esquerda e **hora em pílula preta**;
- times empilhados, cada um com escudo e nome, separados por um "v" pequeno;
- CTA em pílula **"Find venues ›"**;
- canal no rodapé ("SKY SPORTS PREMIER LEAGUE", "ITV 1 + MORE").
- Lutas mostram a foto do atleta e a bandeira; corridas mostram só o título ("Abu Dhabi Grand Prix · Race").

### 3.2 Página do jogo (`/bars-showing/{id}/{slug}`)
- **Hero** com foto desfocada ao fundo e breadcrumbs.
- Linha "COMPETIÇÃO | DATA | HORA", com a hora destacada na cor da marca.
- Escudos e "CASA V FORA" em fonte condensada gigante.
- O canal e o selo "Info updated {data}".
- Em seguida, o **mesmo componente de busca** da página de bares, já filtrado pelo jogo.

### 3.3 Busca de bares (`/bars-pubs`)
- **Barra de filtros:**
  - campo de localização com **autocomplete** ("Manchester", "Manchester NH, USA"...); ao escolher, a URL vira `?location=lat,lng&locationOverride=Nome`;
  - **chips de comodidade** em pílula: Garden, Outdoor screen, Is bookable, Big screen, Wifi, Serves food, Pet friendly. Cada um alterna o filtro e a URL (`?facilities=hasBigScreen`).
- **Layout em duas colunas:** a lista de cards à esquerda e o **mapa fixo (sticky)** à direita, com bordas arredondadas.
- **Card do bar:**
  - **carrossel de fotos** com pontos e setas;
  - **selos** sobre a foto: `bookable`, `premium` e patrocínios;
  - nome em negrito, com **estrelas e o número de avaliações** à direita;
  - "0,4 km · Cidade · ££";
  - **ícones de som e de tela** (o jogo passa com som? tem telão?);
  - o bloco **"UPCOMING FIXTURE"**, com data, hora em pílula e escudos dos times;
  - as **tags** de comodidade em pílulas cinza;
  - no hover, **borda amarela** no card.
- "See more bars": paginação incremental.

**Mapa:**
- Estilo **claro e dessaturado**, para os pinos se destacarem.
- **Zoom cooperativo:** "Pressione Ctrl e role para aplicar zoom", para não sequestrar a rolagem da página.
- **Pinos em contorno** (gota branca com borda preta). O premium tem uma **estrela** dentro.
- **Hover no card** → o pino correspondente vira o **"selecionado"** (amarelo, preenchido, com estrela).
- **Clique no pino** → a lista **rola até o card** daquele bar.
- **"Search this area"**: um botão no canto inferior esquerdo que refaz a busca com a área visível.
- Botão de **recentralizar/tela cheia** no canto inferior direito.

### 3.4 Página do bar (`/bar/{id}/{slug}`)
- Breadcrumbs: `FANZO › SPORTS BARS › CIDADE › BAR`.
- **Título gigante** em fonte condensada, com o ícone da marca.
- **Ações em pílula:** Web, Phone, Directions, mais a nota (4.5★ e o número de avaliações).
- **Galeria horizontal** de fotos, com contador "1/6" e setas.
- **Card lateral fixo:** nome, endereço, "Share", "Directions" e o CTA grande **"Book a table"**.
- Seções:
  - About this venue;
  - Reviews;
  - **Upcoming fixtures** (as mesmas abas de data e cards de jogo da home);
  - **Opening hours**;
  - **Facilities**;
  - **Favourite sports**;
  - **Bares próximos** (carrossel de cards).

## 4. Ações e eventos (resumo)

| Ação | Resultado |
|---|---|
| Aba de data | Filtra os cards de jogo sem recarregar a página |
| "Find venues" | Leva à página do jogo, com a busca filtrada |
| Digitar a localização | Abre o autocomplete; ao escolher, recentraliza e refaz a busca |
| Chip de comodidade | Alterna o filtro, atualiza a URL e refaz a busca |
| Hover no card | Destaca o pino |
| Clique no pino | Rola até o card |
| Mover o mapa | Aparece "Search this area", que refaz a busca pela área visível |
| Ctrl + rolagem no mapa | Zoom (sem o Ctrl, a página rola) |
| Carrossel do card | Troca de foto sem sair da lista |
| Card ou nome do bar | Abre a página do bar |
| "Directions" | Abre a rota no app de mapas |

### 3.5 About (`/about`)
Página institucional, em blocos de largura total e com uma **linha vertical decorativa** à esquerda atravessando todas as seções:
1. **Hero**: foto de torcida em tela cheia, escurecida; título display gigante "ABOUT US" e uma frase de missão em texto grande.
2. **"Diga quem você é, nós dizemos como resolvemos seu problema"**: fundo cinza-escuro com o **desenho de um campo em linhas finas** (decorativo); título display gigante, com algumas palavras em itálico; **grade de cards por público** (torcedor, bar que transmite, marca, detentor de direitos, emissora). Cada card escuro tem o título display e uma barra "Learn more ›".
3. **"Why we exist"**: fundo preto, duas colunas: o texto (3 parágrafos) e a foto P&B da torcida comemorando.
4. **"Our partners"**: fundo na cor da marca, o símbolo da marca gigante cortado ao fundo, e um **carrossel de logos** em cards brancos com setas.
5. Rodapé padrão.
