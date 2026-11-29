<script setup lang="ts">
const scale = [
  { cls: 'hero-title', sample: 'Onde assistir o jogo', use: 'banner da home, heroes' },
  { cls: 'page-title', sample: 'Fortaleza x Ceará', use: 'título de página' },
  { cls: 'section-title', sample: 'Próximos jogos', use: 'título de seção' },
  { cls: 'panel-title', sample: 'Comodidades', use: 'título de painel' },
  { cls: 'card-title', sample: 'Boteco do Mariano', use: 'título de card' },
  { cls: 'eyebrow', sample: 'Brasileirão Série A', use: 'rótulo pequeno em caixa alta' },
  { cls: 'meta', sample: '0,4 km · Meireles', use: 'texto secundário' },
]
</script>

<template>
  <DocsSection id="tipografia" title="Tipografia" lead="Duas famílias do Google Fonts: Barlow Condensed (títulos, condensada, caixa alta e itálica, como placar de estádio) e Barlow (texto e interface). Os estilos são utilitários do main.css.">
    <div class="brzn-docs-typography">
      <div class="typography-families">
        <div class="typography-family">
          <p class="eyebrow">Display · font-display</p>
          <p class="display text-6xl">Barlow Condensed</p>
          <p class="meta">ExtraBold 800 e Bold 700, itálico · títulos, abas de data, hora, escudos</p>
          <p class="display typography-glyphs">ABCDEFGHIJKLMNOPQRSTUVWXYZ 0123456789</p>
        </div>
        <div class="typography-family">
          <p class="eyebrow">Texto · font-sans</p>
          <p class="text-5xl font-semibold">Barlow</p>
          <p class="meta">400, 500, 600 e 700 · textos, botões, formulários</p>
          <p class="typography-glyphs">Aa Bb Cc Dd Ee Ff Gg Hh Ii Jj · 0123456789 · ção ê ü</p>
        </div>
      </div>
      <div class="typography-scale">
        <div v-for="t in scale" :key="t.cls" class="typography-row">
          <code class="typography-class">.{{ t.cls }}</code>
          <p :class="t.cls" class="typography-sample">{{ t.sample }}</p>
          <span class="typography-use">{{ t.use }}</span>
        </div>
      </div>
    </div>
  </DocsSection>
</template>

<style>
.brzn-docs-typography {
  @apply space-y-6;

  .typography-families { @apply grid gap-4 md:grid-cols-2; }
  .typography-family { @apply space-y-2 rounded-2xl bg-white p-6 ring-1 ring-line; }
  .typography-glyphs { @apply pt-2 text-lg break-words text-ink/70; }
  .typography-scale { @apply divide-y divide-line rounded-2xl bg-white px-6 ring-1 ring-line; }
  .typography-row { @apply grid items-baseline gap-2 py-5 md:grid-cols-[10rem_1fr_14rem]; }
  .typography-class { @apply font-mono text-xs text-pitch-700; }
  .typography-sample { @apply text-ink; }
  .typography-use { @apply meta text-xs md:text-right; }
}
</style>
