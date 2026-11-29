<script setup lang="ts">
import { Menu, Search } from '@lucide/vue'
import type { NavigationMenu } from '~/types/brzn'

/** Cabeçalho fixo: menu lateral, logo, links, busca global e o CTA para bares. */
defineProps<{ navigation?: NavigationMenu | null }>()

const route = useRoute()
const menuOpen = ref(false)
const searchOpen = ref(false)

const links = [
  { label: 'Jogos', to: '/', active: () => route.path === '/' || route.path.startsWith('/events') },
  { label: 'Bares', to: '/venues', active: () => route.path.startsWith('/venues') },
  { label: 'Sobre', to: '/about', active: () => route.path === '/about' },
]
</script>

<template>
  <header class="sticky top-0 z-40 bg-pitch-900 text-white">
    <div class="container-page flex h-16 items-center gap-3 lg:h-20">
      <button type="button" class="btn-icon border-white/15 bg-transparent text-white hover:border-white" aria-label="Abrir menu" @click="menuOpen = true">
        <Menu class="h-5 w-5" />
      </button>
      <SharedBrandLogo />
      <nav class="ml-3 hidden items-center divide-x divide-white/10 md:flex">
        <NuxtLink
          v-for="link in links" :key="link.to" :to="link.to"
          class="px-3 py-1 text-sm font-semibold transition"
          :class="link.active() ? 'text-volt-400' : 'text-white/75 hover:text-white'"
        >
          {{ link.label }}
        </NuxtLink>
      </nav>
      <button
        type="button"
        class="ml-auto hidden h-11 w-full max-w-sm items-center gap-2 rounded-full bg-white/10 px-4 text-left text-sm text-white/60 ring-1 ring-white/10 transition hover:bg-white/15 sm:flex"
        @click="searchOpen = true"
      >
        <Search class="h-4 w-4" />
        Busque times, bairros e bares
      </button>
      <button type="button" class="btn-icon ml-auto border-white/15 bg-transparent text-white hover:border-white sm:hidden" aria-label="Buscar" @click="searchOpen = true">
        <Search class="h-5 w-5" />
      </button>
      <NuxtLink to="/about#para-bares" class="btn-primary btn-sm hidden lg:inline-flex">Cadastre seu bar</NuxtLink>
    </div>
    <SiteSideMenu v-model:open="menuOpen" :navigation="navigation" />
    <SiteSearchDialog v-model:open="searchOpen" />
  </header>
</template>
