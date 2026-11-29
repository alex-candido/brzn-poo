<script setup lang="ts">
import { MapPin } from '@lucide/vue'
</script>

<template>
  <!-- Banner de destaque (como o banner de campanha do FANZO): compacto, com os jogos logo abaixo -->
  <section class="relative overflow-hidden bg-pitch-900 text-white">
    <div class="pointer-events-none absolute inset-0 bg-gradient-to-r from-pitch-950 via-pitch-900 to-pitch-700" />
    <div class="cover pointer-events-none absolute inset-0 bg-transparent" />
    <SharedBrandSymbol class="pointer-events-none absolute top-1/2 -right-10 hidden h-80 w-80 -translate-y-1/2 text-volt-400/15 md:block" />
    <div class="container-page relative flex flex-col gap-6 py-10 md:flex-row md:items-center md:justify-between lg:py-12">
      <div>
        <p class="eyebrow text-volt-400">Fortaleza · bares que transmitem jogos</p>
        <h1 class="hero-title mt-2 max-w-3xl">Onde assistir o jogo</h1>
        <p class="mt-3 max-w-lg text-white/70">Escolha o jogo e veja os bares perto de você que vão passar, com telão e som do jogo.</p>
      </div>
      <NuxtLink to="/venues" class="btn-primary relative"><MapPin class="h-4 w-4" /> Bares perto de mim</NuxtLink>
    </div>
  </section>
</template>
