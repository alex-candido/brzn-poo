// BRZN POO: JS da aplicação (fonte). O esbuild gera assets/builds/application.js.
// Ícones (Lucide), mapa dos locais (MapLibre + OpenFreeMap), HTMX e "usar minha localização".
//
// Stack de front (docs/frontend/03-design-system.md):
//   - HTMX: o que vem do servidor (filtros, painel, busca, autocomplete);
//   - Alpine.js: estado na tela (gaveta, overlay, acordeões, carrossel, card x pino do mapa),
//     com os plugins Focus (foco preso em gaveta/modal) e Collapse (acordeões);
//   - HTML nativo quando basta (<dialog>, <details>, scroll-snap).
import htmx from "htmx.org";
import Alpine from "alpinejs";
import focus from "@alpinejs/focus";
import collapse from "@alpinejs/collapse";
import maplibregl from "maplibre-gl";
import { createIcons, icons } from "lucide";
import { createPin, clusterHtml, meHtml } from "./map/pins.js";
import { MAP_STYLES, BRZN_MAP_STYLE, FORTALEZA } from "./map/styles.js";

window.htmx = htmx;
Alpine.plugin(focus);
Alpine.plugin(collapse);
window.Alpine = Alpine;
Alpine.start();

(function () {
  const STYLE = BRZN_MAP_STYLE;
  let map = null;

  function renderIcons() {
    createIcons({ icons });
  }

  function renderMap() {
    const el = document.getElementById("venue-map");
    if (!el) return;
    if (map) { map.remove(); map = null; }

    const markers = [...document.querySelectorAll("[data-marker]")].map((m) => ({
      slug: m.dataset.slug, name: m.dataset.name, lat: parseFloat(m.dataset.lat), lng: parseFloat(m.dataset.lng),
    }));
    const origin = [parseFloat(el.dataset.originLng), parseFloat(el.dataset.originLat)];

    map = new maplibregl.Map({ container: el, style: STYLE, center: origin, zoom: 13, attributionControl: true });
    map.addControl(new maplibregl.NavigationControl({ showCompass: false }), "top-right");

    const bounds = new maplibregl.LngLatBounds();
    markers.forEach((m) => {
      const link = document.createElement("a");
      link.href = "/venues/" + m.slug;
      link.textContent = m.name;
      link.style.fontWeight = "600";
      new maplibregl.Marker({ element: createPin("default"), anchor: "bottom" })
        .setLngLat([m.lng, m.lat])
        .setPopup(new maplibregl.Popup({ offset: 24 }).setDOMContent(link))
        .addTo(map);
      bounds.extend([m.lng, m.lat]);
    });
    if (markers.length > 1) map.fitBounds(bounds, { padding: 48, maxZoom: 15 });
  }

  function bindLocation() {
    const button = document.getElementById("use-location");
    const form = document.getElementById("search-form");
    if (!button || !form || button.dataset.bound) return;
    button.dataset.bound = "1";
    button.addEventListener("click", () => {
      if (!navigator.geolocation) return;
      navigator.geolocation.getCurrentPosition((pos) => {
        form.querySelector("#lat").value = pos.coords.latitude.toFixed(6);
        form.querySelector("#lng").value = pos.coords.longitude.toFixed(6);
        htmx.trigger(form, "change");
      });
    });
    // escolher um bairro desfaz a "minha localização"
    form.querySelector("[data-clear-location]").addEventListener("change", () => {
      form.querySelector("#lat").value = "";
      form.querySelector("#lng").value = "";
    }, true);
  }

  // /styleguide: mini-mapas de cada estilo, com os pinos em todos os estados
  function renderStyleDemos() {
    document.querySelectorAll("[data-map-demo]").forEach((el) => {
      if (el.dataset.ready) return;
      el.dataset.ready = "1";
      const style = MAP_STYLES[el.dataset.mapDemo];
      const demo = new maplibregl.Map({ container: el, style: style.url, center: [-38.4975, -3.733], zoom: 13.2,
        interactive: false, attributionControl: { compact: true } });
      const add = (element, lngLat) => new maplibregl.Marker({ element, anchor: element.classList.contains("map-pin") ? "bottom" : "center" }).setLngLat(lngLat).addTo(demo);
      add(createPin("default"), [-38.5065, -3.7262]);
      add(createPin("default"), [-38.4925, -3.7385]);
      add(createPin("hover"), [-38.4875, -3.7300]);
      add(createPin("selected"), [-38.4990, -3.7345]);
      const cluster = document.createElement("div"); cluster.innerHTML = clusterHtml(12);
      add(cluster.firstElementChild, [-38.5140, -3.7410]);
      const me = document.createElement("div"); me.innerHTML = meHtml();
      add(me.firstElementChild, [-38.5030, -3.7425]);
    });
  }

  function init() { renderIcons(); renderMap(); renderStyleDemos(); bindLocation(); }

  document.addEventListener("DOMContentLoaded", init);
  document.addEventListener("htmx:afterSwap", init);
})();
