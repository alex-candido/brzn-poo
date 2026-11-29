<script setup lang="ts">
/** Ação compacta: ícone com o rótulo embaixo (Compartilhar, Rotas). Vira link quando recebe href. */
defineProps<{ icon: unknown; label: string; href?: string }>()
defineEmits<{ click: [] }>()
</script>

<template>
  <SharedExternalLink v-if="href" :href="href" class="brzn-shared-icon-action"><component :is="icon" class="icon-md" />{{ label }}</SharedExternalLink>
  <button v-else type="button" class="brzn-shared-icon-action" @click="$emit('click')"><component :is="icon" class="icon-md" />{{ label }}</button>
</template>

<style>
.brzn-shared-icon-action { @apply flex cursor-pointer flex-col items-center gap-1 text-[11px] font-semibold text-muted-foreground transition hover:text-ink; }
</style>
