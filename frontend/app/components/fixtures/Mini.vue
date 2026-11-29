<script setup lang="ts">
import type { FixtureSummary } from '~/types/brzn'

/** Bloco "Próximo jogo" do card de bar (como o "Upcoming fixture" do FANZO). */
defineProps<{ fixture: FixtureSummary }>()
</script>

<template>
  <NuxtLink :to="fixture.path" class="brzn-fixtures-mini" :class="{ 'is-live': fixture.live }">
    <div class="mini-head">
      <span class="eyebrow">Próximo jogo</span>
      <SharedLiveBadge v-if="fixture.live" />
      <span v-else class="mini-when">
        {{ fixture.dateLabel }} <SharedTimePill>{{ fixture.timeLabel }}</SharedTimePill>
      </span>
    </div>
    <div v-if="fixture.title" class="mini-title">{{ fixture.title }}</div>
    <div v-else class="mini-teams">
      <span class="truncate">{{ fixture.homeName }}</span>
      <SharedCrest :short="fixture.homeShort" />
      <span class="mini-versus">x</span>
      <SharedCrest :short="fixture.awayShort" />
      <span class="truncate">{{ fixture.awayName }}</span>
    </div>
  </NuxtLink>
</template>

<style>
.brzn-fixtures-mini {
  @apply block overflow-hidden rounded-xl ring-1 ring-line transition hover:ring-pitch-900;

  .mini-head { @apply flex items-center justify-between bg-mist px-3 py-1.5; }
  .mini-when { @apply flex items-center gap-2 text-[11px] font-semibold text-ink uppercase; }
  .mini-title { @apply px-3 py-2.5 text-center text-sm font-bold; }
  .mini-teams { @apply flex items-center justify-center gap-2 px-3 py-2.5 text-sm font-bold; }
  .mini-versus { @apply text-[10px] text-muted-foreground uppercase; }
}
</style>
