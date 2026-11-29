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
  <section class="relative overflow-hidden bg-volt-400 text-pitch-900">
    <SharedBrandSymbol class="pointer-events-none absolute -right-16 -bottom-24 h-[26rem] w-[26rem] text-pitch-900/10" />
    <div class="container-page relative py-16">
      <h2 class="section-title">Dados e parceiros</h2>
      <div class="mt-8 grid gap-4 sm:grid-cols-2 lg:grid-cols-4">
        <a v-for="c in credits" :key="c.name" :href="c.href" target="_blank" rel="noopener" class="flex h-24 flex-col justify-center rounded-2xl bg-white px-5 shadow-card transition hover:-translate-y-0.5">
          <span class="card-title">{{ c.name }}</span>
          <span class="text-xs text-muted-foreground">{{ c.role }}</span>
        </a>
      </div>
    </div>
  </section>
</template>
