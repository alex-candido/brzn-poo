<script setup lang="ts">
import type { FixtureSummary } from '~/types/brzn'

/** Topo da página do jogo (como o do FANZO): trilha, "COMPETIÇÃO | DATA | HORA", times gigantes e canais. */
defineProps<{ fixture: FixtureSummary }>()
</script>

<template>
  <section class="relative overflow-hidden bg-pitch-900 text-white">
    <div class="cover pointer-events-none absolute inset-0 opacity-70" />
    <SharedBrandSymbol class="pointer-events-none absolute -top-24 -right-24 h-[28rem] w-[28rem] text-white/5" />
    <div class="container-page relative py-10 text-center lg:py-14">
      <nav class="flex flex-wrap justify-center gap-1.5 text-[11px] font-semibold tracking-wider uppercase" aria-label="Você está em">
        <NuxtLink to="/" class="rounded-full bg-white/10 px-2.5 py-1 hover:text-volt-400">Jogos</NuxtLink>
        <NuxtLink :to="`/?sport=${fixture.sportSlug}`" class="rounded-full bg-white/10 px-2.5 py-1 hover:text-volt-400">{{ fixture.competitionName }}</NuxtLink>
        <span class="rounded-full bg-white/10 px-2.5 py-1 text-white">{{ fixture.displayTitle }}</span>
      </nav>
      <p class="mt-6 text-sm font-semibold tracking-widest text-white/80 uppercase">
        {{ fixture.competitionName }} | {{ fixture.dateLabel }} | <span class="text-volt-400">{{ fixture.timeLabel }}</span>
      </p>
      <h1 v-if="fixture.title" class="page-title mt-3">{{ fixture.title }}</h1>
      <div v-else class="mt-4 flex items-center justify-center gap-4 sm:gap-6">
        <SharedCrest :short="fixture.homeShort" large />
        <h1 class="page-title">{{ fixture.homeName }}<span class="mx-3 text-volt-400 sm:mx-5">x</span>{{ fixture.awayName }}</h1>
        <SharedCrest :short="fixture.awayShort" large />
      </div>
      <div class="mt-4 flex flex-wrap items-center justify-center gap-2">
        <SharedLiveBadge v-if="fixture.live" />
        <span v-for="channel in fixture.channels" :key="channel" class="pill bg-white/10 tracking-wider text-white uppercase">{{ channel }}</span>
      </div>
    </div>
  </section>
</template>
