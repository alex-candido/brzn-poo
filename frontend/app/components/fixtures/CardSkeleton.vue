<template>
  <div class="brzn-fixtures-card-skeleton">
    <div class="card-skeleton-bar" />
    <div class="card-skeleton-when"><div class="card-skeleton-line w-12" /><div class="card-skeleton-pill" /></div>
    <div class="card-skeleton-teams">
      <div class="card-skeleton-team"><div class="card-skeleton-crest" /><div class="card-skeleton-line w-24" /></div>
      <div class="card-skeleton-team"><div class="card-skeleton-crest" /><div class="card-skeleton-line w-20" /></div>
    </div>
    <div class="card-skeleton-cta"><div class="card-skeleton-button" /></div>
    <div class="card-skeleton-bar" />
  </div>
</template>

<style>
.brzn-fixtures-card-skeleton {
  @apply flex animate-pulse flex-col overflow-hidden rounded-lg bg-white ring-1 ring-line;

  .card-skeleton-bar { @apply h-8 bg-mist; }
  .card-skeleton-when { @apply flex justify-between px-3 py-2; }
  .card-skeleton-line { @apply h-4 rounded bg-mist; }
  .card-skeleton-pill { @apply h-6 w-14 rounded-full bg-mist; }
  .card-skeleton-teams { @apply space-y-4 px-3 py-6; }
  .card-skeleton-team { @apply flex items-center gap-3; }
  .card-skeleton-crest { @apply h-9 w-9 rounded-full bg-mist; }
  .card-skeleton-cta { @apply px-3 pb-3; }
  .card-skeleton-button { @apply ml-auto h-8 w-24 rounded-full bg-mist; }
}
</style>
