import type { NavigationMenu, SearchResults } from '~/types/brzn'

/** O que todas as páginas usam: menu (lateral e rodapé) e busca global. */
export function useSite() {
  function fetchNavigation() {
    return $fetch<NavigationMenu>('/api/v1/navigation')
  }

  function search(q: string) {
    return $fetch<SearchResults>('/api/v1/search', { query: { q } })
  }

  return { fetchNavigation, search }
}
