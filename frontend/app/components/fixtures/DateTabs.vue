<script setup lang="ts">
import { ChevronLeft, ChevronRight } from '@lucide/vue'
import type { EventPanel } from '~/types/brzn'

/** Faixa centralizada "Destaques · Hoje · Amanhã · Ter 1…", com setas nas pontas (como no FANZO). */
defineProps<{ days?: EventPanel['days'] }>()
const selected = defineModel<string>({ default: 'highlights' })
const track = ref<HTMLElement>()
const scroll = (d: number) => track.value?.scrollBy({ left: d * 280, behavior: 'smooth' })
</script>

<template>
  <div class="mx-auto flex max-w-5xl items-center gap-2">
    <button type="button" class="btn-icon bg-mist" aria-label="Dias anteriores" @click="scroll(-1)"><ChevronLeft class="h-4 w-4" /></button>
    <div ref="track" class="no-scrollbar flex flex-1 gap-3 overflow-x-auto scroll-smooth sm:justify-center">
      <button
        v-for="day in days" :key="day.param" type="button"
        :class="['date-tab', day.param === selected && 'date-tab-active']"
        @click="selected = day.param!"
      >
        {{ day.label }}
      </button>
    </div>
    <button type="button" class="btn-icon bg-mist" aria-label="Próximos dias" @click="scroll(1)"><ChevronRight class="h-4 w-4" /></button>
  </div>
</template>
