<script setup lang="ts">
defineProps<{ title: string }>()
</script>

<template>
  <section class="panel">
    <h2 class="panel-title">{{ title }}</h2>
    <div class="mt-5"><slot /></div>
  </section>
</template>
