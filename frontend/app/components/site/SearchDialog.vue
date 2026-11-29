<script setup lang="ts">
import { ChevronRight, MapPin, Calendar, Search, Shield, Beer, Trophy } from '@lucide/vue'
import { refDebounced } from '@vueuse/core'
import type { SearchResults } from '~/types/brzn'

/** Busca global (como a do FANZO): times levam ao próximo jogo; também bares, bairros e competições. */
const open = defineModel<boolean>('open', { default: false })

const { search } = useSite()
const { slug: region } = useRegion()
const query = ref('')
const debounced = refDebounced(query, 250)
const results = ref<SearchResults | null>(null)
const icons: Record<string, unknown> = { shield: Shield, beer: Beer, 'map-pin': MapPin, trophy: Trophy }
const shortcuts = [
  { label: 'Ver todos os bares', to: '/venues', icon: MapPin },
  { label: 'Ver todos os jogos', to: '/', icon: Calendar },
]

watch(debounced, async (q) => {
  results.value = q.trim().length >= 2 ? await search(q, region.value) : null
})

const route = useRoute()
watch(() => route.fullPath, () => { open.value = false })
</script>

<template>
  <Dialog v-model:open="open">
    <DialogContent class="brzn-site-search-dialog">
      <DialogTitle class="sr-only">Buscar</DialogTitle>
      <DialogDescription class="sr-only">Busque times, bairros, bares e competições</DialogDescription>
      <div class="search-dialog-head">
        <label class="search-dialog-field">
          <Search class="icon text-muted-foreground" />
          <input v-model="query" type="search" autofocus placeholder="Busque times, bairros, bares e competições" class="search-dialog-input">
        </label>
      </div>
      <div class="search-dialog-body">
        <p v-if="!results" class="meta">Digite pelo menos 2 letras. Ex.: Ceará, Meireles, UFC.</p>
        <p v-else-if="results.empty" class="meta">Nada encontrado para "{{ results.query }}".</p>
        <div v-else class="search-dialog-groups">
          <section v-for="group in results.groups" :key="group.title">
            <h3 class="search-dialog-group-title">
              <component :is="icons[group.icon ?? ''] ?? Search" class="icon-sm" />
              {{ group.title }}
            </h3>
            <div class="search-dialog-hits">
              <NuxtLink v-for="hit in group.hits" :key="`${hit.href}${hit.title}`" :to="hit.href" class="search-dialog-hit">
                <SharedCrest v-if="hit.badge" :short="hit.badge" />
                <div class="min-w-0 flex-1">
                  <div class="card-title truncate">{{ hit.title }}</div>
                  <div class="meta truncate text-xs">{{ hit.subtitle }}</div>
                </div>
                <ChevronRight class="icon text-muted-foreground" />
              </NuxtLink>
            </div>
          </section>
        </div>
        <div class="search-dialog-shortcuts">
          <NuxtLink v-for="s in shortcuts" :key="s.to" :to="s.to" class="search-dialog-shortcut">
            <component :is="s.icon" class="icon" /> {{ s.label }} <ChevronRight class="icon ml-auto" />
          </NuxtLink>
        </div>
      </div>
    </DialogContent>
  </Dialog>
</template>

<style>
.brzn-site-search-dialog {
  @apply top-6 max-w-4xl translate-y-0 gap-0 p-0 sm:top-10;

  .search-dialog-head { @apply flex items-center gap-3 border-b border-line p-4 pr-12; }
  .search-dialog-field { @apply flex h-11 flex-1 items-center gap-2 rounded-full border border-pitch-900 px-4; }
  .search-dialog-input { @apply w-full bg-transparent text-sm outline-none placeholder:text-muted-foreground; }
  .search-dialog-body { @apply max-h-[70vh] overflow-y-auto p-4 sm:p-6; }
  .search-dialog-groups { @apply space-y-6; }
  .search-dialog-group-title { @apply eyebrow mb-3 flex items-center gap-2 text-ink; }
  .search-dialog-hits { @apply grid gap-2 sm:grid-cols-2; }
  .search-dialog-hit { @apply flex items-center gap-3 rounded-xl p-3 ring-1 ring-line transition hover:ring-pitch-900; }
  .search-dialog-shortcuts { @apply mt-6 grid gap-2 border-t border-line pt-4 sm:grid-cols-2; }
  .search-dialog-shortcut { @apply flex items-center gap-2 rounded-xl bg-mist p-3 text-sm font-semibold hover:bg-line; }
}
</style>
