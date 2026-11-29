<script setup lang="ts">
import { Menu, Search } from '@lucide/vue'
import type { NavigationMenu } from '~/types/brzn'

/** Cabeçalho fixo: menu lateral, logo, região ativa, links, busca global e o CTA para bares. */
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
  <header class="brzn-site-header">
    <div class="header-bar container-page">
      <button type="button" class="header-icon-button" aria-label="Abrir menu" @click="menuOpen = true">
        <Menu class="icon-md" />
      </button>
      <SharedBrandLogo />
      <SiteRegionPicker />
      <nav class="header-nav">
        <NuxtLink
          v-for="link in links" :key="link.to" :to="link.to"
          class="header-nav-link" :class="{ 'is-active': link.active() }"
        >
          {{ link.label }}
        </NuxtLink>
      </nav>
      <button type="button" class="header-search" @click="searchOpen = true">
        <Search class="icon" />
        Busque times, bairros e bares
      </button>
      <button type="button" class="header-icon-button header-search-mobile" aria-label="Buscar" @click="searchOpen = true">
        <Search class="icon-md" />
      </button>
      <NuxtLink to="/about#para-bares" class="header-cta btn-primary btn-sm">Cadastre seu bar</NuxtLink>
    </div>
    <SiteSideMenu v-model:open="menuOpen" :navigation="navigation" />
    <SiteSearchDialog v-model:open="searchOpen" />
  </header>
</template>

<style>
.brzn-site-header {
  @apply sticky top-0 z-40 bg-pitch-900 text-white;

  .header-bar { @apply flex h-16 items-center gap-3 lg:h-20; }
  .header-icon-button { @apply btn-icon border-white/15 bg-transparent text-white hover:border-white; }
  .header-nav { @apply ml-3 hidden items-center divide-x divide-white/10 md:flex; }
  .header-nav-link {
    @apply px-3 py-1 text-sm font-semibold text-white/75 transition hover:text-white;
    &.is-active { @apply text-volt-400 hover:text-volt-400; }
  }
  .header-search { @apply ml-auto hidden h-11 w-full max-w-sm items-center gap-2 rounded-full bg-white/10 px-4 text-left text-sm text-white/60 ring-1 ring-white/10 transition hover:bg-white/15 sm:flex; }
  .header-search-mobile { @apply ml-auto sm:hidden; }
  .header-cta { @apply hidden lg:inline-flex; }
}
</style>
