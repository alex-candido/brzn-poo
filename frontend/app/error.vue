<script setup lang="ts">
import { ArrowLeft } from '@lucide/vue'
import type { NuxtError } from '#app'

/** Página de erro (404, 500) com o layout do site. */
const props = defineProps<{ error: NuxtError }>()
useSeoMeta({ title: `${props.error.statusMessage || 'Erro'} · BRZN` })
</script>

<template>
  <NuxtLayout>
    <section class="relative overflow-hidden bg-pitch-900 text-white">
      <div class="cover pointer-events-none absolute inset-0 bg-transparent" />
      <div class="container-page relative py-24 text-center">
        <p class="display text-8xl text-volt-400">{{ error.statusCode }}</p>
        <h1 class="section-title mt-2">{{ error.statusCode === 404 ? (error.statusMessage || 'Página não encontrada') : 'Algo deu errado' }}</h1>
        <button type="button" class="btn-primary mt-8" @click="clearError({ redirect: '/' })"><ArrowLeft class="h-4 w-4" /> Voltar para os jogos</button>
      </div>
    </section>
  </NuxtLayout>
</template>
