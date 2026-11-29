<script setup lang="ts">
/** Escudo do time: imagem quando houver (futuro); por enquanto, o monograma da sigla. */
withDefaults(defineProps<{ short?: string; imageUrl?: string; large?: boolean }>(), { large: false })
</script>

<template>
  <img v-if="imageUrl" :src="imageUrl" :alt="short" :class="large ? 'h-16 w-16' : 'h-9 w-9'" class="brzn-shared-crest object-contain">
  <span v-else class="brzn-shared-crest" :class="large ? 'crest-lg' : 'crest'">{{ short }}</span>
</template>
