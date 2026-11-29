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
  <div class="brzn-fixtures-board">
    <FixturesDateTabs v-model="day" :days="panel?.days" />
    <div v-if="sportName" class="board-sport">
      <button type="button" class="chip chip-active" @click="sport = undefined">{{ sportName }} <X class="icon-sm" /></button>
    </div>
    <div class="board-content">
      <FixturesBoardSkeleton v-if="!panel || pending" />
      <div v-else-if="panel.fixtures?.length" class="board-grid">
        <FixturesCard v-for="fixture in panel.fixtures" :key="fixture.code" :fixture="fixture" />
      </div>
      <div v-else class="board-empty">
        <SharedEmptyState :icon="CalendarX" text="Nenhum jogo neste dia.">
          <button v-if="panel.nextDayWithEvents" type="button" class="btn-outline btn-sm" @click="day = panel.nextDayWithEvents.param!">
            Ver jogos de {{ panel.nextDayWithEvents.label }} <ArrowRight class="icon" />
          </button>
        </SharedEmptyState>
      </div>
    </div>
  </div>
</template>

<style>
.brzn-fixtures-board {
  .board-sport { @apply mt-4 flex justify-center; }
  .board-content { @apply mt-8; }
  .board-grid { @apply grid grid-cols-1 gap-5 sm:grid-cols-2 md:grid-cols-3 lg:grid-cols-4 xl:grid-cols-5; }
  .board-empty { @apply mx-auto max-w-md; }
}
</style>
