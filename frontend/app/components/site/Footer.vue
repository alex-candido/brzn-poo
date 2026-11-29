<script setup lang="ts">
import type { NavigationMenu } from '~/types/brzn'

/** Rodapé (como o do FANZO): logo e redes, colunas de links reais e a barra legal com os créditos. */
defineProps<{ navigation?: NavigationMenu | null }>()
</script>

<template>
  <footer class="bg-pitch-950 text-white/70">
    <div class="container-page flex flex-col items-center gap-4 py-10 sm:flex-row sm:justify-center sm:gap-8">
      <SharedBrandLogo />
      <div class="flex items-center gap-2">
        <a v-for="social in (['instagram', 'x', 'youtube'] as const)" :key="social" href="#" :aria-label="social" class="btn-icon border-white/15 bg-transparent text-white hover:border-white">
          <SharedSocialIcon :name="social" class="h-4 w-4" />
        </a>
      </div>
    </div>
    <div class="border-y border-white/10">
      <div class="container-page grid grid-cols-2 gap-y-8 py-10 sm:grid-cols-3 lg:grid-cols-5 lg:divide-x lg:divide-white/10">
        <template v-if="navigation">
          <div v-for="col in [
            { title: 'Esportes', links: navigation.sports },
            { title: 'Competições', links: navigation.competitions },
            { title: 'Bairros', links: navigation.neighborhoods },
          ]" :key="col.title" class="lg:px-6">
            <h3 class="eyebrow mb-4 text-white">{{ col.title }}</h3>
            <ul class="space-y-2 text-sm">
              <li v-for="link in col.links" :key="link.href"><NuxtLink :to="link.href" class="hover:text-white">{{ link.label }}</NuxtLink></li>
            </ul>
          </div>
        </template>
        <div class="lg:px-6">
          <h3 class="eyebrow mb-4 text-white">BRZN</h3>
          <ul class="space-y-2 text-sm">
            <li><NuxtLink to="/about" class="hover:text-white">Sobre</NuxtLink></li>
            <li><NuxtLink to="/venues" class="hover:text-white">Bares</NuxtLink></li>
            <li><NuxtLink to="/" class="hover:text-white">Jogos</NuxtLink></li>
          </ul>
        </div>
        <div class="lg:px-6">
          <h3 class="eyebrow mb-4 text-white">Para bares</h3>
          <ul class="space-y-2 text-sm">
            <li><NuxtLink to="/about#para-bares" class="hover:text-white">Cadastre seu bar</NuxtLink></li>
            <li><a href="http://localhost:8080/swagger-ui.html" class="hover:text-white">API</a></li>
          </ul>
        </div>
      </div>
    </div>
    <div class="container-page flex flex-col gap-2 py-5 text-xs sm:flex-row sm:justify-between">
      <span>BRZN POO · trabalho final de Programação Orientada a Objetos (SMD0017)</span>
      <span>Locais &copy; <a href="https://www.openstreetmap.org/copyright" target="_blank" rel="noopener" class="underline hover:text-white">colaboradores do OpenStreetMap</a>. Programação de jogos fictícia.</span>
    </div>
  </footer>
</template>
