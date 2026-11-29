<script setup lang="ts">
import { ArrowRight } from '@lucide/vue'
</script>

<template>
  <section class="relative overflow-hidden bg-pitch-900 text-white">
    <div class="cover pointer-events-none absolute inset-0 bg-transparent opacity-70" />
    <div class="container-page relative flex flex-col items-start gap-6 py-12 md:flex-row md:items-center md:justify-between">
      <div>
        <h2 class="section-title">Tem um bar? Coloque seus jogos no BRZN</h2>
        <p class="mt-2 max-w-xl text-white/70">Monte o catálogo de exibição em minutos e apareça para quem procura onde assistir.</p>
      </div>
      <NuxtLink to="/about#para-bares" class="btn-primary shrink-0">Cadastre seu bar <ArrowRight class="h-4 w-4" /></NuxtLink>
    </div>
  </section>
</template>
