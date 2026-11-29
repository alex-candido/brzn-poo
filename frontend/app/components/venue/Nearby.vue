<script setup lang="ts">
import { ChevronLeft, ChevronRight } from '@lucide/vue'
import type { VenueCard } from '~/types/brzn'

/** Carrossel "Bares próximos" (como o "Venues nearby" do FANZO). */
defineProps<{ venues: VenueCard[] }>()
const track = ref<HTMLElement>()
const scroll = (d: number) => track.value?.scrollBy({ left: d * track.value.clientWidth * 0.8, behavior: 'smooth' })
</script>

<template>
  <section v-if="venues.length" class="section bg-white">
    <div class="container-page">
      <div class="flex items-end justify-between gap-4">
        <h2 class="section-title">Bares próximos<SharedBrandMark /></h2>
        <div class="flex gap-2">
          <button type="button" class="btn-icon" aria-label="Anteriores" @click="scroll(-1)"><ChevronLeft class="h-4 w-4" /></button>
          <button type="button" class="btn-icon" aria-label="Próximos" @click="scroll(1)"><ChevronRight class="h-4 w-4" /></button>
        </div>
      </div>
      <div ref="track" class="no-scrollbar mt-6 flex snap-x snap-mandatory gap-4 overflow-x-auto pb-2">
        <div v-for="v in venues" :key="v.slug" class="w-[85%] shrink-0 snap-start sm:w-[calc(50%-0.5rem)] lg:w-[calc(33.333%-0.7rem)]">
          <VenuesCard :venue="v" />
        </div>
      </div>
    </div>
  </section>
</template>
