<script setup lang="ts">
// Página do bar (como a do FANZO): corpo com card fixo, mapa de localização e bares próximos.
const route = useRoute()
const slug = route.params.slug as string
const { fetchVenue } = useVenue()
const { data: venue, error } = await useAsyncData(`venue:${slug}`, () => fetchVenue(slug))
if (error.value || !venue.value) {
  throw createError({ statusCode: 404, statusMessage: 'Bar não encontrado', fatal: true })
}
useSeoMeta({
  title: `${venue.value.name}: bar para assistir jogos em ${venue.value.neighborhood} · BRZN`,
  description: venue.value.description,
})
</script>

<template>
  <div v-if="venue">
    <VenueBody :venue="venue" />
    <VenueLocationMap :venue="venue" />
    <VenueNearby :venues="venue.nearby ?? []" />
  </div>
</template>
