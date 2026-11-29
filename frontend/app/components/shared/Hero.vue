<script setup lang="ts">
/** Seção escura com a textura de gramado e o símbolo da marca ao fundo (About, jogo, erro). */
withDefaults(defineProps<{ align?: 'left' | 'center'; symbol?: boolean }>(), { align: 'left', symbol: false })
</script>

<template>
  <section class="brzn-shared-hero" :class="`is-${align}`">
    <div class="hero-texture" />
    <SharedBrandSymbol v-if="symbol" class="hero-symbol" />
    <div class="hero-content container-page"><slot /></div>
  </section>
</template>

<style>
.brzn-shared-hero {
  @apply relative overflow-hidden bg-pitch-900 text-white;

  .hero-texture { @apply cover pointer-events-none absolute inset-0 bg-transparent opacity-70; }
  .hero-symbol { @apply pointer-events-none absolute -top-24 -right-24 h-[28rem] w-[28rem] text-white/5; }
  .hero-content { @apply relative py-10 lg:py-14; }
  &.is-center .hero-content { @apply text-center; }
}
</style>
