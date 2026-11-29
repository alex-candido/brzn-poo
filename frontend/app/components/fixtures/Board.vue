<script setup lang="ts">
import { ArrowRight, CalendarX, X } from '@lucide/vue'
import type { EventPanel } from '~/types/brzn'

/**
 * Painel de jogos (como o "Upcoming fixtures" do FANZO): faixa de dias, o esporte filtrado (chip
 * removível, vindo do menu) e a grade de jogos. Mostra o skeleton enquanto o painel vem nulo.
 */
const props = defineProps<{ panel?: EventPanel | null; pending?: boolean }>()
const day = defineModel<string>('day', { default: 'highlights' })
const sport = defineModel<string | undefined>('sport')

const sportName = computed(() => props.panel?.sports?.find(s => s.selected)?.name)
</script>

<template>
  <div>
    <FixturesDateTabs v-model="day" :days="panel?.days" />
    <div v-if="sportName" class="mt-4 flex justify-center">
      <button type="button" class="chip chip-active" @click="sport = undefined">{{ sportName }} <X class="h-3.5 w-3.5" /></button>
    </div>
    <div class="mt-8">
      <FixturesBoardSkeleton v-if="!panel || pending" />
      <div v-else-if="panel.fixtures?.length" class="grid grid-cols-1 gap-5 sm:grid-cols-2 md:grid-cols-3 lg:grid-cols-4 xl:grid-cols-5">
        <FixturesCard v-for="fixture in panel.fixtures" :key="fixture.code" :fixture="fixture" />
      </div>
      <div v-else class="mx-auto max-w-md">
        <SharedEmptyState :icon="CalendarX" text="Nenhum jogo neste dia.">
          <button v-if="panel.nextDayWithEvents" type="button" class="btn-outline btn-sm" @click="day = panel.nextDayWithEvents.param!">
            Ver jogos de {{ panel.nextDayWithEvents.label }} <ArrowRight class="h-4 w-4" />
          </button>
        </SharedEmptyState>
      </div>
    </div>
  </div>
</template>
