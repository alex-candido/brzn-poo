<script setup lang="ts">
import { ChevronRight, MapPin, Calendar, Search, Shield, Beer, Trophy } from '@lucide/vue'
import { refDebounced } from '@vueuse/core'
import type { SearchResults } from '~/types/brzn'

/** Busca global (como a do FANZO): times levam ao próximo jogo; também bares, bairros e competições. */
const open = defineModel<boolean>('open', { default: false })

const { search } = useSite()
const query = ref('')
const debounced = refDebounced(query, 250)
const results = ref<SearchResults | null>(null)
const icons: Record<string, unknown> = { shield: Shield, beer: Beer, 'map-pin': MapPin, trophy: Trophy }

watch(debounced, async (q) => {
  results.value = q.trim().length >= 2 ? await search(q) : null
})

const route = useRoute()
watch(() => route.fullPath, () => { open.value = false })
</script>

<template>
  <Dialog v-model:open="open">
    <DialogContent class="top-6 max-w-4xl translate-y-0 gap-0 p-0 sm:top-10">
      <DialogTitle class="sr-only">Buscar</DialogTitle>
      <DialogDescription class="sr-only">Busque times, bairros, bares e competições</DialogDescription>
      <div class="flex items-center gap-3 border-b border-line p-4 pr-12">
        <label class="flex h-11 flex-1 items-center gap-2 rounded-full border border-pitch-900 px-4">
          <Search class="h-4 w-4 text-muted-foreground" />
          <input v-model="query" type="search" autofocus placeholder="Busque times, bairros, bares e competições" class="w-full bg-transparent text-sm outline-none placeholder:text-muted-foreground">
        </label>
      </div>
      <div class="max-h-[70vh] overflow-y-auto p-4 sm:p-6">
        <p v-if="!results" class="text-sm text-muted-foreground">Digite pelo menos 2 letras. Ex.: Fortaleza, Meireles, UFC.</p>
        <p v-else-if="results.empty" class="text-sm text-muted-foreground">Nada encontrado para "{{ results.query }}".</p>
        <div v-else class="space-y-6">
          <section v-for="group in results.groups" :key="group.title">
            <h3 class="eyebrow mb-3 flex items-center gap-2 text-ink">
              <component :is="icons[group.icon ?? ''] ?? Search" class="h-3.5 w-3.5" />
              {{ group.title }}
            </h3>
            <div class="grid gap-2 sm:grid-cols-2">
              <NuxtLink
                v-for="hit in group.hits" :key="`${hit.href}${hit.title}`" :to="hit.href"
                class="flex items-center gap-3 rounded-xl p-3 ring-1 ring-line transition hover:ring-pitch-900"
              >
                <SharedCrest v-if="hit.badge" :short="hit.badge" />
                <div class="min-w-0 flex-1">
                  <div class="card-title truncate">{{ hit.title }}</div>
                  <div class="truncate text-xs text-muted-foreground">{{ hit.subtitle }}</div>
                </div>
                <ChevronRight class="h-4 w-4 text-muted-foreground" />
              </NuxtLink>
            </div>
          </section>
        </div>
        <div class="mt-6 grid gap-2 border-t border-line pt-4 sm:grid-cols-2">
          <NuxtLink to="/venues" class="flex items-center gap-2 rounded-xl bg-mist p-3 text-sm font-semibold hover:bg-line">
            <MapPin class="h-4 w-4" /> Ver todos os bares <ChevronRight class="ml-auto h-4 w-4" />
          </NuxtLink>
          <NuxtLink to="/" class="flex items-center gap-2 rounded-xl bg-mist p-3 text-sm font-semibold hover:bg-line">
            <Calendar class="h-4 w-4" /> Ver todos os jogos <ChevronRight class="ml-auto h-4 w-4" />
          </NuxtLink>
        </div>
      </div>
    </DialogContent>
  </Dialog>
</template>
