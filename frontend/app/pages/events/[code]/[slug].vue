<script setup lang="ts">
// Onde assistir este jogo (como o "bars-showing" do FANZO): o jogo em destaque e a busca filtrada por ele.
const route = useRoute()
const code = route.params.code as string
const { fetchFixture } = useFixtures()
const { data: fixture, error } = await useAsyncData(`fixture:${code}`, () => fetchFixture(code))
if (error.value || !fixture.value) {
  throw createError({ statusCode: 404, statusMessage: 'Jogo não encontrado', fatal: true })
}
const { current } = useRegion()
useSeoMeta({ title: () => `${fixture.value?.displayTitle}: onde assistir em ${current.value?.label ?? ''} · BRZN` })
</script>

<template>
  <div v-if="fixture">
    <FixturesHero :fixture="fixture" />
    <FixturesBarsHeader />
    <BarsSearch :event-code="code" />
  </div>
</template>
