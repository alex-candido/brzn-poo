<script setup lang="ts">
import { CalendarX } from '@lucide/vue'
import type { VenueDetail } from '~/types/brzn'

/** Corpo da página do bar: conteúdo à esquerda e o card fixo à direita, desde o topo (como no FANZO). */
defineProps<{ venue: VenueDetail }>()
</script>

<template>
  <div class="brzn-bar-body">
    <div class="body-grid container-page">
      <div class="body-main">
        <BarHeader :venue="venue" />
        <BarsCover :slug="venue.slug" :name="venue.name" :type-label="venue.typeLabel" class="body-cover" />
        <SharedPanel v-if="venue.description" title="Sobre o bar">
          <p class="body-description">{{ venue.description }}</p>
        </SharedPanel>
        <SharedPanel title="Próximos jogos">
          <div v-if="venue.upcoming?.length" class="body-fixtures">
            <FixturesCard v-for="fixture in venue.upcoming" :key="fixture.code" :fixture="fixture" />
          </div>
          <SharedEmptyState v-else :icon="CalendarX" text="Este bar ainda não tem jogos programados." />
        </SharedPanel>
        <SharedPanel v-if="venue.openingHours?.length" title="Horário">
          <ul class="body-hours">
            <li v-for="line in venue.openingHours" :key="line" class="body-hours-row">{{ line }}</li>
          </ul>
        </SharedPanel>
        <SharedPanel v-if="venue.amenities?.length" title="Comodidades">
          <BarAmenities :amenities="venue.amenities" />
        </SharedPanel>
        <SharedPanel v-if="venue.favouriteSports?.length" title="Esportes favoritos">
          <div class="body-sports"><span v-for="sport in venue.favouriteSports" :key="sport" class="tag">{{ sport }}</span></div>
        </SharedPanel>
      </div>
      <div><BarSideCard :venue="venue" /></div>
    </div>
  </div>
</template>

<style>
.brzn-bar-body {
  @apply bg-white;

  .body-grid { @apply grid gap-8 pt-6 pb-12 lg:grid-cols-[minmax(0,1fr)_22rem]; }
  .body-main { @apply space-y-6; }
  .body-cover { @apply h-64 rounded-2xl sm:h-80; }
  .body-description { @apply text-base text-ink/80; }
  .body-fixtures { @apply grid gap-4 sm:grid-cols-2 xl:grid-cols-3; }
  .body-hours { @apply grid gap-x-8 sm:grid-cols-2; }
  .body-hours-row { @apply border-b border-line py-2.5 text-sm; }
  .body-sports { @apply flex flex-wrap gap-2; }
}
</style>
