<script setup lang="ts">
import { Check, ChevronDown, LocateFixed, MapPin } from '@lucide/vue'
import type { SearchOptions } from '~/types/brzn'

/** "Perto de": bairros da região ativa ou "usar minha localização" (geolocalização do navegador). */
const props = defineProps<{ neighborhoods?: SearchOptions['neighborhoods']; label: string }>()
const emit = defineEmits<{ neighborhood: [slug: string]; device: [lat: number, lng: number] }>()
const open = ref(false)

function useDevice() {
  navigator.geolocation?.getCurrentPosition((pos) => {
    emit('device', Number(pos.coords.latitude.toFixed(6)), Number(pos.coords.longitude.toFixed(6)))
    open.value = false
  })
}
function pick(slug: string) {
  emit('neighborhood', slug)
  open.value = false
}
</script>

<template>
  <Popover v-model:open="open">
    <PopoverTrigger as-child>
      <button type="button" class="brzn-bars-location-picker">
        <span class="location-picker-label"><MapPin class="icon text-muted-foreground" />{{ props.label }}</span>
        <ChevronDown class="icon text-muted-foreground" />
      </button>
    </PopoverTrigger>
    <PopoverContent align="start" class="brzn-bars-location-picker-menu">
      <button type="button" class="location-picker-device" @click="useDevice">
        <LocateFixed class="icon" /> Usar minha localização
      </button>
      <div class="location-picker-divider" />
      <div class="location-picker-list">
        <button
          v-for="n in neighborhoods" :key="n.slug" type="button"
          class="location-picker-option" :class="{ 'is-selected': n.selected }"
          @click="pick(n.slug!)"
        >
          {{ n.name }} <Check v-if="n.selected" class="icon text-pitch-700" />
        </button>
      </div>
    </PopoverContent>
  </Popover>
</template>

<style>
.brzn-bars-location-picker {
  @apply flex h-11 w-full items-center justify-between gap-2 rounded-full border border-line bg-white px-4 text-left text-sm transition hover:border-pitch-900;

  .location-picker-label { @apply flex items-center gap-2 truncate; }
}

/* o menu é renderizado fora (portal do Popover), por isso tem rótulo próprio */
.brzn-bars-location-picker-menu {
  @apply w-72 rounded-2xl p-2;

  .location-picker-device { @apply flex w-full items-center gap-2 rounded-xl px-3 py-2 text-left text-sm font-semibold text-pitch-700 hover:bg-mist; }
  .location-picker-divider { @apply my-1 h-px bg-line; }
  .location-picker-list { @apply max-h-72 overflow-y-auto; }
  .location-picker-option {
    @apply flex w-full items-center justify-between rounded-xl px-3 py-2 text-left text-sm hover:bg-mist;
    &.is-selected { @apply bg-mist font-semibold; }
  }
}
</style>
