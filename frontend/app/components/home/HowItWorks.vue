<script setup lang="ts">
import { CalendarSearch, MapPinned, PartyPopper } from '@lucide/vue'

const steps = [
  { icon: CalendarSearch, title: 'Escolha o jogo', text: 'Futebol, MMA, Fórmula 1 e basquete, com o canal de cada transmissão.' },
  { icon: MapPinned, title: 'Ache um bar', text: 'Veja quem vai passar o jogo, do mais perto ao mais longe, com telão e som do jogo.' },
  { icon: PartyPopper, title: 'Vá torcer', text: 'Confira endereço, horário e comodidades e chame a galera.' },
]
</script>

<template>
  <section class="brzn-home-how-it-works">
    <div class="container-page">
      <h2 class="section-title text-center">Como funciona</h2>
      <div class="how-it-works-steps">
        <div v-for="step in steps" :key="step.title" class="how-it-works-step">
          <span class="how-it-works-icon">
            <component :is="step.icon" class="h-6 w-6" />
          </span>
          <p class="how-it-works-title">{{ step.title }}</p>
          <p class="how-it-works-text">{{ step.text }}</p>
        </div>
      </div>
    </div>
  </section>
</template>

<style>
.brzn-home-how-it-works {
  @apply section bg-white;

  .how-it-works-steps { @apply mx-auto mt-10 grid max-w-5xl gap-8 md:grid-cols-3; }
  .how-it-works-step { @apply text-center; }
  .how-it-works-icon { @apply mx-auto inline-flex h-14 w-14 items-center justify-center rounded-2xl bg-pitch-900 text-volt-400; }
  .how-it-works-title { @apply display mt-5 text-3xl; }
  .how-it-works-text { @apply meta mx-auto mt-2 max-w-xs; }
}
</style>
