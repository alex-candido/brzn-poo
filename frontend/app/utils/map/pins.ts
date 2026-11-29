// Pinos do mapa do BRZN (mesmo desenho do componente <SharedMapPin>).
// Estados: default (contorno), hover (destaque), selected (selecionado), cluster (agrupamento) e me (você está aqui).

const DROP = "M18 2C9.7 2 3 8.6 3 16.8c0 10.6 12.5 22.6 14 24a1.4 1.4 0 0 0 2 0C20.5 39.4 33 27.4 33 16.8 33 8.6 26.3 2 18 2z";

// o símbolo "Arquibancada" em miniatura, centralizado na cabeça do pino
const mark = (color: string) => `
  <svg x="8" y="6.8" width="20" height="20" viewBox="0 0 48 48">
    <g transform="translate(24 24) skewX(-12) translate(-24 -24)" fill="none" stroke="${color}">
      <rect x="2.5" y="8.5" width="43" height="31" rx="15.5" stroke-width="5"/>
      <rect x="17.5" y="21" width="13" height="6" rx="3" fill="${color}" stroke="none"/>
    </g>
  </svg>`;

const COLORS: Record<PinState, { fill: string; stroke: string; mark: string }> = {
  default: { fill: "#ffffff", stroke: "#0a1f16", mark: "#0a1f16" },
  hover: { fill: "#0a1f16", stroke: "#0a1f16", mark: "#c8f53a" },
  selected: { fill: "#c8f53a", stroke: "#0a1f16", mark: "#0a1f16" },
};

/** SVG do pino em gota para um estado (default | hover | selected). */
export type PinState = "default" | "hover" | "selected";

export function pinSvg(state: PinState = "default") {
  const c = COLORS[state] || COLORS.default;
  return `<svg viewBox="0 0 36 44" width="36" height="44" aria-hidden="true">
    <path d="${DROP}" fill="${c.fill}" stroke="${c.stroke}" stroke-width="2.4"/>${mark(c.mark)}
  </svg>`;
}

/** Bolha de agrupamento com a quantidade de locais. */
export function clusterHtml(count: number) {
  return `<span class="map-cluster">${count}</span>`;
}

/** Ponto pulsante de "você está aqui". */
export function meHtml() {
  return `<span class="map-me"><span></span></span>`;
}

/**
 * Elemento DOM de um pino para o MapLibre (Marker). O MapLibre move o elemento externo com
 * transform: translate(...) a cada quadro; por isso ele NÃO pode ter transform nem transição própria
 * (senão o pino fica atrasado ao mover/girar o mapa). O hover, o scale e a transição ficam no
 * elemento interno (.map-pin).
 */
export interface PinElement extends HTMLDivElement {
  setState: (next: PinState) => void;
  pin: HTMLButtonElement;
}

export function createPin(state: PinState = "default"): PinElement {
  const wrapper = document.createElement("div") as PinElement;
  wrapper.className = "map-pin-anchor";
  const el = document.createElement("button");
  el.type = "button";
  el.className = "map-pin";
  el.dataset.state = state;
  el.innerHTML = pinSvg(state);
  wrapper.appendChild(el);
  wrapper.setState = (next: PinState) => {
    if (el.dataset.state === next) return;
    el.dataset.state = next;
    el.innerHTML = pinSvg(next);
  };
  wrapper.pin = el;
  return wrapper;
}
