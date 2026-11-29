<script setup lang="ts">
import type { SearchOptions, VenueSearchQuery } from '~/types/brzn'

/** Barra de filtros fixa (como a do FANZO): localização, tipo e chips de comodidade. */
const props = defineProps<{ filters: VenueSearchQuery; options?: SearchOptions | null; locationLabel: string }>()
const emit = defineEmits<{ update: [patch: Partial<VenueSearchQuery>] }>()

function toggleAmenity(slug: string) {
  const current = new Set(props.filters.amenities ?? [])
  current.has(slug) ? current.delete(slug) : current.add(slug)
  emit('update', { amenities: [...current] })
}
</script>

<template>
  <div class="sticky top-16 z-30 border-b border-line bg-white/95 backdrop-blur lg:top-20">
    <div class="container-page flex flex-col gap-3 py-3 lg:flex-row lg:items-center">
      <div class="flex gap-2 lg:w-[26rem] lg:shrink-0">
        <div class="flex-1">
          <VenuesLocationPicker
            :neighborhoods="options?.neighborhoods" :label="locationLabel"
            @neighborhood="slug => emit('update', { neighborhood: slug, lat: undefined, lng: undefined })"
            @device="(lat, lng) => emit('update', { lat, lng, neighborhood: undefined })"
          />
        </div>
        <select
          :value="filters.type ?? ''" class="h-11 w-40 shrink-0 cursor-pointer rounded-full border border-line bg-white px-4 text-sm outline-none hover:border-pitch-900"
          @change="emit('update', { type: ($event.target as HTMLSelectElement).value })"
        >
          <option value="">Todos os tipos</option>
          <option v-for="t in options?.types" :key="t.value" :value="t.value">{{ t.label }}</option>
        </select>
      </div>
      <div class="hidden h-8 w-px bg-line lg:block" />
      <div class="fade-x no-scrollbar flex min-w-0 flex-1 gap-2 overflow-x-auto pr-8 pb-1 lg:pb-0">
        <button
          v-for="option in options?.amenities" :key="option.slug" type="button"
          :class="['chip', filters.amenities?.includes(option.slug!) && 'chip-active']"
          @click="toggleAmenity(option.slug!)"
        >
          {{ option.name }}
        </button>
      </div>
    </div>
  </div>
</template>
