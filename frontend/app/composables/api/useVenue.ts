import type { VenueDetail } from '~/types/brzn'

/** Página do bar: dados, programação, comodidades e bares próximos. */
export function useVenue() {
  function fetchVenue(slug: string) {
    return $fetch<VenueDetail>(`/api/v1/venues/${slug}`)
  }

  return { fetchVenue }
}
