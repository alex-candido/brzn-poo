<script setup lang="ts">
import { Accessibility, Check, Monitor, PawPrint, Snowflake, SquareParking, Trees, Tv, Utensils, Volume2, Wifi } from '@lucide/vue'
import type { VenueDetail } from '~/types/brzn'

/** Comodidades com ícone (a API manda o nome do ícone Lucide de cada uma). */
defineProps<{ amenities: NonNullable<VenueDetail['amenities']> }>()
const ICONS: Record<string, unknown> = {
  monitor: Monitor, tv: Tv, 'volume-2': Volume2, trees: Trees, utensils: Utensils, 'paw-print': PawPrint,
  wifi: Wifi, snowflake: Snowflake, accessibility: Accessibility, 'square-parking': SquareParking,
}
</script>

<template>
  <ul class="brzn-bar-amenities">
    <li v-for="a in amenities" :key="a.slug" class="amenities-item">
      <SharedIconBadge :icon="ICONS[a.icon ?? ''] ?? Check" />
      {{ a.name }}
    </li>
  </ul>
</template>

<style>
.brzn-bar-amenities {
  @apply grid grid-cols-2 gap-4 sm:grid-cols-3;
  .amenities-item { @apply flex items-center gap-2.5 text-sm font-medium; }
}
</style>
