<script setup lang="ts">
import type { Component } from 'vue'

/** Estado vazio: ícone, texto e uma ação opcional (slot). */
defineProps<{ icon: Component; text: string }>()
</script>

<template>
  <div class="card flex flex-col items-center gap-3 p-10 text-center">
    <span class="inline-flex h-12 w-12 items-center justify-center rounded-full bg-mist">
      <component :is="icon" class="h-5 w-5 text-muted-foreground" />
    </span>
    <p class="text-sm text-muted-foreground">{{ text }}</p>
    <slot />
  </div>
</template>
