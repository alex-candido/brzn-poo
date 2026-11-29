<template>
  <!-- Título da busca na página do jogo -->
  <section class="brzn-fixtures-bars-header">
    <div class="bars-header-inner container-page">
      <h2 class="section-title">Bares que vão passar este jogo<SharedBrandMark /></h2>
      <p class="bars-header-lead">Busque pela sua região e filtre por telão, som do jogo, área externa e mais.</p>
    </div>
  </section>
</template>

<style>
.brzn-fixtures-bars-header {
  @apply bg-white;

  .bars-header-inner { @apply pt-8 pb-2; }
  .bars-header-lead { @apply mt-2 text-muted-foreground sm:text-lg; }
}
</style>
