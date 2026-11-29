<script setup lang="ts">
import { ChevronRight } from '@lucide/vue'

const cards = [
  { title: 'Sou torcedor', text: 'Descubra onde passa o jogo do seu time, com telão, som e clima de estádio.', to: '/', cta: 'Ver jogos' },
  { title: 'Tenho um bar', text: 'Monte a programação de jogos do seu bar e apareça para quem procura onde assistir.', to: '/venues', cta: 'Ver bares no BRZN' },
  { title: 'Sou uma marca', text: 'Leve sua marca para onde a torcida está nos dias de jogo.', to: '/about', cta: 'Falar com a gente' },
]
</script>

<template>
  <!-- "Diga quem você é…" com cards por público, sobre o desenho de um campo (como no FANZO) -->
  <section id="para-bares" class="brzn-about-audience">
    <AboutPitchLines class="audience-pitch" />
    <div class="audience-content container-page">
      <h2 class="audience-title section-title">Diga quem você é, <em class="text-volt-400">e a gente mostra</em> como o BRZN ajuda</h2>
      <div class="audience-grid">
        <NuxtLink v-for="card in cards" :key="card.title" :to="card.to" class="audience-card">
          <div>
            <h3 class="audience-card-title">{{ card.title }}</h3>
            <p class="audience-card-text">{{ card.text }}</p>
          </div>
          <span class="audience-card-cta">{{ card.cta }} <ChevronRight class="icon" /></span>
        </NuxtLink>
      </div>
    </div>
  </section>
</template>

<style>
.brzn-about-audience {
  @apply relative overflow-hidden bg-pitch-800 text-white;

  .audience-pitch { @apply pointer-events-none absolute inset-0 h-full w-full text-white/[0.06]; }
  .audience-content { @apply relative py-16 lg:py-20; }
  .audience-title { @apply max-w-4xl; }
  .audience-grid { @apply mt-10 grid gap-4 sm:grid-cols-2 lg:grid-cols-3; }
  .audience-card { @apply flex flex-col justify-between gap-6 rounded-2xl bg-pitch-900/80 p-5 ring-1 ring-white/10 transition hover:bg-pitch-700; }
  .audience-card-title { @apply display text-3xl text-white; }
  .audience-card-text { @apply mt-2 text-sm text-white/70; }
  .audience-card-cta { @apply flex items-center justify-between rounded-xl bg-white/5 px-4 py-2.5 text-sm font-semibold; }
  .audience-card:hover .audience-card-cta { @apply bg-white/10; }
}
</style>
