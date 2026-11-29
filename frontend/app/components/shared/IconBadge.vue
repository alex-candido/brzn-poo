<script setup lang="ts">
/** Ícone dentro de um círculo claro (comodidades, resultados da busca). */
defineProps<{ icon: unknown }>()
</script>

<template>
  <span class="brzn-shared-icon-badge"><component :is="icon" class="icon-badge-icon" /></span>
</template>

<style>
.brzn-shared-icon-badge {
  @apply inline-flex h-9 w-9 shrink-0 items-center justify-center rounded-full bg-mist;
  .icon-badge-icon { @apply icon text-pitch-700; }
}
</style>
