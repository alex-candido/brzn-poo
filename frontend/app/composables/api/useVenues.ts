import type { SearchOptions, VenueSearchQuery, VenueSearchResult } from '~/types/brzn'

/** Busca de bares (paginada, com área do mapa) e as opções dos filtros. */
export function useVenues() {
  function search(query: VenueSearchQuery) {
    return $fetch<VenueSearchResult>('/api/v1/venues', { query: toQuery(query) })
  }

  function fetchOptions(query: Pick<VenueSearchQuery, 'region' | 'neighborhood' | 'type' | 'amenities'>) {
    return $fetch<SearchOptions>('/api/v1/search-options', { query: toQuery(query) })
  }

  return { search, fetchOptions }
}

/** Tira os vazios e junta as comodidades em "a,b" (o Spring lê como Set). */
function toQuery(query: object) {
  const out: Record<string, string | number> = {}
  for (const [key, value] of Object.entries(query) as [string, unknown][]) {
    if (value === undefined || value === null || value === '') continue
    if (Array.isArray(value)) {
      if (value.length) out[key] = value.join(',')
    } else {
      out[key] = value as string | number
    }
  }
  return out
}
