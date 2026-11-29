<script setup lang="ts">
import { ChevronLeft, ChevronRight } from '@lucide/vue'

/** Trilho horizontal com setas e snap. Título no slot "title"; cada item no slot padrão (v-for por fora). */
const track = ref<HTMLElement>()
const scroll = (d: number) => track.value?.scrollBy({ left: d * track.value.clientWidth * 0.8, behavior: 'smooth' })
</script>

<template>
  <div class="brzn-shared-carousel">
    <div class="carousel-head">
      <slot name="title" />
      <div class="carousel-arrows">
        <button type="button" class="btn-icon" aria-label="Anteriores" @click="scroll(-1)"><ChevronLeft class="icon" /></button>
        <button type="button" class="btn-icon" aria-label="Próximos" @click="scroll(1)"><ChevronRight class="icon" /></button>
      </div>
    </div>
    <div ref="track" class="carousel-track"><slot /></div>
  </div>
</template>

<style>
.brzn-shared-carousel {
  .carousel-head { @apply flex items-end justify-between gap-4; }
  .carousel-arrows { @apply flex gap-2; }
  .carousel-track {
    @apply no-scrollbar mt-6 flex snap-x snap-mandatory gap-4 overflow-x-auto pb-2;
    > * { @apply w-[85%] shrink-0 snap-start sm:w-[calc(50%-0.5rem)] lg:w-[calc(33.333%-0.7rem)]; }
  }
}
</style>
