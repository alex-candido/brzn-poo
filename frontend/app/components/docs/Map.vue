<script setup lang="ts">
import { LocateFixed, ScanSearch } from '@lucide/vue'
import { clusterHtml, meHtml } from '~/utils/map/pins'
import { BRZN_MAP_STYLE, MAP_STYLES } from '~/utils/map/styles'

const styles = Object.entries(MAP_STYLES).map(([key, s]) => ({ key, ...s, active: s.url === BRZN_MAP_STYLE }))
</script>

<template>
  <DocsSection id="mapa" title="Mapa" lead="MapLibre GL com o estilo OpenFreeMap Positron: claro e dessaturado, para os pinos saltarem. Os pinos são uma gota com o símbolo Arquibancada, o mesmo desenho no componente (SharedMapPin) e no mapa (utils/map/pins).">
    <div class="brzn-docs-map">
      <DocsSpecimen tone="mist" caption="Pinos e controles">
        <div class="map-state"><SharedMapPin /><span class="eyebrow">padrão</span></div>
        <div class="map-state"><SharedMapPin state="hover" /><span class="eyebrow">hover no card</span></div>
        <div class="map-state"><SharedMapPin state="selected" /><span class="eyebrow">selecionado</span></div>
        <div class="map-state"><span v-html="clusterHtml(12)" /><span class="eyebrow">agrupamento</span></div>
        <div class="map-state"><span v-html="meHtml()" /><span class="eyebrow">você está aqui</span></div>
        <button type="button" class="btn-outline btn-sm shadow-card"><ScanSearch class="icon" /> Buscar nesta área</button>
        <button type="button" class="btn-icon shadow-card" aria-label="Recentralizar"><LocateFixed class="icon" /></button>
      </DocsSpecimen>
      <div class="map-styles">
        <div v-for="s in styles" :key="s.key" class="map-style" :class="{ 'is-active': s.active }">
          <div class="map-style-head">
            <span class="card-title">{{ s.name }}</span>
            <span v-if="s.active" class="pill bg-volt-400 text-pitch-900">em uso</span>
          </div>
          <p class="meta text-xs">{{ s.notes }}</p>
        </div>
      </div>
    </div>
  </DocsSection>
</template>

<style>
.brzn-docs-map {
  @apply space-y-4;

  .map-state { @apply flex flex-col items-center gap-3; }
  .map-styles { @apply grid gap-3 sm:grid-cols-2 lg:grid-cols-3; }
  .map-style {
    @apply space-y-1 rounded-2xl bg-white p-4 ring-1 ring-line;
    &.is-active { @apply ring-2 ring-volt-500; }
  }
  .map-style-head { @apply flex items-center justify-between gap-2; }
}
</style>
