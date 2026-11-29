<script setup lang="ts">
import { ChevronRight, Navigation, Phone, Tag } from '@lucide/vue'
import type { VenueDetail } from '~/types/brzn'

/** Topo da página do bar: trilha, título gigante com o selo da marca e as ações (como no FANZO). */
defineProps<{ venue: VenueDetail }>()
</script>

<template>
  <div>
    <nav class="flex flex-wrap items-center gap-1.5 text-[11px] font-semibold tracking-wider text-muted-foreground uppercase" aria-label="Você está em">
      <NuxtLink to="/" class="rounded-full bg-mist px-2.5 py-1 hover:text-ink">BRZN</NuxtLink><ChevronRight class="h-3 w-3 opacity-50" />
      <NuxtLink to="/venues" class="rounded-full bg-mist px-2.5 py-1 hover:text-ink">Bares</NuxtLink><ChevronRight class="h-3 w-3 opacity-50" />
      <NuxtLink :to="venue.neighborhoodHref" class="rounded-full bg-mist px-2.5 py-1 hover:text-ink">{{ venue.neighborhood }}</NuxtLink><ChevronRight class="h-3 w-3 opacity-50" />
      <span class="rounded-full bg-mist px-2.5 py-1 text-ink">{{ venue.name }}</span>
    </nav>
    <h1 class="page-title mt-5 text-ink">{{ venue.name }}<SharedBrandMark /></h1>
    <div class="mt-5 flex flex-wrap items-center gap-2">
      <a v-if="venue.instagramUrl" :href="venue.instagramUrl" target="_blank" rel="noopener" class="btn-outline btn-sm"><SharedSocialIcon name="instagram" class="h-4 w-4" /> Instagram</a>
      <a v-if="venue.phone" :href="`tel:${venue.phone}`" class="btn-outline btn-sm"><Phone class="h-4 w-4" /> Telefone</a>
      <a :href="venue.directionsUrl" target="_blank" rel="noopener" class="btn-outline btn-sm"><Navigation class="h-4 w-4" /> Como chegar</a>
      <span class="pill ml-1 bg-mist text-ink"><Tag class="h-3.5 w-3.5" />{{ venue.typeLabel }}</span>
    </div>
  </div>
</template>
