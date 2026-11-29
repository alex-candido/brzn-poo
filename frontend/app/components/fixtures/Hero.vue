<script setup lang="ts">
import type { FixtureSummary } from '~/types/brzn'

/** Topo da página do jogo (como o do FANZO): trilha, "COMPETIÇÃO | DATA | HORA", times gigantes e canais. */
const props = defineProps<{ fixture: FixtureSummary }>()
const crumbs = computed(() => [
  { label: 'Jogos', to: '/' },
  { label: props.fixture.competitionName ?? '', to: `/?sport=${props.fixture.sportSlug}` },
  { label: props.fixture.displayTitle ?? '' },
])
</script>

<template>
  <SharedHero align="center" symbol class="brzn-fixtures-hero">
    <SharedBreadcrumbs :items="crumbs" tone="dark" />
    <p class="hero-meta">{{ fixture.competitionName }} | {{ fixture.dateLabel }} | <span class="text-volt-400">{{ fixture.timeLabel }}</span></p>
    <h1 v-if="fixture.title" class="page-title mt-3">{{ fixture.title }}</h1>
    <div v-else class="hero-teams">
      <SharedCrest :short="fixture.homeShort" large />
      <h1 class="page-title">{{ fixture.homeName }}<span class="hero-versus">x</span>{{ fixture.awayName }}</h1>
      <SharedCrest :short="fixture.awayShort" large />
    </div>
    <div class="hero-channels">
      <SharedLiveBadge v-if="fixture.live" />
      <span v-for="channel in fixture.channels" :key="channel" class="hero-channel pill">{{ channel }}</span>
    </div>
  </SharedHero>
</template>

<style>
.brzn-fixtures-hero {
  .hero-meta { @apply mt-6 text-sm font-semibold tracking-widest text-white/80 uppercase; }
  .hero-teams { @apply mt-4 flex items-center justify-center gap-4 sm:gap-6; }
  .hero-versus { @apply mx-3 text-volt-400 sm:mx-5; }
  .hero-channels { @apply mt-4 flex flex-wrap items-center justify-center gap-2; }
  .hero-channel { @apply bg-white/10 tracking-wider text-white uppercase; }
}
</style>
