<script setup lang="ts">
/** Link para fora do site: abre em outra aba, sem passar o contexto da página. */
defineProps<{ href?: string }>()
</script>

<template>
  <a class="brzn-shared-external-link" :href="href" target="_blank" rel="noopener noreferrer"><slot /></a>
</template>
