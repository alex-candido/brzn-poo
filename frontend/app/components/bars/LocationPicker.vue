<script setup lang="ts">
import { Check, ChevronDown, LocateFixed, MapPin } from '@lucide/vue'
import type { SearchOptions } from '~/types/brzn'

/** "Perto de": bairros de Fortaleza ou "usar minha localização" (geolocalização do navegador). */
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
      <button type="button" class="flex h-11 w-full items-center justify-between gap-2 rounded-full border border-line bg-white px-4 text-left text-sm transition hover:border-pitch-900">
        <span class="flex items-center gap-2 truncate"><MapPin class="h-4 w-4 text-muted-foreground" />{{ props.label }}</span>
        <ChevronDown class="h-4 w-4 text-muted-foreground" />
      </button>
    </PopoverTrigger>
    <PopoverContent align="start" class="w-72 rounded-2xl p-2">
      <button type="button" class="flex w-full items-center gap-2 rounded-xl px-3 py-2 text-left text-sm font-semibold text-pitch-700 hover:bg-mist" @click="useDevice">
        <LocateFixed class="h-4 w-4" /> Usar minha localização
      </button>
      <div class="my-1 h-px bg-line" />
      <div class="max-h-72 overflow-y-auto">
        <button
          v-for="n in neighborhoods" :key="n.slug" type="button"
          class="flex w-full items-center justify-between rounded-xl px-3 py-2 text-left text-sm hover:bg-mist"
          :class="n.selected && 'bg-mist font-semibold'"
          @click="pick(n.slug!)"
        >
          {{ n.name }} <Check v-if="n.selected" class="h-4 w-4 text-pitch-700" />
        </button>
      </div>
    </PopoverContent>
  </Popover>
</template>
