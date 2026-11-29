<script setup lang="ts">
/** Ícones de redes sociais (o Lucide não traz mais ícones de marcas). Traço simples, currentColor. */
defineProps<{ name: 'instagram' | 'x' | 'youtube' }>()
</script>

<template>
  <svg class="brzn-shared-social-icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true">
    <template v-if="name === 'instagram'">
      <rect x="3" y="3" width="18" height="18" rx="5" />
      <circle cx="12" cy="12" r="4" />
      <circle cx="17.5" cy="6.5" r="1" fill="currentColor" stroke="none" />
    </template>
    <path v-else-if="name === 'x'" d="M4 4l16 16M20 4L4 20" />
    <template v-else>
      <rect x="2.5" y="5" width="19" height="14" rx="4" />
      <path d="M10 9.5v5l4.5-2.5z" fill="currentColor" stroke="none" />
    </template>
  </svg>
</template>
