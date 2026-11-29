<script setup lang="ts">
import { Check, ChevronDown, LocateFixed, MapPin } from '@lucide/vue'

/**
 * A região que o site está mostrando, sempre visível no header ("Fortaleza e região"). Trocar a
 * região muda busca, mapa, bairros, rodapé e textos. "Usar minha localização" busca a partir do
 * aparelho, dentro da região.
 */
const { regions, current, select } = useRegion()
const open = ref(false)
const router = useRouter()

function pick(slug: string) {
  open.value = false
  if (slug !== current.value?.slug) select(slug)
}

function useDevice() {
  navigator.geolocation?.getCurrentPosition((pos) => {
    open.value = false
    router.push({
      path: '/venues',
      query: { region: current.value?.slug, lat: pos.coords.latitude.toFixed(6), lng: pos.coords.longitude.toFixed(6) },
    })
  })
}
</script>

<template>
  <Popover v-model:open="open">
    <PopoverTrigger as-child>
      <button type="button" class="brzn-site-region-picker" :aria-label="`Região: ${current?.label}. Trocar região`">
        <MapPin class="icon region-picker-pin" />
        <span class="region-picker-label">{{ current?.label }}</span>
        <ChevronDown class="icon-sm region-picker-chevron" />
      </button>
    </PopoverTrigger>
    <PopoverContent align="start" class="brzn-site-region-picker-menu">
      <p class="region-picker-title">Você está vendo bares em</p>
      <button
        v-for="region in regions" :key="region.slug" type="button"
        class="region-picker-option" :class="{ 'is-selected': region.slug === current?.slug }"
        @click="pick(region.slug!)"
      >
        <span>
          <span class="region-picker-name">{{ region.label }}</span>
          <span class="region-picker-count">{{ region.state }} · {{ region.venueCount }} bares</span>
        </span>
        <Check v-if="region.slug === current?.slug" class="icon text-pitch-700" />
      </button>
      <div class="region-picker-divider" />
      <button type="button" class="region-picker-device" @click="useDevice">
        <LocateFixed class="icon" /> Usar minha localização
      </button>
      <p class="region-picker-soon">Mais cidades em breve.</p>
    </PopoverContent>
  </Popover>
</template>

<style>
.brzn-site-region-picker {
  @apply flex h-9 max-w-[11rem] shrink-0 cursor-pointer items-center gap-1.5 rounded-full px-3 text-sm font-semibold text-white ring-1 ring-white/15 transition hover:ring-white/40 sm:max-w-none;

  .region-picker-pin { @apply text-volt-400; }
  .region-picker-label { @apply truncate; }
  .region-picker-chevron { @apply text-white/60; }
}

/* o menu é renderizado fora (portal do Popover), por isso tem rótulo próprio */
.brzn-site-region-picker-menu {
  @apply w-72 rounded-2xl p-2;

  .region-picker-title { @apply eyebrow px-3 pt-2 pb-1; }
  .region-picker-option {
    @apply flex w-full items-center justify-between gap-3 rounded-xl px-3 py-2 text-left hover:bg-mist;
    &.is-selected { @apply bg-mist; }
  }
  .region-picker-name { @apply block text-sm font-semibold text-ink; }
  .region-picker-count { @apply meta block text-xs; }
  .region-picker-divider { @apply my-1 h-px bg-line; }
  .region-picker-device { @apply flex w-full items-center gap-2 rounded-xl px-3 py-2 text-left text-sm font-semibold text-pitch-700 hover:bg-mist; }
  .region-picker-soon { @apply meta px-3 pt-1 pb-2 text-xs; }
}
</style>
