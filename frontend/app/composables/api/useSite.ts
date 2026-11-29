import type { NavigationMenu, RegionView, SearchResults } from '~/types/brzn'

/** O que todas as páginas usam: regiões atendidas, menu (lateral e rodapé) e busca global. */
export function useSite() {
  function fetchRegions() {
    return $fetch<RegionView[]>('/api/v1/regions')
  }

  function fetchNavigation(region?: string) {
    return $fetch<NavigationMenu>('/api/v1/navigation', { query: { region } })
  }

  function search(q: string, region?: string) {
    return $fetch<SearchResults>('/api/v1/search', { query: { q, region } })
  }

  return { fetchRegions, fetchNavigation, search }
}
