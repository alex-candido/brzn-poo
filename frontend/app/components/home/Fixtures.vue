<script setup lang="ts">
import type { EventPanel } from '~/types/brzn'

/** Seção "Próximos jogos": título centralizado e o painel sobre o fundo em dois tons (como no FANZO). */
defineProps<{ panel?: EventPanel | null; pending?: boolean }>()
const day = defineModel<string>('day', { default: 'highlights' })
const sport = defineModel<string | undefined>('sport')
</script>

<template>
  <section class="brzn-home-fixtures">
    <div class="container-page">
      <h2 class="fixtures-title hero-title">Próximos jogos</h2>
      <FixturesBoard v-model:day="day" v-model:sport="sport" :panel="panel" :pending="pending" class="mt-8" />
    </div>
  </section>
</template>

<style>
/* fundo em dois tons: branco atrás do título, cinza atrás da grade (como no FANZO) */
.brzn-home-fixtures {
  @apply bg-[linear-gradient(to_bottom,#fff_0,#fff_14rem,var(--color-mist)_14rem)] pt-12 pb-16;

  .fixtures-title { @apply text-center text-ink; }
}
</style>
