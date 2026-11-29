<script setup lang="ts">
import { ChevronLeft, ChevronRight } from '@lucide/vue'
import type { EventPanel } from '~/types/brzn'

/** Faixa centralizada "Destaques · Hoje · Amanhã · Ter 1…", com setas nas pontas (como no FANZO). */
defineProps<{ days?: EventPanel['days'] }>()
const selected = defineModel<string>({ default: 'highlights' })
const track = ref<HTMLElement>()
const { canPrev, canNext, scroll } = useScrollRail(track)
</script>

<template>
  <div class="brzn-fixtures-date-tabs">
    <button type="button" class="date-tabs-arrow btn-icon" aria-label="Dias anteriores" :disabled="!canPrev" @click="scroll(-1)"><ChevronLeft class="icon" /></button>
    <div ref="track" class="date-tabs-track">
      <button
        v-for="day in days" :key="day.param" type="button"
        :class="['date-tab', day.param === selected && 'date-tab-active']"
        @click="selected = day.param!"
      >
        {{ day.label }}
      </button>
    </div>
    <button type="button" class="date-tabs-arrow btn-icon" aria-label="Próximos dias" :disabled="!canNext" @click="scroll(1)"><ChevronRight class="icon" /></button>
  </div>
</template>

<style>
.brzn-fixtures-date-tabs {
  @apply mx-auto flex max-w-5xl items-center gap-2;

  .date-tabs-arrow { @apply bg-mist; }
  .date-tabs-track { @apply no-scrollbar flex flex-1 cursor-grab gap-3 overflow-x-auto select-none active:cursor-grabbing; }
  /* centraliza sem cortar o início quando transborda (justify-center esconde os primeiros itens) */
  .date-tabs-track > :first-child { @apply ml-auto; }
  .date-tabs-track > :last-child { @apply mr-auto; }
}
</style>
