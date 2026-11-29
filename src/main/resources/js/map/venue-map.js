// Mapa da busca de bares, sincronizado com a lista (comportamento do FANZO):
//   - hover no card destaca o pino; clique no pino seleciona o card e rola a lista até ele;
//   - mover o mapa mostra "Buscar nesta área" (preenche os bounds do formulário e refaz a busca);
//   - zoom só com Ctrl + rolagem (cooperativeGestures), para não sequestrar a rolagem da página;
//   - "Ver mais bares" acrescenta pinos dos cards novos sem recriar o mapa.
import maplibregl from "maplibre-gl";
import { createPin } from "./pins.js";
import { BRZN_MAP_STYLE } from "./styles.js";

const LOCALE = {
  "CooperativeGesturesHandler.WindowsHelpText": "Use Ctrl + rolagem para dar zoom no mapa",
  "CooperativeGesturesHandler.MacHelpText": "Use ⌘ + rolagem para dar zoom no mapa",
  "CooperativeGesturesHandler.MobileHelpText": "Use dois dedos para mover o mapa",
};

export class VenueMap {
  constructor(el) {
    this.el = el;
    this.pins = new Map(); // slug -> { marker, el }
    this.selected = null;
    this.origin = [parseFloat(el.dataset.originLng), parseFloat(el.dataset.originLat)];
    this.map = new maplibregl.Map({
      container: el,
      style: BRZN_MAP_STYLE,
      center: this.origin,
      zoom: parseFloat(el.dataset.zoom || "13"),
      cooperativeGestures: true,
      locale: LOCALE,
      attributionControl: { compact: true },
      // busca de bares não precisa girar nem inclinar o mapa (como no FANZO): os pinos ficam em pé
      dragRotate: false,
      pitchWithRotate: false,
      touchPitch: false,
    });
    this.map.touchZoomRotate.disableRotation();
    this.map.keyboard.disableRotation();
    this.map.addControl(new maplibregl.NavigationControl({ showCompass: false }), "top-right");
    // de onde vêm os pinos: o bloco indicado em data-markers (página do bar) ou a página toda (busca)
    this.scope = el.dataset.markers ? document.querySelector(el.dataset.markers) : document;
    this.addPins(this.scope.querySelectorAll("[data-marker]"));
    this.fit();
    this.bindAreaSearch();
    this.bindRecenter();
  }

  /** Cria os pinos dos cards ainda sem pino. */
  addPins(cards) {
    cards.forEach((card) => {
      const slug = card.dataset.slug;
      if (!slug || this.pins.has(slug)) return;
      const el = createPin(card.hasAttribute("data-selected") ? "selected" : "default");
      el.pin.setAttribute("aria-label", card.dataset.name);
      el.pin.addEventListener("click", (e) => { e.stopPropagation(); this.select(slug, true); });
      const marker = new maplibregl.Marker({ element: el, anchor: "bottom" })
        .setLngLat([parseFloat(card.dataset.lng), parseFloat(card.dataset.lat)])
        .addTo(this.map);
      this.pins.set(slug, { marker, el });
      if (card.hasAttribute("data-selected")) this.selected = slug;
    });
  }

  fit() {
    if (this.pins.size < 2) return;
    const bounds = new maplibregl.LngLatBounds();
    this.pins.forEach(({ marker }) => bounds.extend(marker.getLngLat()));
    this.map.fitBounds(bounds, { padding: 56, maxZoom: 15, duration: 0 });
  }

  /** Hover no card: destaca o pino (sem perder o selecionado). */
  highlight(slug, on) {
    const pin = this.pins.get(slug);
    if (!pin || slug === this.selected) return;
    pin.el.setState(on ? "hover" : "default");
  }

  /** Seleciona um bar: pino limão, card com contorno e, se veio do mapa, rola a lista até ele. */
  select(slug, scroll) {
    if (this.selected && this.pins.has(this.selected)) {
      this.pins.get(this.selected).el.setState("default");
      document.getElementById("venue-" + this.selected)?.classList.remove("card-selected");
    }
    this.selected = slug;
    this.pins.get(slug)?.el.setState("selected");
    const card = document.getElementById("venue-" + slug);
    if (card) {
      card.classList.add("card-selected");
      if (scroll) card.scrollIntoView({ behavior: "smooth", block: "center" });
    }
  }

  bindAreaSearch() {
    const button = document.getElementById("search-area");
    const form = document.getElementById("search-form");
    if (!button || !form) return;
    // só mostra depois que a pessoa mexe no mapa (não no fitBounds inicial)
    this.map.on("moveend", (e) => { if (e.originalEvent) button.classList.remove("hidden"); });
    button.addEventListener("click", () => {
      const b = this.map.getBounds();
      const set = (name, value) => { form.querySelector(`[data-bounds="${name}"]`).value = value.toFixed(6); };
      set("swLat", b.getSouth()); set("swLng", b.getWest()); set("neLat", b.getNorth()); set("neLng", b.getEast());
      window.htmx.trigger(form, "change");
    });
  }

  bindRecenter() {
    document.getElementById("recenter")?.addEventListener("click", () => {
      if (this.pins.size > 1) this.fit();
      else this.map.flyTo({ center: this.origin, zoom: 14 });
    });
  }

  destroy() {
    this.map.remove();
  }
}
