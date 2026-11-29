<script setup lang="ts">
/** Banner do README (1280×640): a marca, a promessa e um recorte do produto (jogo + pinos no mapa). */
</script>

<template>
  <div class="brzn-docs-banner">
    <div class="banner-texture" />
    <SharedBrandSymbol class="banner-watermark" />
    <div class="banner-copy">
      <SharedBrandLogo class="banner-logo" />
      <h1 class="banner-title">Onde assistir<br>o jogo<SharedBrandMark /></h1>
      <p class="banner-lead">Os jogos da semana e os bares de Fortaleza e região que vão transmitir cada um, no mapa.</p>
      <p class="banner-meta">Spring Boot · PostGIS · Nuxt · MapLibre</p>
    </div>
    <div class="banner-product">
      <div class="banner-pins">
        <SharedMapPin class="banner-pin is-a" />
        <SharedMapPin state="hover" class="banner-pin is-b" />
        <SharedMapPin state="selected" class="banner-pin is-c" />
        <SharedMapPin class="banner-pin is-d" />
      </div>
      <div class="banner-card">
        <div class="banner-card-head">
          <span class="eyebrow">Brasileirão Série A</span>
          <span class="pill-time">16:00</span>
        </div>
        <div class="banner-card-team"><SharedCrest short="FOR" /> Fortaleza</div>
        <div class="banner-card-team"><SharedCrest short="CEA" /> Ceará</div>
        <span class="btn-primary btn-sm banner-card-cta">Ver bares</span>
      </div>
    </div>
  </div>
</template>

<style>
.brzn-docs-banner {
  @apply relative flex h-[640px] w-[1280px] items-center overflow-hidden bg-pitch-900 px-20 text-white;

  .banner-texture { @apply cover pointer-events-none absolute inset-0 bg-transparent opacity-60; }
  .banner-watermark { @apply pointer-events-none absolute -right-40 -bottom-56 h-[44rem] w-[44rem] text-white/5; }
  .banner-copy { @apply relative z-10 w-[640px]; }
  .banner-logo { @apply scale-125 origin-left; }
  .banner-title { @apply hero-title mt-10 text-[7rem]; }
  .banner-lead { @apply mt-6 max-w-lg text-xl text-white/75; }
  .banner-meta { @apply eyebrow mt-8 text-volt-400; }
  .banner-product { @apply relative z-10 ml-auto h-[460px] w-[440px] rounded-3xl bg-mist/95 shadow-lift; }
  .banner-pins { @apply absolute inset-0; }
  .banner-pin { @apply absolute h-12 w-10; }
  .banner-pin.is-a { @apply top-10 left-12; }
  .banner-pin.is-b { @apply top-24 right-16; }
  .banner-pin.is-c { @apply top-40 left-40 scale-125; }
  .banner-pin.is-d { @apply top-16 left-56; }
  .banner-card { @apply absolute inset-x-6 bottom-6 space-y-3 rounded-2xl bg-white p-5 text-ink shadow-card; }
  .banner-card-head { @apply flex items-center justify-between; }
  .banner-card-team { @apply flex items-center gap-3 text-lg font-bold; }
  .banner-card-cta { @apply w-full; }
}
</style>
