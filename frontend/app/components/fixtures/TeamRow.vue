<script setup lang="ts">
defineProps<{ name?: string; short?: string }>()
</script>

<template>
  <div class="flex items-center gap-3">
    <SharedCrest :short="short" />
    <span class="card-title truncate">{{ name }}</span>
  </div>
</template>
