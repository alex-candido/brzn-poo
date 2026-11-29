<script setup lang="ts">
// Região ativa primeiro: menu, rodapé e buscas dependem dela.
const { slug, loadRegions } = useRegion()
await loadRegions()

const { fetchNavigation } = useSite()
const { data: navigation } = await useAsyncData(() => `navigation:${slug.value}`, () => fetchNavigation(slug.value))
</script>

<template>
  <div class="flex min-h-screen flex-col">
    <SiteHeader :navigation="navigation" />
    <main class="flex-1"><slot /></main>
    <SiteFooter :navigation="navigation" />
  </div>
</template>
