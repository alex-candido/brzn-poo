<script setup lang="ts">
defineProps<{ name?: string; short?: string }>()
</script>

<template>
  <div class="brzn-fixtures-team-row">
    <SharedCrest :short="short" />
    <span class="team-row-name card-title">{{ name }}</span>
  </div>
</template>

<style>
.brzn-fixtures-team-row {
  @apply flex items-center gap-3;
  .team-row-name { @apply truncate; }
}
</style>
