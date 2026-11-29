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
  <aside class="brzn-bar-side-card">
    <div class="side-card-head">
      <div>
        <p class="card-title text-lg">{{ venue.name }}</p>
        <p class="meta mt-1">{{ venue.addressLine }}</p>
      </div>
      <div class="side-card-actions">
        <SharedIconAction :icon="Share2" label="Compartilhar" @click="share" />
        <SharedIconAction :icon="Navigation" label="Rotas" :href="venue.directionsUrl" />
      </div>
    </div>
    <SharedExternalLink :href="venue.directionsUrl" class="btn-primary w-full"><Navigation class="icon" /> Como chegar</SharedExternalLink>
    <p class="side-card-note">Reservas pelo BRZN em breve.</p>
  </aside>
</template>

<style>
.brzn-bar-side-card {
  @apply panel lg:sticky lg:top-24;

  .side-card-head { @apply mb-5 flex items-start justify-between gap-4 border-b border-line pb-5; }
  .side-card-actions { @apply flex shrink-0 flex-col items-center gap-3; }
  .side-card-note { @apply meta mt-3 text-center text-xs; }
}
</style>
