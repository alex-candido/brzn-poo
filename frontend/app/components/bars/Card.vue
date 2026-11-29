<script setup lang="ts">
import { Monitor, Volume2 } from '@lucide/vue'
import type { VenueCard } from '~/types/brzn'

/** Card do bar (como o do FANZO): capa, nome, distância e bairro, som/telão, próximo jogo e comodidades. */
defineProps<{ venue: VenueCard; selected?: boolean }>()
</script>

<template>
  <article :id="`venue-${venue.slug}`" class="brzn-bars-card" :class="{ 'is-selected': selected }">
    <NuxtLink :to="`/venues/${venue.slug}`" class="card-media" :aria-label="venue.name">
      <BarsCover :slug="venue.slug" :name="venue.name" :type-label="venue.typeLabel" class="card-media-cover" />
    </NuxtLink>
    <div class="card-body">
      <NuxtLink :to="`/venues/${venue.slug}`" class="card-name card-title">{{ venue.name }}</NuxtLink>
      <div class="card-meta">
        <span class="card-distance">{{ venue.distanceLabel }}</span>
        <span class="card-separator">|</span>
        <span>{{ venue.neighborhood }}</span>
        <span class="card-features">
          <Volume2 v-if="venue.gameSound" class="icon" aria-label="Jogo com som" />
          <Monitor v-if="venue.bigScreen" class="icon" aria-label="Telão" />
        </span>
      </div>
      <FixturesMini v-if="venue.nextScreening" :fixture="venue.nextScreening" class="mt-3" />
      <div v-else class="card-no-fixture">Sem jogos programados</div>
      <div v-if="venue.amenities?.length" class="card-tags">
        <span v-for="amenity in venue.amenities" :key="amenity" class="tag">{{ amenity }}</span>
      </div>
    </div>
  </article>
</template>

<style>
.brzn-bars-card {
  @apply card transition-shadow hover:shadow-lift;

  &.is-selected { @apply ring-2 ring-volt-500; }
  .card-media { @apply block; }
  .card-media-cover { @apply h-44; }
  .card-body { @apply p-4; }
  .card-name { @apply text-[17px] hover:underline; }
  .card-meta { @apply mt-1 flex items-center gap-2 text-xs text-muted-foreground; }
  .card-distance { @apply font-semibold text-ink; }
  .card-separator { @apply text-line; }
  .card-features { @apply ml-auto flex items-center gap-1.5 text-ink/70; }
  .card-no-fixture { @apply mt-3 rounded-xl border border-dashed border-line px-3 py-2.5 text-center text-xs text-muted-foreground; }
  .card-tags { @apply fade-x no-scrollbar mt-3 flex gap-1.5 overflow-x-auto; }
}
</style>
