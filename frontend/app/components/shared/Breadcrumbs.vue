<script setup lang="ts">
import { ChevronRight } from '@lucide/vue'

/** Trilha em pílulas ("BRZN › BARES › BAIRRO › BAR"). O último item é a página atual (sem link). */
withDefaults(defineProps<{ items: { label: string; to?: string }[]; tone?: 'light' | 'dark' }>(), { tone: 'light' })
</script>

<template>
  <nav class="brzn-shared-breadcrumbs" :class="`is-${tone}`" aria-label="Você está em">
    <template v-for="(item, i) in items" :key="i">
      <NuxtLink v-if="item.to && i < items.length - 1" :to="item.to" class="breadcrumbs-item">{{ item.label }}</NuxtLink>
      <span v-else class="breadcrumbs-item is-current" aria-current="page">{{ item.label }}</span>
      <ChevronRight v-if="i < items.length - 1" class="breadcrumbs-separator" />
    </template>
  </nav>
</template>

<style>
.brzn-shared-breadcrumbs {
  @apply flex flex-wrap items-center gap-1.5 text-[11px] font-semibold tracking-wider uppercase;

  .breadcrumbs-item { @apply rounded-full px-2.5 py-1 transition; }
  .breadcrumbs-separator { @apply h-3 w-3 opacity-50; }

  &.is-light {
    @apply text-muted-foreground;
    .breadcrumbs-item { @apply bg-mist hover:text-ink; }
    .breadcrumbs-item.is-current { @apply text-ink; }
  }
  &.is-dark {
    @apply justify-center text-white/80;
    .breadcrumbs-item { @apply bg-white/10 hover:text-volt-400; }
    .breadcrumbs-item.is-current { @apply text-white hover:text-white; }
  }
}
</style>
