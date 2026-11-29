<script setup lang="ts">
// Home: banner, "Próximos jogos" (Destaques + dias, como o FANZO), "Como funciona" e o CTA para bares.
const { current } = useRegion()
useSeoMeta({
  title: () => `BRZN · Onde assistir o jogo em ${current.value?.label ?? ''}`,
  description: () => `Os jogos da semana e os bares em ${current.value?.label ?? ''} que vão transmitir cada um.`,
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
    <HomeFixtures v-model:day="day" v-model:sport="sport" :panel="panel" :pending="pending" />
    <HomeHowItWorks />
    <HomeBarCta />
  </div>
</template>
