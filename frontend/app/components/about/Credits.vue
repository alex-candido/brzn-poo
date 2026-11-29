<script setup lang="ts">
const credits = [
  { name: 'OpenStreetMap', role: 'Bares e endereços (ODbL)', href: 'https://www.openstreetmap.org/copyright' },
  { name: 'OpenFreeMap', role: 'Mapa base', href: 'https://openfreemap.org' },
  { name: 'MapLibre', role: 'Mapa interativo', href: 'https://maplibre.org' },
  { name: 'UFC · SMD0017', role: 'Programação Orientada a Objetos', href: 'https://www.ufc.br' },
]
</script>

<template>
  <!-- "Dados e parceiros": no lugar dos parceiros comerciais (que ainda não existem), os créditos de dados -->
  <section class="brzn-about-credits">
    <SharedBrandSymbol class="credits-symbol" />
    <div class="credits-content container-page">
      <h2 class="section-title">Dados e parceiros</h2>
      <div class="credits-grid">
        <SharedExternalLink v-for="c in credits" :key="c.name" :href="c.href" class="credits-item">
          <span class="card-title">{{ c.name }}</span>
          <span class="meta text-xs">{{ c.role }}</span>
        </SharedExternalLink>
      </div>
    </div>
  </section>
</template>

<style>
.brzn-about-credits {
  @apply relative overflow-hidden bg-volt-400 text-pitch-900;

  .credits-symbol { @apply pointer-events-none absolute -right-16 -bottom-24 h-[26rem] w-[26rem] text-pitch-900/10; }
  .credits-content { @apply relative py-16; }
  .credits-grid { @apply mt-8 grid gap-4 sm:grid-cols-2 lg:grid-cols-4; }
  .credits-item { @apply flex h-24 flex-col justify-center rounded-2xl bg-white px-5 shadow-card transition hover:-translate-y-0.5; }
}
</style>
