<script setup lang="ts">
import { Navigation, Share2 } from '@lucide/vue'
import type { VenueDetail } from '~/types/brzn'

/** Card lateral fixo (como o do FANZO): nome, endereço, compartilhar, rotas e o CTA. */
const props = defineProps<{ venue: VenueDetail }>()

function share() {
  const data = { title: props.venue.name, url: location.href }
  navigator.share ? navigator.share(data) : navigator.clipboard.writeText(location.href)
}
</script>

<template>
  <aside class="panel lg:sticky lg:top-24">
    <div class="flex items-start justify-between gap-4">
      <div>
        <p class="card-title text-lg">{{ venue.name }}</p>
        <p class="mt-1 text-sm text-muted-foreground">{{ venue.addressLine }}</p>
      </div>
      <div class="flex shrink-0 flex-col items-center gap-3 text-[11px] font-semibold text-muted-foreground">
        <button type="button" class="flex flex-col items-center gap-1 hover:text-ink" @click="share"><Share2 class="h-5 w-5" />Compartilhar</button>
        <a :href="venue.directionsUrl" target="_blank" rel="noopener" class="flex flex-col items-center gap-1 hover:text-ink"><Navigation class="h-5 w-5" />Rotas</a>
      </div>
    </div>
    <div class="my-5 h-px bg-line" />
    <a :href="venue.directionsUrl" target="_blank" rel="noopener" class="btn-primary w-full"><Navigation class="h-4 w-4" /> Como chegar</a>
    <p class="mt-3 text-center text-xs text-muted-foreground">Reservas pelo BRZN em breve.</p>
  </aside>
</template>
