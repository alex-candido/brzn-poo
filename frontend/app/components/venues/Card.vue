<script setup lang="ts">
import { Monitor, Volume2 } from '@lucide/vue'
import type { VenueCard } from '~/types/brzn'

/** Card do bar (como o do FANZO): capa, nome, distância e bairro, som/telão, próximo jogo e comodidades. */
defineProps<{ venue: VenueCard; selected?: boolean }>()
</script>

<template>
  <article :id="`venue-${venue.slug}`" class="card transition-shadow hover:shadow-lift" :class="selected && 'ring-2 ring-volt-500'">
    <NuxtLink :to="`/venues/${venue.slug}`" class="block" :aria-label="venue.name">
      <VenuesCover :slug="venue.slug" :name="venue.name" :type-label="venue.typeLabel" class="h-44" />
    </NuxtLink>
    <div class="p-4">
      <NuxtLink :to="`/venues/${venue.slug}`" class="card-title text-[17px] hover:underline">{{ venue.name }}</NuxtLink>
      <div class="mt-1 flex items-center gap-2 text-xs text-muted-foreground">
        <span class="font-semibold text-ink">{{ venue.distanceLabel }}</span>
        <span class="text-line">|</span>
        <span>{{ venue.neighborhood }}</span>
        <span class="ml-auto flex items-center gap-1.5 text-ink/70">
          <Volume2 v-if="venue.gameSound" class="h-4 w-4" aria-label="Jogo com som" />
          <Monitor v-if="venue.bigScreen" class="h-4 w-4" aria-label="Telão" />
        </span>
      </div>
      <FixturesMini v-if="venue.nextScreening" :fixture="venue.nextScreening" class="mt-3" />
      <div v-else class="mt-3 rounded-xl border border-dashed border-line px-3 py-2.5 text-center text-xs text-muted-foreground">Sem jogos programados</div>
      <div v-if="venue.amenities?.length" class="fade-x no-scrollbar mt-3 flex gap-1.5 overflow-x-auto">
        <span v-for="amenity in venue.amenities" :key="amenity" class="tag">{{ amenity }}</span>
      </div>
    </div>
  </article>
</template>
