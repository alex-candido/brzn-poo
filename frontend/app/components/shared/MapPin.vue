<script setup lang="ts">
import { pinSvg, type PinState } from '~/utils/map/pins'

/** Pino do mapa como componente (styleguide, capas). O mapa usa o mesmo desenho via utils/map/pins. */
const props = withDefaults(defineProps<{ state?: PinState }>(), { state: 'default' })
const svg = computed(() => pinSvg(props.state))
</script>

<template>
  <span class="brzn-shared-map-pin map-pin inline-block" :data-state="state" v-html="svg" />
</template>
