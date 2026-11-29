<script setup lang="ts">
import { CalendarX } from '@lucide/vue'
import type { VenueDetail } from '~/types/brzn'

/** Corpo da página do bar: conteúdo à esquerda e o card fixo à direita, desde o topo (como no FANZO). */
defineProps<{ venue: VenueDetail }>()
</script>

<template>
  <div class="bg-white">
    <div class="container-page grid gap-8 pt-6 pb-12 lg:grid-cols-[minmax(0,1fr)_22rem]">
      <div class="space-y-6">
        <VenueHeader :venue="venue" />
        <VenuesCover :slug="venue.slug" :name="venue.name" :type-label="venue.typeLabel" class="h-64 rounded-2xl sm:h-80" />
        <VenueSection v-if="venue.description" title="Sobre o bar">
          <p class="text-base text-ink/80">{{ venue.description }}</p>
        </VenueSection>
        <VenueSection title="Próximos jogos">
          <div v-if="venue.upcoming?.length" class="grid gap-4 sm:grid-cols-2 xl:grid-cols-3">
            <FixturesCard v-for="fixture in venue.upcoming" :key="fixture.code" :fixture="fixture" />
          </div>
          <SharedEmptyState v-else :icon="CalendarX" text="Este bar ainda não tem jogos programados." />
        </VenueSection>
        <VenueSection v-if="venue.openingHours?.length" title="Horário">
          <dl class="grid gap-x-8 sm:grid-cols-2">
            <div v-for="line in venue.openingHours" :key="line" class="border-b border-line py-2.5 text-sm">{{ line }}</div>
          </dl>
        </VenueSection>
        <VenueSection v-if="venue.amenities?.length" title="Comodidades">
          <VenueAmenities :amenities="venue.amenities" />
        </VenueSection>
        <VenueSection v-if="venue.favouriteSports?.length" title="Esportes favoritos">
          <div class="flex flex-wrap gap-2"><span v-for="sport in venue.favouriteSports" :key="sport" class="tag">{{ sport }}</span></div>
        </VenueSection>
      </div>
      <div><VenueSideCard :venue="venue" /></div>
    </div>
  </div>
</template>
