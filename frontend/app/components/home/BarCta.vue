<script setup lang="ts">
import { ArrowRight } from '@lucide/vue'
</script>

<template>
  <!-- Chamada para bares no fim da home -->
  <SharedHero class="brzn-home-bar-cta">
    <div>
      <h2 class="section-title">Tem um bar? Coloque seus jogos no BRZN</h2>
      <p class="bar-cta-text">Monte o catálogo de exibição em minutos e apareça para quem procura onde assistir.</p>
    </div>
    <NuxtLink to="/about#para-bares" class="btn-primary shrink-0">Cadastre seu bar <ArrowRight class="icon" /></NuxtLink>
  </SharedHero>
</template>

<style>
/* &.brzn-shared-hero: mais específico que o estilo do SharedHero, para trocar o respiro e o layout */
.brzn-home-bar-cta.brzn-shared-hero {
  .hero-content { @apply flex flex-col items-start gap-6 py-12 md:flex-row md:items-center md:justify-between lg:py-12; }
  .bar-cta-text { @apply mt-2 max-w-xl text-white/70; }
}
</style>
