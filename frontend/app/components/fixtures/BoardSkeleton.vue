<template>
  <div class="brzn-fixtures-board-skeleton">
    <FixturesCardSkeleton v-for="i in 10" :key="i" />
  </div>
</template>

<style>
.brzn-fixtures-board-skeleton { @apply grid grid-cols-1 gap-5 sm:grid-cols-2 md:grid-cols-3 lg:grid-cols-4 xl:grid-cols-5; }
</style>
