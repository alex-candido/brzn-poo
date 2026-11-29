import type { EventPanel, FixtureSummary } from '~/types/brzn'

/** Jogos: o painel da home ("Destaques" e dias) e um jogo pelo código. */
export function useFixtures() {
  function fetchPanel(params: { sport?: string; day?: string }) {
    return $fetch<EventPanel>('/api/v1/events', { query: params })
  }

  function fetchFixture(code: string) {
    return $fetch<FixtureSummary>(`/api/v1/events/${code}`)
  }

  return { fetchPanel, fetchFixture }
}
