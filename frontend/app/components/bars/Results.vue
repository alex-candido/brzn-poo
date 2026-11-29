<script setup lang="ts">
import { ChevronDown, SearchX } from '@lucide/vue'
import type { VenueCard, VenueSearchResult } from '~/types/brzn'

/** Lista (28rem) + mapa fixo, sincronizados; "Ver mais bares" no fim da lista. */
const props = defineProps<{
  result?: VenueSearchResult | null
  venues: VenueCard[]
  pending?: boolean
  hasMore?: boolean
  loadingMore?: boolean
  areaSearch?: boolean
}>()
const emit = defineEmits<{ 'load-more': []; 'search-area': [bounds: Record<string, number>]; clear: [] }>()

const hovered = ref<string | null>(null)
const selected = ref<string | null>(null)

function select(slug: string) {
  selected.value = slug
  document.getElementById(`venue-${slug}`)?.scrollIntoView({ behavior: 'smooth', block: 'center' })
}
const origin = computed<[number, number]>(() => [props.result?.originLongitude ?? -38.527, props.result?.originLatitude ?? -3.7275])
</script>

<template>
  <div class="brzn-bars-results container-page">
    <div class="results-grid">
      <div>
        <p class="results-summary">
          <template v-if="result">
            <strong class="text-ink">{{ result.total }} {{ result.total === 1 ? 'bar' : 'bares' }}</strong>
            perto de {{ result.originLabel }}, do mais perto ao mais longe
          </template>
          <span v-else class="results-summary-skeleton" />
        </p>
        <div v-if="!result || pending" class="results-list"><BarsCardSkeleton v-for="i in 3" :key="i" /></div>
        <SharedEmptyState v-else-if="!venues.length" :icon="SearchX" text="Nenhum bar encontrado com esses filtros.">
          <button type="button" class="btn-outline btn-sm" @click="emit('clear')">Limpar filtros</button>
        </SharedEmptyState>
        <div v-else class="results-list">
          <BarsCard
            v-for="venue in venues" :key="venue.slug" :venue="venue" :selected="venue.slug === selected"
            @mouseenter="hovered = venue.slug!" @mouseleave="hovered = null"
          />
          <div v-if="hasMore" class="results-more">
            <button type="button" class="btn-outline" :disabled="loadingMore" @click="emit('load-more')">
              {{ loadingMore ? 'Carregando…' : 'Ver mais bares' }} <ChevronDown class="icon" />
            </button>
          </div>
        </div>
      </div>
      <div class="results-map-column">
        <div class="results-map">
          <ClientOnly>
            <BarsMap
              :venues="venues" :origin="origin" :hovered="hovered" :selected="selected" :area-search="areaSearch"
              @select="select" @search-area="b => emit('search-area', b)"
            />
            <template #fallback><div class="results-map-skeleton" /></template>
          </ClientOnly>
        </div>
      </div>
    </div>
  </div>
</template>

<style>
.brzn-bars-results {
  @apply py-6;

  .results-grid { @apply grid gap-6 lg:grid-cols-[28rem_minmax(0,1fr)] lg:gap-10; }
  .results-summary { @apply meta mb-4; }
  .results-summary-skeleton { @apply inline-block h-4 w-56 animate-pulse rounded bg-line; }
  .results-list { @apply grid gap-4; }
  .results-more { @apply pt-2 text-center; }
  .results-map-column { @apply order-first lg:order-none; }
  .results-map { @apply h-72 lg:sticky lg:top-[9.5rem] lg:h-[calc(100vh-11rem)]; }
  .results-map-skeleton { @apply h-full w-full animate-pulse rounded-2xl bg-line; }
}
</style>
