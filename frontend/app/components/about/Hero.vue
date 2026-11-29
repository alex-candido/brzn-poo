<template>
  <SharedHero class="brzn-about-hero">
    <h1 class="page-title">Sobre o BRZN<SharedBrandMark /></h1>
    <p class="about-hero-lead">O BRZN junta a torcida nos melhores bares de Fortaleza para viver o jogo junto, do apito inicial ao gol no último minuto.</p>
  </SharedHero>
</template>

<style>
/* &.brzn-shared-hero: mais específico que o estilo do SharedHero, para ajustar o respiro e a textura */
.brzn-about-hero.brzn-shared-hero {
  @apply bg-gradient-to-br from-pitch-700/60 via-pitch-900 to-pitch-950;

  .hero-texture { @apply opacity-100; }
  .hero-content { @apply py-20 lg:py-28; }
  .about-hero-lead { @apply mt-6 max-w-2xl text-xl text-white/80 sm:text-2xl; }
}
</style>
