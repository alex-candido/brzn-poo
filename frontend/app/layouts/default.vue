<script setup lang="ts">
const { fetchNavigation } = useSite()
const { data: navigation } = await useAsyncData('navigation', fetchNavigation)
</script>

<template>
  <div class="flex min-h-screen flex-col">
    <SiteHeader :navigation="navigation" />
    <main class="flex-1"><slot /></main>
    <SiteFooter :navigation="navigation" />
  </div>
</template>
