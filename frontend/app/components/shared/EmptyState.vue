<script setup lang="ts">
import type { Component } from 'vue'

/** Estado vazio: ícone, texto e uma ação opcional (slot). */
defineProps<{ icon: Component; text: string }>()
</script>

<template>
  <div class="brzn-shared-empty-state">
    <span class="empty-state-icon"><component :is="icon" class="icon-md" /></span>
    <p class="meta">{{ text }}</p>
    <slot />
  </div>
</template>

<style>
.brzn-shared-empty-state {
  @apply card flex flex-col items-center gap-3 p-10 text-center;

  .empty-state-icon { @apply inline-flex h-12 w-12 items-center justify-center rounded-full bg-mist text-muted-foreground; }
}
</style>
