<script setup lang="ts">
/** Logo horizontal: símbolo + wordmark BRZN. tone 'light' (sobre escuro) ou 'dark' (sobre claro). */
withDefaults(defineProps<{ tone?: 'light' | 'dark' }>(), { tone: 'light' })
</script>

<template>
  <NuxtLink to="/" class="brzn-shared-brand-logo flex items-center gap-2" aria-label="BRZN, página inicial">
    <SharedBrandSymbol class="h-8 w-8" :class="tone === 'dark' ? 'text-pitch-900' : 'text-volt-400'" />
    <span class="display text-[2rem]" :class="tone === 'dark' ? 'text-ink' : 'text-white'">BRZN</span>
  </NuxtLink>
</template>
