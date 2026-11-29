<script setup lang="ts">
// Onde assistir este jogo (como o "bars-showing" do FANZO): o jogo em destaque e a busca filtrada por ele.
const route = useRoute()
const code = route.params.code as string
const { fetchFixture } = useFixtures()
const { data: fixture, error } = await useAsyncData(`fixture:${code}`, () => fetchFixture(code))
if (error.value || !fixture.value) {
  throw createError({ statusCode: 404, statusMessage: 'Jogo não encontrado', fatal: true })
}
useSeoMeta({ title: `${fixture.value.displayTitle}: onde assistir em Fortaleza · BRZN` })
</script>

<template>
  <div v-if="fixture">
    <FixturesHero :fixture="fixture" />
    <FixturesVenuesHeader />
    <VenuesSearch :event-code="code" />
  </div>
</template>
