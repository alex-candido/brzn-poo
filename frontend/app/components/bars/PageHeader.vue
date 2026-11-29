<script setup lang="ts">
const { current } = useRegion()
</script>

<template>
  <section class="brzn-bars-page-header">
    <div class="page-header-inner container-page">
      <h1 class="page-title text-ink">Bares e pubs<SharedBrandMark /></h1>
      <p class="page-header-lead">Bares que transmitem jogos em {{ current?.label }}. Escolha um bairro ou use sua localização.</p>
    </div>
  </section>
</template>

<style>
.brzn-bars-page-header {
  @apply bg-white;

  .page-header-inner { @apply pt-8 pb-4; }
  .page-header-lead { @apply mt-3 text-muted-foreground sm:text-lg; }
}
</style>
