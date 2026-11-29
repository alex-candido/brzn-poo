<script setup lang="ts">
/**
 * Capa do bar enquanto não há fotos: gráfica, mas diferente para cada bar. O padrão de fundo e o
 * tom vêm do slug (sempre o mesmo para o mesmo bar), com as iniciais e o tipo em destaque.
 * Quando houver foto (imageUrl), ela entra no lugar.
 */
const props = defineProps<{ slug?: string; name?: string; typeLabel?: string; imageUrl?: string }>()

const PATTERNS = [
  'repeating-linear-gradient(90deg, rgb(255 255 255 / .05) 0 40px, transparent 40px 80px)',
  'repeating-linear-gradient(135deg, rgb(255 255 255 / .06) 0 14px, transparent 14px 28px)',
  'radial-gradient(rgb(200 245 58 / .18) 1.5px, transparent 1.5px) 0 0 / 18px 18px',
  'linear-gradient(rgb(255 255 255 / .07) 1px, transparent 1px) 0 0 / 100% 28px',
]
const TONES = ['from-pitch-900 to-pitch-700', 'from-pitch-950 to-pitch-800', 'from-pitch-800 to-pitch-600', 'from-pitch-950 to-pitch-700']

const hash = computed(() => [...(props.slug ?? '')].reduce((h, c) => (h * 31 + c.charCodeAt(0)) >>> 0, 7))
const pattern = computed(() => PATTERNS[hash.value % PATTERNS.length])
const tone = computed(() => TONES[(hash.value >>> 3) % TONES.length])
const initials = computed(() => (props.name ?? '').split(/\s+/).filter(w => w.length > 2 || /^\d/.test(w)).slice(0, 2).map(w => w[0]).join('').toUpperCase())
</script>

<template>
  <div class="relative overflow-hidden">
    <img v-if="imageUrl" :src="imageUrl" :alt="name" class="h-full w-full object-cover">
    <div v-else class="h-full w-full bg-gradient-to-br" :class="tone">
      <div class="absolute inset-0" :style="{ background: pattern }" />
      <SharedBrandSymbol class="absolute -right-6 -bottom-8 h-40 w-40 text-white/[0.07]" />
      <span class="display absolute bottom-3 left-4 text-6xl text-volt-400/90">{{ initials }}</span>
    </div>
    <span v-if="typeLabel" class="badge-type absolute top-3 right-3">{{ typeLabel }}</span>
  </div>
</template>
