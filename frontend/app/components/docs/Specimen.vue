<script setup lang="ts">
/** Moldura de uma amostra (logo, componente, pino), com a legenda embaixo e o fundo escolhido. */
withDefaults(defineProps<{ caption?: string; tone?: 'light' | 'dark' | 'mist' | 'volt' }>(), { tone: 'light' })
</script>

<template>
  <figure class="brzn-docs-specimen" :class="`is-${tone}`">
    <div class="specimen-stage"><slot /></div>
    <figcaption v-if="caption" class="specimen-caption">{{ caption }}</figcaption>
  </figure>
</template>

<style>
.brzn-docs-specimen {
  @apply overflow-hidden rounded-2xl ring-1 ring-line;

  .specimen-stage { @apply flex min-h-36 flex-wrap items-center justify-center gap-6 p-8; }
  .specimen-caption { @apply border-t border-line bg-white px-4 py-3 text-xs font-semibold text-muted-foreground; }

  &.is-light .specimen-stage { @apply bg-white; }
  &.is-mist .specimen-stage { @apply bg-mist; }
  &.is-dark .specimen-stage { @apply bg-pitch-900 text-white; }
  &.is-volt .specimen-stage { @apply bg-volt-400 text-pitch-900; }
}
</style>
