<template>
  <section class="brzn-about-why">
    <div class="why-grid container-page">
      <div>
        <h2 class="section-title">Por que existimos<SharedBrandMark /></h2>
        <div class="why-text">
          <p>Futebol, luta e corrida são melhores com mais gente gritando junto. Mas descobrir qual bar vai passar o jogo, com som, telão e lugar para sentar, ainda é um trabalho de investigação.</p>
          <p>O BRZN resolve isso: mostra os jogos, os canais e os bares perto de você que vão transmitir cada um, e dá aos bares um jeito simples de divulgar a programação.</p>
          <p>É para quem quer transformar um gol no fim em uma lembrança dividida com a torcida.</p>
        </div>
      </div>
      <BarsCover slug="por-que-existimos" name="Torcida Junta" class="why-cover" />
    </div>
  </section>
</template>

<style>
.brzn-about-why {
  @apply bg-pitch-950 text-white;

  .why-grid { @apply grid items-center gap-10 py-16 lg:grid-cols-2 lg:py-20; }
  .why-text { @apply mt-6 space-y-4 text-white/75; }
  .why-cover { @apply aspect-[4/3] rounded-2xl; }
}
</style>
