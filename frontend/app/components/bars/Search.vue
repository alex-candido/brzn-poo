<script setup lang="ts">
/**
 * A busca de bares completa (filtros fixos + lista + mapa), usada em /venues e na página do jogo.
 * eventCode restringe aos bares que vão passar o jogo.
 */
const props = defineProps<{ eventCode?: string }>()

const { filters, result, venues, pending, loadMore, loadingMore, hasMore, update, searchArea } = useVenueSearch(props.eventCode)
const { fetchOptions } = useVenues()
const { data: options } = useAsyncData(
  () => `search-options:${filters.value.region}:${filters.value.neighborhood}:${filters.value.type}:${filters.value.amenities?.join(',')}`,
  () => fetchOptions({ region: filters.value.region, neighborhood: filters.value.neighborhood, type: filters.value.type, amenities: filters.value.amenities }),
)

const areaSearch = computed(() => filters.value.swLat !== undefined)
const locationLabel = computed(() => {
  if (areaSearch.value) return 'Área do mapa'
  if (filters.value.lat !== undefined) return 'Sua localização'
  // sem bairro escolhido, a busca parte do centro da região ("Fortaleza e região")
  return options.value?.neighborhoods?.find(n => n.selected)?.name ?? result.value?.originLabel ?? ''
})
const router = useRouter()
const route = useRoute()
const clear = () => router.replace({ query: filters.value.region ? { region: filters.value.region } : {}, path: route.path })
</script>

<template>
  <div class="brzn-bars-search">
    <BarsFilterBar :filters="filters" :options="options" :location-label="locationLabel" @update="update" />
    <BarsResults
      :result="result" :venues="venues" :pending="pending" :has-more="hasMore" :loading-more="loadingMore"
      :area-search="areaSearch" @load-more="loadMore" @search-area="searchArea" @clear="clear"
    />
  </div>
</template>
