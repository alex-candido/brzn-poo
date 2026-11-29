<script setup lang="ts">
/** Índice lateral da página de marca (âncoras das seções). */
defineProps<{ items: { id: string; label: string }[] }>()
</script>

<template>
  <nav class="brzn-docs-nav" aria-label="Nesta página">
    <p class="eyebrow">Nesta página</p>
    <a v-for="item in items" :key="item.id" :href="`#${item.id}`" class="docs-nav-link">{{ item.label }}</a>
  </nav>
</template>

<style>
.brzn-docs-nav {
  @apply hidden flex-col gap-1 lg:sticky lg:top-28 lg:flex;

  .docs-nav-link { @apply rounded-lg px-3 py-1.5 text-sm font-medium text-muted-foreground transition hover:bg-mist hover:text-ink; }
}
</style>
