<script setup lang="ts">
// Home: banner, "Próximos jogos" (Destaques + dias, como o FANZO), "Como funciona" e o CTA para bares.
useSeoMeta({
  title: 'BRZN · Onde assistir o jogo em Fortaleza',
  description: 'Os jogos da semana e os bares de Fortaleza que vão transmitir cada um.',
})

const route = useRoute()
const router = useRouter()
const day = computed({
  get: () => (route.query.day as string) || 'highlights',
  set: value => router.replace({ query: { ...route.query, day: value === 'highlights' ? undefined : value } }),
})
const sport = computed({
  get: () => (route.query.sport as string) || undefined,
  set: value => router.replace({ query: { ...route.query, sport: value } }),
})

const { fetchPanel } = useFixtures()
const { data: panel, pending } = await useAsyncData('panel', () => fetchPanel({ sport: sport.value, day: day.value }), {
  watch: [day, sport],
})
</script>

<template>
  <div>
    <HomeBanner />
    <section class="bg-[linear-gradient(to_bottom,#fff_0,#fff_14rem,var(--color-mist)_14rem)] pt-12 pb-16">
      <div class="container-page">
        <h2 class="hero-title text-center text-ink">Próximos jogos</h2>
        <div class="mt-8">
          <FixturesBoard v-model:day="day" v-model:sport="sport" :panel="panel" :pending="pending" />
        </div>
      </div>
    </section>
    <HomeHowItWorks />
    <HomeVenueCta />
  </div>
</template>
