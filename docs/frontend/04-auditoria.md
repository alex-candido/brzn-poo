# Auditoria visual das páginas (BRZN × FANZO)

Feita em 2026-11-29, comparando as duas na mesma largura (1920px) e inspecionando as medidas no DOM.

## Problemas transversais
| # | Problema | Onde | Correção |
|---|---|---|---|
| T1 | **Capas iguais**: todo card e toda galeria tem o mesmo bloco verde listrado com o símbolo. Parece placeholder, e a lista fica monótona | cards de bar, galeria do bar | **Capa com o mapa real do local**: tiles CARTO Light (z16) em volta da coordenada, com o pino no centro. Cada bar fica diferente e a imagem é real. Quando houver foto, a foto entra no lugar |
| T2 | Informação repetida: o bairro aparece na capa e de novo na linha de baixo | card de bar | o bairro e a distância ficam só na linha de meta ("0,4 km · Meireles") |
| T3 | Títulos de seção grandes demais dentro dos cards | página do bar | `section-title` menor dentro de painéis (`panel-title`) |

## Home (`/`)
| # | Problema | Correção |
|---|---|---|
| H1 | Hero enorme com texto e botões, empurrando os jogos para baixo | banner de destaque compacto (como o banner do FANZO) |
| H2 | Título "Próximos jogos" pequeno, dentro de um painel sobreposto ao hero | título display **centralizado e gigante**, sem painel |
| H3 | Duas faixas de filtro (esporte + dia); abre em "Hoje · Futebol" com só 3 cards | **uma faixa centralizada**, "Destaques · Hoje · Amanhã · Ter 1…", com **Destaques** como padrão (todos os esportes da semana, em ordem de horário). O esporte vira filtro opcional, mostrado como um chip removível quando vem do menu |
| H4 | Grade de 3 colunas com cards largos e muito vazio | **5/4/2 colunas** com cards estreitos e **fundo em dois tons** (branco em cima, cinza embaixo), como no FANZO |

## Bares (`/venues`) e página do jogo (`/events/...`)
| # | Problema | Correção |
|---|---|---|
| V1 | Lista larga (554px) e mapa estreito (637px); no FANZO é o contrário (lista de 448px, mapa de 752px) | grade `28rem + 1fr` com mais espaço entre as colunas |
| V2 | Capas iguais (T1) | capa com o mapa real |
| V3 | Chips de comodidade cortados à direita ("So…") | rolagem horizontal com degradê na borda |
| V4 | Título 72px | 60px, como no FANZO |

## Página do bar (`/venues/{slug}`)
| # | Problema | Correção |
|---|---|---|
| B1 | Galeria de 3 blocos falsos e idênticos ("Foto em breve") | capa larga com o mapa real do local; a galeria de fotos entra quando houver fotos |
| B2 | O card lateral só aparece depois da galeria | duas colunas desde o topo: conteúdo à esquerda e o card fixo à direita, alinhado com o título |
| B3 | **Bug**: o mapa de localização mostra os pinos dos bares próximos | o mapa só lê os marcadores do próprio bloco (`data-markers`) |
| B4 | "Reservar mesa" desabilitado em limão claro parece quebrado | botão escuro e discreto, "Reservas em breve" |
