# Região visível e trocável (fim da lista fixa de Fortaleza)

## Por quê
Hoje o site inteiro depende de Fortaleza escrita no código: 9 bairros com coordenadas em `Neighborhoods.java`, `city = "Fortaleza"` no seed, o centro `FORTALEZA` no mapa e "em Fortaleza" nos textos e no SEO. O torcedor não vê de onde vêm os dados nem consegue trocar.

## O que muda para o usuário
- O header mostra sempre a região ativa: `📍 Fortaleza e região ▾`. Busca, mapa, textos e títulos usam essa região.
- O seletor lista as regiões que têm bares (hoje só Fortaleza), "Usar minha localização" e "Mais cidades em breve".
- A região é um filtro como os outros: `?region=fortaleza` na URL (em `/venues`, na home e na página do jogo). O campo "Perto de" da barra de filtros mostra os bairros da região ativa.
- Prioridade: URL, depois o cookie `brzn_region` (última escolha), depois o padrão do `.env`.

## Modelo
- **Região = cidade dos bares.** Não é entidade nova: sai de `place.city` e `place.state`. O slug vem do nome da cidade (`fortaleza`). O centro é o centroide dos bares da cidade (PostGIS).
- **Bairros saem dos dados:** `place.neighborhood` agrupado por cidade, com o centroide dos bares de cada bairro. `Neighborhoods.java` deixa de existir.
- "e região": a busca parte do centro da região ativa e ordena por distância, entre os bares das cidades atendidas. Uma cidade vizinha (ex.: Caucaia) entra se estiver em `BRZN_REGIONS`.
- **Cidades atendidas são configuráveis:** `BRZN_REGIONS` (slugs separados por vírgula) diz quais cidades o sistema exibe. Uma cidade só aparece no seletor, na busca, no rodapé e na busca global se estiver na lista e tiver bares. Bares de cidades fora da lista continuam no banco, mas não são exibidos. Abrir uma cidade = cadastrar os bares + incluir o slug no `.env`, sem mexer no código.
- **Padrão:** `BRZN_DEFAULT_REGION` (slug), que precisa estar em `BRZN_REGIONS`. Os dois são validados no `BrznProperties` (lista vazia ou padrão fora da lista impedem a subida, com a mensagem do que corrigir). Substituem `BRZN_SEARCH_DEFAULT_NEIGHBORHOOD`. Região desconhecida ou fora da lista na URL cai no padrão.
- **Seed:** `venues.csv` ganha as colunas `city` e `state`, e o seeder não escreve mais Fortaleza no código.

## API
- `GET /api/v1/regions`: regiões com `slug`, `name`, `state`, `label` ("Fortaleza e região"), centro, número de bares e qual é a padrão.
- `region` passa a ser aceito em `/venues`, `/search-options` e `/navigation`. Os bairros e os links do rodapé, do menu e da busca global saem da região. `neighborhoodHref` leva `region` e `neighborhood`.

## Frontend
- `useRegion()`: região ativa (query, cookie, padrão), troca e persistência no cookie.
- `SiteRegionPicker` no header. O "Perto de" usa os bairros da região.
- O centro do mapa e os textos e SEO ("Bares em {região}") saem da região. Somem o `FORTALEZA` do `styles.ts` e os "em Fortaleza" fixos.

## Abordagens consideradas
- **GPS automático ou IP → capital:** fica para quando houver bares em outras cidades. Hoje levaria a listas vazias. O seletor já é o ponto onde a detecção vai entrar.
- **Geocodificação livre (Nominatim):** depende de serviço externo e não acrescenta nada enquanto os dados são de uma cidade.
- **Escolhida:** região derivada dos dados, explícita no header e trocável por filtro.

## Fora do escopo
Detecção por IP, autocomplete de endereço e páginas por cidade (`/fortaleza/...`).
