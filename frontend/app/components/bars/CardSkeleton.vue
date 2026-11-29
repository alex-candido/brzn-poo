<template>
  <div class="brzn-bars-card-skeleton">
    <div class="card-skeleton-media" />
    <div class="card-skeleton-body">
      <div class="card-skeleton-line w-40" />
      <div class="card-skeleton-line h-3 w-24" />
      <div class="card-skeleton-block" />
    </div>
  </div>
</template>

<style>
.brzn-bars-card-skeleton {
  @apply card animate-pulse;

  .card-skeleton-media { @apply h-44 bg-mist; }
  .card-skeleton-body { @apply space-y-3 p-4; }
  .card-skeleton-line { @apply h-4 rounded bg-mist; }
  .card-skeleton-block { @apply h-20 rounded-xl bg-mist; }
}
</style>
