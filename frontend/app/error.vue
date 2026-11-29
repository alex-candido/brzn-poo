<script setup lang="ts">
import { ArrowLeft } from '@lucide/vue'
import type { NuxtError } from '#app'

/** Página de erro (404, 500) com o layout do site. */
const props = defineProps<{ error: NuxtError }>()
useSeoMeta({ title: `${props.error.statusMessage || 'Erro'} · BRZN` })
</script>

<template>
  <NuxtLayout>
    <SharedHero align="center" class="brzn-error-page">
      <p class="error-page-code">{{ error.statusCode }}</p>
      <h1 class="section-title mt-2">{{ error.statusCode === 404 ? (error.statusMessage || 'Página não encontrada') : 'Algo deu errado' }}</h1>
      <button type="button" class="btn-primary mt-8" @click="clearError({ redirect: '/' })"><ArrowLeft class="icon" /> Voltar para os jogos</button>
    </SharedHero>
  </NuxtLayout>
</template>

<style>
/* &.brzn-shared-hero: mais específico que o estilo do SharedHero, para ajustar o respiro e a textura */
.brzn-error-page.brzn-shared-hero {
  .hero-texture { @apply opacity-100; }
  .hero-content { @apply py-24 lg:py-24; }
  .error-page-code { @apply display text-8xl text-volt-400; }
}
</style>
