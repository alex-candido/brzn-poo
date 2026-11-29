// Estilos de mapa avaliados no /styleguide (todos vetoriais, abertos para o MapLibre).
// Fonte única: o mapa da aplicação usa BRZN_MAP_STYLE; os demais ficam para comparação.

export const MAP_STYLES = {
  "openfreemap-positron": {
    name: "OpenFreeMap · Positron",
    url: "https://tiles.openfreemap.org/styles/positron",
    notes: "Claro e dessaturado (o mais próximo do FANZO). Gratuito, sem chave e sem limite.",
  },
  "openfreemap-liberty": {
    name: "OpenFreeMap · Liberty",
    url: "https://tiles.openfreemap.org/styles/liberty",
    notes: "Colorido, estilo Google. Gratuito e sem chave, mas os pinos destacam menos.",
  },
  "openfreemap-bright": {
    name: "OpenFreeMap · Bright",
    url: "https://tiles.openfreemap.org/styles/bright",
    notes: "OSM clássico, muitas cores. Gratuito e sem chave; compete com a marca.",
  },
  "carto-positron": {
    name: "CARTO · Positron",
    url: "https://basemaps.cartocdn.com/gl/positron-gl-style/style.json",
    notes: "Claro e limpo, ótima tipografia. Gratuito com atribuição (limites para uso comercial).",
  },
  "carto-voyager": {
    name: "CARTO · Voyager",
    url: "https://basemaps.cartocdn.com/gl/voyager-gl-style/style.json",
    notes: "Claro com cores suaves. Gratuito com atribuição (limites para uso comercial).",
  },
  "carto-dark-matter": {
    name: "CARTO · Dark Matter",
    url: "https://basemaps.cartocdn.com/gl/dark-matter-gl-style/style.json",
    notes: "Escuro: casa com o \"Gramado à noite\". Gratuito com atribuição (limites comerciais).",
  },
} satisfies Record<string, { name: string; url: string; notes: string }>;

/** Estilo usado pela aplicação. */
export const BRZN_MAP_STYLE = MAP_STYLES["openfreemap-positron"].url;

/** Centro de Fortaleza (Praça do Ferreira). */
export const FORTALEZA: [number, number] = [-38.527, -3.7275];
