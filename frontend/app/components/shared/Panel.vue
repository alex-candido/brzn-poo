<script setup lang="ts">
/** Card branco com título display (seções da página do bar e de outras páginas internas). */
defineProps<{ title: string }>()
</script>

<template>
  <section class="brzn-shared-panel">
    <h2 class="panel-title">{{ title }}</h2>
    <div class="panel-body"><slot /></div>
  </section>
</template>

<style>
.brzn-shared-panel {
  @apply panel;
  .panel-body { @apply mt-5; }
}
</style>
