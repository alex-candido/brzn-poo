// Atalhos para os tipos da API (gerados do OpenAPI do backend em types/api.d.ts: não edite aquele arquivo).
import type { components } from './api'

type Schemas = components['schemas']

export type FixtureSummary = Schemas['FixtureSummary']
export type EventPanel = Schemas['EventPanel']
export type VenueCard = Schemas['VenueCard']
export type VenueSearchResult = Schemas['VenueSearchResult']
export type VenueDetail = Schemas['VenueDetail']
export type SearchOptions = Schemas['SearchOptions']
export type SearchResults = Schemas['SearchResults']
export type NavigationMenu = Schemas['NavigationMenu']
export type RegionView = Schemas['RegionView']

/** Parâmetros da busca de bares (GET /api/v1/venues). */
export interface VenueSearchQuery {
  region?: string
  neighborhood?: string
  lat?: number
  lng?: number
  type?: string
  amenities?: string[]
  event?: string
  swLat?: number
  swLng?: number
  neLat?: number
  neLng?: number
  page?: number
}
