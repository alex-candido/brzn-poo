<script setup lang="ts">
import { ChevronRight } from '@lucide/vue'
import type { FixtureSummary } from '~/types/brzn'

/** Card de jogo (como o do FANZO): competição, data e hora, times empilhados (ou título), "Ver bares" e canal. */
defineProps<{ fixture: FixtureSummary }>()
</script>

<template>
  <article class="flex flex-col overflow-hidden rounded-lg bg-white shadow-card ring-1 ring-line transition hover:-translate-y-0.5 hover:shadow-lift">
    <div class="truncate bg-mist px-3 py-2 text-[11px] font-semibold tracking-wider text-ink/70 uppercase">{{ fixture.competitionName }}</div>
    <div class="flex items-center justify-between border-b border-line/70 bg-mist/50 px-3 py-2 text-[11px] font-semibold text-muted-foreground uppercase">
      <span>{{ fixture.dateLabel }}</span>
      <SharedLiveBadge v-if="fixture.live" />
      <SharedTimePill v-else>{{ fixture.timeLabel }}</SharedTimePill>
    </div>
    <div class="flex min-h-[9.5rem] flex-1 flex-col justify-center px-3 py-4">
      <template v-if="fixture.title">
        <p class="text-[15px] leading-snug font-bold text-ink">{{ fixture.title }}</p>
        <p class="mt-1 text-xs text-muted-foreground">{{ fixture.sportName }}</p>
      </template>
      <template v-else>
        <FixturesTeamRow :name="fixture.homeName" :short="fixture.homeShort" />
        <div class="my-1.5 flex items-center gap-2 pl-12">
          <span class="h-px flex-1 bg-line" />
          <span class="rounded border border-line px-1 text-[10px] font-bold text-muted-foreground uppercase">x</span>
          <span class="h-px flex-1 bg-line" />
        </div>
        <FixturesTeamRow :name="fixture.awayName" :short="fixture.awayShort" />
      </template>
    </div>
    <div class="px-3 pb-3 text-right">
      <NuxtLink :to="fixture.path" class="btn-primary btn-sm">Ver bares <ChevronRight class="h-4 w-4" /></NuxtLink>
    </div>
    <div class="truncate bg-mist px-3 py-2 text-[10px] font-semibold tracking-wider text-muted-foreground uppercase">
      {{ fixture.channelsLabel || 'Canal a confirmar' }}
    </div>
  </article>
</template>
