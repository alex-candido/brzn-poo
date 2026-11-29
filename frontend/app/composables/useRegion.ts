import type { RegionView } from '~/types/brzn'

/** Filtros que dependem do lugar: ao trocar de região, recomeçam. */
const PLACE_FILTERS = ['neighborhood', 'lat', 'lng', 'swLat', 'swLng', 'neLat', 'neLng']

/**
 * A região que o site está mostrando ("Fortaleza e região"). Vem, nesta ordem, da URL (?region=),
 * do cookie com a última escolha e da região padrão da plataforma. As regiões são carregadas uma vez
 * no layout (loadRegions) e ficam no estado compartilhado do Nuxt.
 */
export function useRegion() {
  const route = useRoute()
  const router = useRouter()
  const regions = useState<RegionView[]>('regions', () => [])
  const cookie = useCookie<string | null>('brzn_region', { maxAge: 60 * 60 * 24 * 365, sameSite: 'lax' })

  const current = computed<RegionView | undefined>(() => {
    const wanted = typeof route.query.region === 'string' ? route.query.region : cookie.value
    return regions.value.find(r => r.slug === wanted)
      ?? regions.value.find(r => r.isDefault)
      ?? regions.value[0]
  })
  const slug = computed(() => current.value?.slug)

  /** Carrega as regiões ativas (uma vez, no layout). */
  async function loadRegions() {
    if (regions.value.length) return
    const { fetchRegions } = useSite()
    regions.value = await fetchRegions()
  }

  /** Troca a região: guarda no cookie e, nas páginas de busca, recomeça os filtros de lugar. */
  function select(next: string) {
    cookie.value = next
    const query: Record<string, string> = { ...route.query as Record<string, string>, region: next }
    for (const key of PLACE_FILTERS) delete query[key]
    router.push({ path: route.path, query })
  }

  return { regions, current, slug, loadRegions, select }
}
