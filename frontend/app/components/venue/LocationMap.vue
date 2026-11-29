<script setup lang="ts">
import { Navigation } from '@lucide/vue'
import type { VenueCard, VenueDetail } from '~/types/brzn'

/** Mapa em largura total com o card do bar (como no FANZO). Só o próprio bar no mapa. */
const props = defineProps<{ venue: VenueDetail }>()
const pin = computed<VenueCard[]>(() => [{ slug: props.venue.slug, name: props.venue.name, latitude: props.venue.latitude, longitude: props.venue.longitude }])
</script>

<template>
  <section class="relative h-80 border-y border-line [&>div]:rounded-none">
    <ClientOnly>
      <VenuesMap :venues="pin" :origin="[venue.longitude!, venue.latitude!]" :selected="venue.slug" :zoom="15" :fit="false" class="rounded-none ring-0" />
    </ClientOnly>
    <div class="container-page pointer-events-none absolute inset-x-0 top-6">
      <div class="pointer-events-auto inline-block max-w-xs rounded-2xl bg-white p-4 shadow-lift">
        <p class="card-title">{{ venue.name }}</p>
        <p class="mt-1 text-xs text-muted-foreground">{{ venue.addressLine }}</p>
        <a :href="venue.directionsUrl" target="_blank" rel="noopener" class="btn-primary btn-sm mt-3"><Navigation class="h-4 w-4" /> Como chegar</a>
      </div>
    </div>
  </section>
</template>
