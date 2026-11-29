<script setup lang="ts">
import type { VenueCard } from '~/types/brzn'

/** Carrossel "Bares próximos" (como o "Venues nearby" do FANZO). */
defineProps<{ venues: VenueCard[] }>()
</script>

<template>
  <section v-if="venues.length" class="brzn-bar-nearby">
    <SharedCarousel class="container-page">
      <template #title><h2 class="section-title">Bares próximos<SharedBrandMark /></h2></template>
      <div v-for="v in venues" :key="v.slug"><BarsCard :venue="v" /></div>
    </SharedCarousel>
  </section>
</template>

<style>
.brzn-bar-nearby { @apply section bg-white; }
</style>
