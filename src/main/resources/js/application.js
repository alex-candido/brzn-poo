// BRZN POO: JS da aplicação (fonte). O esbuild gera assets/builds/application.js.
//
// Stack de front (docs/frontend/03-design-system.md):
//   - HTMX: o que vem do servidor (filtros, painel, busca, "ver mais");
//   - Alpine.js: estado na tela (gaveta, overlay de busca, acordeões, carrosséis),
//     com os plugins Focus (foco preso em gaveta/modal) e Collapse (acordeões);
//   - js/map/: o mapa (MapLibre) sincronizado com a lista de bares.
import htmx from "htmx.org";
import Alpine from "alpinejs";
import focus from "@alpinejs/focus";
import collapse from "@alpinejs/collapse";
import maplibregl from "maplibre-gl";
import { createIcons, icons } from "lucide";
import { createPin, clusterHtml, meHtml } from "./map/pins.js";
import { MAP_STYLES } from "./map/styles.js";
import { VenueMap } from "./map/venue-map.js";

window.htmx = htmx;
Alpine.plugin(focus);
Alpine.plugin(collapse);
Alpine.store("ui", { menu: false, search: false });
window.Alpine = Alpine;
Alpine.start();

let venueMap = null;

function renderIcons() {
  createIcons({ icons });
}

/** (Re)cria o mapa quando a página ou o bloco de busca é (re)desenhado. */
function renderMap() {
  const el = document.getElementById("venue-map");
  if (venueMap && venueMap.el === el) return;
  if (venueMap) { venueMap.destroy(); venueMap = null; }
  if (el) venueMap = new VenueMap(el);
}

// hover no card destaca o pino (delegação: vale para cards que chegam depois)
document.addEventListener("mouseover", (e) => {
  const card = e.target.closest?.("[data-marker]");
  if (card && venueMap && venueMap.scope.contains(card)) venueMap.highlight(card.dataset.slug, true);
});
document.addEventListener("mouseout", (e) => {
  const card = e.target.closest?.("[data-marker]");
  if (card && venueMap && !card.contains(e.relatedTarget)) venueMap.highlight(card.dataset.slug, false);
});

// escolher um bairro desfaz a "minha localização" (antes de o HTMX enviar o formulário)
document.addEventListener("change", (e) => {
  if (!e.target.matches?.("[data-clear-location]")) return;
  const form = e.target.form;
  form.querySelector("#lat").value = "";
  form.querySelector("#lng").value = "";
}, true);

// "Usar minha localização"
document.addEventListener("click", (e) => {
  const button = e.target.closest?.("[data-use-location]");
  if (!button || !navigator.geolocation) return;
  const form = document.getElementById("search-form");
  navigator.geolocation.getCurrentPosition((pos) => {
    form.querySelector("#lat").value = pos.coords.latitude.toFixed(6);
    form.querySelector("#lng").value = pos.coords.longitude.toFixed(6);
    form.querySelectorAll("input[name=neighborhood]").forEach((r) => { r.checked = false; });
    htmx.trigger(form, "change");
  });
});

// /styleguide: mini-mapas de cada estilo, com os pinos em todos os estados
function renderStyleDemos() {
  document.querySelectorAll("[data-map-demo]").forEach((el) => {
    if (el.dataset.ready) return;
    el.dataset.ready = "1";
    const demo = new maplibregl.Map({ container: el, style: MAP_STYLES[el.dataset.mapDemo].url,
      center: [-38.4975, -3.733], zoom: 13.2, interactive: false, attributionControl: { compact: true } });
    const add = (element, lngLat, anchor) => new maplibregl.Marker({ element, anchor }).setLngLat(lngLat).addTo(demo);
    const html = (s) => { const d = document.createElement("div"); d.innerHTML = s; return d.firstElementChild; };
    add(createPin("default"), [-38.5065, -3.7262], "bottom");
    add(createPin("default"), [-38.4925, -3.7385], "bottom");
    add(createPin("hover"), [-38.4875, -3.7300], "bottom");
    add(createPin("selected"), [-38.4990, -3.7345], "bottom");
    add(html(clusterHtml(12)), [-38.5040, -3.7375], "center");
    add(html(meHtml()), [-38.4950, -3.7250], "center");
  });
}

document.addEventListener("DOMContentLoaded", () => { renderIcons(); renderMap(); renderStyleDemos(); });

document.addEventListener("htmx:afterSwap", (e) => {
  renderIcons();
  // "Ver mais bares": só acrescenta os pinos novos; outros swaps redesenham o mapa
  if (e.detail.target.id === "venue-list" && venueMap) {
    venueMap.addPins(e.detail.target.querySelectorAll("[data-marker]"));
  } else {
    renderMap();
  }
});
