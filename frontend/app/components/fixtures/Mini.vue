<script setup lang="ts">
import type { FixtureSummary } from '~/types/brzn'

/** Bloco "Próximo jogo" do card de bar (como o "Upcoming fixture" do FANZO). */
defineProps<{ fixture: FixtureSummary }>()
</script>

<template>
  <NuxtLink :to="fixture.path" class="block overflow-hidden rounded-xl ring-1 ring-line transition hover:ring-pitch-900">
    <div class="flex items-center justify-between bg-mist px-3 py-1.5">
      <span class="eyebrow">Próximo jogo</span>
      <SharedLiveBadge v-if="fixture.live" />
      <span v-else class="flex items-center gap-2 text-[11px] font-semibold text-ink uppercase">
        {{ fixture.dateLabel }} <SharedTimePill>{{ fixture.timeLabel }}</SharedTimePill>
      </span>
    </div>
    <div v-if="fixture.title" class="px-3 py-2.5 text-center text-sm font-bold">{{ fixture.title }}</div>
    <div v-else class="flex items-center justify-center gap-2 px-3 py-2.5 text-sm font-bold">
      <span class="truncate">{{ fixture.homeName }}</span>
      <SharedCrest :short="fixture.homeShort" />
      <span class="text-[10px] text-muted-foreground uppercase">x</span>
      <SharedCrest :short="fixture.awayShort" />
      <span class="truncate">{{ fixture.awayName }}</span>
    </div>
  </NuxtLink>
</template>
