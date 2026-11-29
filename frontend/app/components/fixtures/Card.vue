<script setup lang="ts">
import { ChevronRight } from '@lucide/vue'
import type { FixtureSummary } from '~/types/brzn'

/** Card de jogo (como o do FANZO): competição, data e hora, times empilhados (ou título), "Ver bares" e canal. */
defineProps<{ fixture: FixtureSummary }>()
</script>

<template>
  <article class="brzn-fixtures-card" :class="{ 'is-live': fixture.live }">
    <div class="card-competition">{{ fixture.competitionName }}</div>
    <div class="card-when">
      <span>{{ fixture.dateLabel }}</span>
      <SharedLiveBadge v-if="fixture.live" />
      <SharedTimePill v-else>{{ fixture.timeLabel }}</SharedTimePill>
    </div>
    <div class="card-matchup">
      <template v-if="fixture.title">
        <p class="card-event-title">{{ fixture.title }}</p>
        <p class="card-sport">{{ fixture.sportName }}</p>
      </template>
      <template v-else>
        <FixturesTeamRow :name="fixture.homeName" :short="fixture.homeShort" />
        <div class="card-versus">
          <span class="card-versus-line" />
          <span class="card-versus-label">x</span>
          <span class="card-versus-line" />
        </div>
        <FixturesTeamRow :name="fixture.awayName" :short="fixture.awayShort" />
      </template>
    </div>
    <div class="card-cta">
      <NuxtLink :to="fixture.path" class="btn-primary btn-sm">Ver bares <ChevronRight class="icon" /></NuxtLink>
    </div>
    <div class="card-channels">{{ fixture.channelsLabel || 'Canal a confirmar' }}</div>
  </article>
</template>

<style>
.brzn-fixtures-card {
  @apply flex flex-col overflow-hidden rounded-lg bg-white shadow-card ring-1 ring-line transition hover:-translate-y-0.5 hover:shadow-lift;

  .card-competition { @apply truncate bg-mist px-3 py-2 text-[11px] font-semibold tracking-wider text-ink/70 uppercase; }
  .card-when { @apply flex items-center justify-between border-b border-line/70 bg-mist/50 px-3 py-2 text-[11px] font-semibold text-muted-foreground uppercase; }
  .card-matchup { @apply flex min-h-[9.5rem] flex-1 flex-col justify-center px-3 py-4; }
  .card-event-title { @apply text-[15px] leading-snug font-bold text-ink; }
  .card-sport { @apply mt-1 text-xs text-muted-foreground; }
  .card-versus { @apply my-1.5 flex items-center gap-2 pl-12; }
  .card-versus-line { @apply h-px flex-1 bg-line; }
  .card-versus-label { @apply rounded border border-line px-1 text-[10px] font-bold text-muted-foreground uppercase; }
  .card-cta { @apply px-3 pb-3 text-right; }
  .card-channels { @apply truncate bg-mist px-3 py-2 text-[10px] font-semibold tracking-wider text-muted-foreground uppercase; }
}
</style>
