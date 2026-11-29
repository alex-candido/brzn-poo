<script setup lang="ts">
import type { Map as MapLibreMap, Marker } from 'maplibre-gl'
import { LocateFixed, ScanSearch } from '@lucide/vue'
import type { VenueCard } from '~/types/brzn'
import { createPin, type PinElement } from '~/utils/map/pins'
import { BRZN_MAP_STYLE } from '~/utils/map/styles'

/**
 * Mapa dos bares, sincronizado com a lista (comportamento do FANZO):
 *  - hovered (hover no card) destaca o pino; clique no pino emite "select" (a lista rola até o card);
 *  - mover o mapa mostra "Buscar nesta área" (emite "search-area" com os limites visíveis);
 *  - zoom só com Ctrl + rolagem; sem rotação (os pinos ficam em pé).
 * O MapLibre move o elemento do pino com transform: o desenho/hover fica num elemento interno.
 */
const props = defineProps<{
  venues: VenueCard[]
  origin: [number, number] // [lng, lat]
  hovered?: string | null
  selected?: string | null
  areaSearch?: boolean
  zoom?: number
  fit?: boolean
}>()
const emit = defineEmits<{
  select: [slug: string]
  'search-area': [bounds: { swLat: number; swLng: number; neLat: number; neLng: number }]
}>()

const container = ref<HTMLDivElement>()
const showAreaButton = ref(false)
let map: MapLibreMap | null = null
let maplibre: typeof import('maplibre-gl') | null = null
const pins = new Map<string, { marker: Marker; el: PinElement }>()

const LOCALE = {
  'CooperativeGesturesHandler.WindowsHelpText': 'Use Ctrl + rolagem para dar zoom no mapa',
  'CooperativeGesturesHandler.MacHelpText': 'Use ⌘ + rolagem para dar zoom no mapa',
  'CooperativeGesturesHandler.MobileHelpText': 'Use dois dedos para mover o mapa',
}

onMounted(async () => {
  maplibre = await import('maplibre-gl')
  map = new maplibre.Map({
    container: container.value!,
    style: BRZN_MAP_STYLE,
    center: props.origin,
    zoom: props.zoom ?? 13,
    cooperativeGestures: true,
    locale: LOCALE,
    attributionControl: { compact: true },
    dragRotate: false,
    pitchWithRotate: false,
    touchPitch: false,
  })
  map.touchZoomRotate.disableRotation()
  map.keyboard.disableRotation()
  map.addControl(new maplibre.NavigationControl({ showCompass: false }), 'top-right')
  map.on('moveend', (e) => { if ((e as { originalEvent?: unknown }).originalEvent) showAreaButton.value = true })
  syncPins()
  if (props.fit !== false) fitToPins()
})

onBeforeUnmount(() => map?.remove())

/** Cria os pinos novos e remove os que saíram da lista. */
function syncPins() {
  if (!map || !maplibre) return
  const slugs = new Set(props.venues.map(v => v.slug!))
  for (const [slug, pin] of pins) {
    if (!slugs.has(slug)) { pin.marker.remove(); pins.delete(slug) }
  }
  for (const venue of props.venues) {
    if (pins.has(venue.slug!)) continue
    const el = createPin(venue.slug === props.selected ? 'selected' : 'default')
    el.pin.setAttribute('aria-label', venue.name ?? '')
    el.pin.addEventListener('click', (e) => { e.stopPropagation(); emit('select', venue.slug!) })
    const marker = new maplibre.Marker({ element: el, anchor: 'bottom' }).setLngLat([venue.longitude!, venue.latitude!]).addTo(map)
    pins.set(venue.slug!, { marker, el })
  }
}

function fitToPins() {
  if (!map || !maplibre || pins.size < 2) return
  const bounds = new maplibre.LngLatBounds()
  pins.forEach(({ marker }) => bounds.extend(marker.getLngLat()))
  map.fitBounds(bounds, { padding: 56, maxZoom: 15, duration: 0 })
}

function paint() {
  pins.forEach(({ el }, slug) => {
    el.setState(slug === props.selected ? 'selected' : slug === props.hovered ? 'hover' : 'default')
  })
}

watch(() => props.venues, (venues, old) => {
  syncPins()
  // lista nova (filtros mudaram) reenquadra; "ver mais" (a lista só cresceu) não mexe na câmera
  const grew = old && venues.length > old.length && old.every((v, i) => venues[i]?.slug === v.slug)
  if (!grew && !props.areaSearch) fitToPins()
  showAreaButton.value = false
})
watch(() => [props.hovered, props.selected], paint)

function searchArea() {
  const b = map!.getBounds()
  emit('search-area', { swLat: b.getSouth(), swLng: b.getWest(), neLat: b.getNorth(), neLng: b.getEast() })
  showAreaButton.value = false
}

function recenter() {
  if (pins.size > 1) fitToPins()
  else map?.flyTo({ center: props.origin, zoom: 14 })
}
</script>

<template>
  <div class="brzn-bars-map">
    <div ref="container" class="map-canvas" />
    <button v-if="showAreaButton" type="button" class="map-area-button btn-outline btn-sm" @click="searchArea">
      <ScanSearch class="icon" /> Buscar nesta área
    </button>
    <button type="button" class="map-recenter-button btn-icon" aria-label="Recentralizar" @click="recenter">
      <LocateFixed class="icon" />
    </button>
  </div>
</template>

<style>
.brzn-bars-map {
  @apply relative h-full w-full overflow-hidden rounded-2xl bg-line ring-1 ring-line;

  .map-canvas { @apply h-full w-full; }
  .map-area-button { @apply absolute bottom-4 left-4 z-10 shadow-card; }
  .map-recenter-button { @apply absolute right-4 bottom-4 z-10 shadow-card; }
}
</style>
