<script setup lang="ts">
import { MapPin } from '@lucide/vue'

const { current } = useRegion()
</script>

<template>
  <!-- Banner de destaque (como o banner de campanha do FANZO): compacto, com os jogos logo abaixo -->
  <section class="brzn-home-banner">
    <div class="banner-gradient" />
    <div class="banner-texture" />
    <SharedBrandSymbol class="banner-symbol" />
    <div class="banner-content container-page">
      <div>
        <p class="eyebrow text-volt-400">{{ current?.label }} · bares que transmitem jogos</p>
        <h1 class="banner-title hero-title">Onde assistir o jogo</h1>
        <p class="banner-text">Escolha o jogo e veja os bares perto de você que vão passar, com telão e som do jogo.</p>
      </div>
      <NuxtLink to="/venues" class="btn-primary relative"><MapPin class="icon" /> Bares perto de mim</NuxtLink>
    </div>
  </section>
</template>

<style>
.brzn-home-banner {
  @apply relative overflow-hidden bg-pitch-900 text-white;

  .banner-gradient { @apply pointer-events-none absolute inset-0 bg-gradient-to-r from-pitch-950 via-pitch-900 to-pitch-700; }
  .banner-texture { @apply cover pointer-events-none absolute inset-0 bg-transparent; }
  .banner-symbol { @apply pointer-events-none absolute top-1/2 -right-10 hidden h-80 w-80 -translate-y-1/2 text-volt-400/15 md:block; }
  .banner-content { @apply relative flex flex-col gap-6 py-10 md:flex-row md:items-center md:justify-between lg:py-12; }
  .banner-title { @apply mt-2 max-w-3xl; }
  .banner-text { @apply mt-3 max-w-lg text-white/70; }
}
</style>
