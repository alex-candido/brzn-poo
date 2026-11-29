// BRZN POO: JS da aplicação (fonte). O esbuild gera assets/builds/application.js.
// Ícones (Lucide), mapa dos locais (MapLibre + OpenFreeMap), HTMX e "usar minha localização".
import htmx from "htmx.org";
import maplibregl from "maplibre-gl";
import { createIcons, icons } from "lucide";

window.htmx = htmx;

(function () {
  const STYLE = "https://tiles.openfreemap.org/styles/liberty";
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
      new maplibregl.Marker({ color: "#059669" })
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

  function init() { renderIcons(); renderMap(); bindLocation(); }

  document.addEventListener("DOMContentLoaded", init);
  document.addEventListener("htmx:afterSwap", init);
})();
