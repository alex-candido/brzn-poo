<script setup lang="ts">
import { CalendarSearch, MapPinned, PartyPopper } from '@lucide/vue'

const steps = [
  { icon: CalendarSearch, title: 'Escolha o jogo', text: 'Futebol, MMA, Fórmula 1 e basquete, com o canal de cada transmissão.' },
  { icon: MapPinned, title: 'Ache um bar', text: 'Veja quem vai passar o jogo, do mais perto ao mais longe, com telão e som do jogo.' },
  { icon: PartyPopper, title: 'Vá torcer', text: 'Confira endereço, horário e comodidades e chame a galera.' },
]
</script>

<template>
  <section class="section bg-white">
    <div class="container-page">
      <h2 class="section-title text-center">Como funciona</h2>
      <div class="mx-auto mt-10 grid max-w-5xl gap-8 md:grid-cols-3">
        <div v-for="step in steps" :key="step.title" class="text-center">
          <span class="mx-auto inline-flex h-14 w-14 items-center justify-center rounded-2xl bg-pitch-900 text-volt-400">
            <component :is="step.icon" class="h-6 w-6" />
          </span>
          <p class="display mt-5 text-3xl">{{ step.title }}</p>
          <p class="mx-auto mt-2 max-w-xs text-sm text-muted-foreground">{{ step.text }}</p>
        </div>
      </div>
    </div>
  </section>
</template>
