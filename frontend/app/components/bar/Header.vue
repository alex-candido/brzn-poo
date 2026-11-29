<script setup lang="ts">
import { Navigation, Phone, Tag } from '@lucide/vue'
import type { VenueDetail } from '~/types/brzn'

/** Topo da página do bar: trilha, título gigante com o selo da marca e as ações (como no FANZO). */
const props = defineProps<{ venue: VenueDetail }>()
const crumbs = computed(() => [
  { label: 'BRZN', to: '/' },
  { label: 'Bares', to: '/venues' },
  { label: props.venue.neighborhood ?? '', to: props.venue.neighborhoodHref },
  { label: props.venue.name ?? '' },
])
</script>

<template>
  <div class="brzn-bar-header">
    <SharedBreadcrumbs :items="crumbs" />
    <h1 class="header-title page-title">{{ venue.name }}<SharedBrandMark /></h1>
    <div class="header-actions">
      <SharedExternalLink v-if="venue.instagramUrl" :href="venue.instagramUrl" class="btn-outline btn-sm"><SharedSocialIcon name="instagram" class="icon" /> Instagram</SharedExternalLink>
      <a v-if="venue.phone" :href="`tel:${venue.phone}`" class="btn-outline btn-sm"><Phone class="icon" /> Telefone</a>
      <SharedExternalLink :href="venue.directionsUrl" class="btn-outline btn-sm"><Navigation class="icon" /> Como chegar</SharedExternalLink>
      <span class="header-type pill"><Tag class="icon-sm" />{{ venue.typeLabel }}</span>
    </div>
  </div>
</template>

<style>
.brzn-bar-header {
  .header-title { @apply mt-5 text-ink; }
  .header-actions { @apply mt-5 flex flex-wrap items-center gap-2; }
  .header-type { @apply ml-1 bg-mist text-ink; }
}
</style>
