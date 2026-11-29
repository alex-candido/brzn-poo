<script setup lang="ts">
/** Corpo da página de marca: índice lateral fixo e as seções. */
const items = [
  { id: 'logo', label: 'Logomarca' },
  { id: 'cores', label: 'Cores' },
  { id: 'tipografia', label: 'Tipografia' },
  { id: 'componentes', label: 'Componentes' },
  { id: 'mapa', label: 'Mapa' },
  { id: 'convencoes', label: 'Convenções' },
]
</script>

<template>
  <div class="brzn-docs-body">
    <div class="docs-body-grid container-page">
      <DocsNav :items="items" />
      <div class="docs-body-sections">
        <DocsBrand />
        <DocsColors />
        <DocsTypography />
        <DocsComponents />
        <DocsMap />
        <DocsConventions />
      </div>
    </div>
  </div>
</template>

<style>
.brzn-docs-body {
  .docs-body-grid { @apply grid gap-10 py-12 lg:grid-cols-[12rem_minmax(0,1fr)]; }
  .docs-body-sections { @apply space-y-14; }
}
</style>
