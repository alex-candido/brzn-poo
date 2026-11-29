<script setup lang="ts">
/** Seção da página de marca: âncora para o índice lateral, título display e texto de apoio. */
defineProps<{ id: string; title: string; lead?: string }>()
</script>

<template>
  <section :id="id" class="brzn-docs-section">
    <h2 class="section-title">{{ title }}</h2>
    <p v-if="lead" class="docs-section-lead">{{ lead }}</p>
    <div class="docs-section-body"><slot /></div>
  </section>
</template>

<style>
.brzn-docs-section {
  @apply scroll-mt-28 border-b border-line pb-14;

  .docs-section-lead { @apply meta mt-3 max-w-2xl text-base; }
  .docs-section-body { @apply mt-8; }
}
</style>
