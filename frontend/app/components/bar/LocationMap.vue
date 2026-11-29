<script setup lang="ts">
import { Navigation } from '@lucide/vue'
import type { VenueCard, VenueDetail } from '~/types/brzn'

/** Mapa em largura total com o card do bar (como no FANZO). Só o próprio bar no mapa. */
const props = defineProps<{ venue: VenueDetail }>()
const pin = computed<VenueCard[]>(() => [{ slug: props.venue.slug, name: props.venue.name, latitude: props.venue.latitude, longitude: props.venue.longitude }])
</script>

<template>
  <section class="brzn-bar-location-map">
    <ClientOnly>
      <BarsMap :venues="pin" :origin="[venue.longitude!, venue.latitude!]" :selected="venue.slug" :zoom="15" :fit="false" class="location-map-canvas" />
    </ClientOnly>
    <div class="location-map-overlay container-page">
      <div class="location-map-card">
        <p class="card-title">{{ venue.name }}</p>
        <p class="meta mt-1 text-xs">{{ venue.addressLine }}</p>
        <SharedExternalLink :href="venue.directionsUrl" class="btn-primary btn-sm mt-3"><Navigation class="icon" /> Como chegar</SharedExternalLink>
      </div>
    </div>
  </section>
</template>

<style>
.brzn-bar-location-map {
  @apply relative h-80 border-y border-line;

  .location-map-canvas { @apply rounded-none ring-0; }
  .location-map-overlay { @apply pointer-events-none absolute inset-x-0 top-6; }
  .location-map-card { @apply pointer-events-auto inline-block max-w-xs rounded-2xl bg-white p-4 shadow-lift; }
}
</style>
