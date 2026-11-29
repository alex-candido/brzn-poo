import type { VenueCard, VenueSearchQuery } from '~/types/brzn'

type Bounds = Pick<VenueSearchQuery, 'swLat' | 'swLng' | 'neLat' | 'neLng'>

/**
 * Estado da busca de bares (página /venues e página do jogo): os filtros vivem na URL (dá para
 * compartilhar), a primeira página vem no SSR e o "Ver mais" acrescenta as próximas no cliente.
 * eventCode restringe aos bares que vão passar aquele jogo.
 */
export function useVenueSearch(eventCode?: string) {
  const route = useRoute()
  const router = useRouter()
  const { search } = useVenues()
  const { slug: region } = useRegion()

  const filters = computed<VenueSearchQuery>(() => ({
    region: region.value,
    neighborhood: str(route.query.neighborhood),
    lat: num(route.query.lat),
    lng: num(route.query.lng),
    type: str(route.query.type),
    amenities: str(route.query.amenities)?.split(',').filter(Boolean) ?? [],
    swLat: num(route.query.swLat),
    swLng: num(route.query.swLng),
    neLat: num(route.query.neLat),
    neLng: num(route.query.neLng),
  }))

  const key = computed(() => `venues:${eventCode ?? ''}:${JSON.stringify(filters.value)}`)
  const { data: first, pending } = useAsyncData(key, () => search({ ...filters.value, event: eventCode, page: 0 }))

  // "Ver mais bares": páginas seguintes acumuladas no cliente; zera quando os filtros mudam
  const extra = ref<VenueCard[]>([])
  const page = ref(0)
  const loadingMore = ref(false)
  const hasMore = ref(false)
  watch(first, (result) => {
    extra.value = []
    page.value = 0
    hasMore.value = !!result?.hasMore
  }, { immediate: true })

  const venues = computed(() => [...(first.value?.venues ?? []), ...extra.value])

  async function loadMore() {
    loadingMore.value = true
    try {
      const next = await search({ ...filters.value, event: eventCode, page: page.value + 1 })
      extra.value.push(...(next.venues ?? []))
      page.value = next.page ?? page.value + 1
      hasMore.value = !!next.hasMore
    } finally {
      loadingMore.value = false
    }
  }

  /** Troca filtros na URL. Mudar bairro, tipo ou comodidades desfaz a "busca nesta área". */
  function update(patch: Partial<VenueSearchQuery>) {
    const next: Record<string, string | undefined> = { ...route.query as Record<string, string> }
    const keepArea = Object.keys(patch).every(k => ['swLat', 'swLng', 'neLat', 'neLng'].includes(k))
    if (!keepArea) for (const k of ['swLat', 'swLng', 'neLat', 'neLng']) delete next[k]
    for (const [k, v] of Object.entries(patch)) {
      next[k] = Array.isArray(v) ? (v.length ? v.join(',') : undefined) : (v === undefined || v === '' ? undefined : String(v))
    }
    router.replace({ query: next })
  }

  const searchArea = (bounds: Bounds) => update(bounds)

  return { filters, result: first, venues, pending, loadMore, loadingMore, hasMore, update, searchArea }
}

const str = (v: unknown) => (typeof v === 'string' && v !== '' ? v : undefined)
const num = (v: unknown) => (typeof v === 'string' && v !== '' && !Number.isNaN(Number(v)) ? Number(v) : undefined)
