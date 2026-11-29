<script setup lang="ts">
/** Paleta: os tokens do @theme em assets/css/main.css (fonte única; mude lá para mudar a identidade). */
const groups = [
  {
    title: 'Verde-campo · fundos escuros',
    swatches: [
      { token: 'pitch-950', hex: '#05110c', use: 'rodapé, fundo mais escuro' },
      { token: 'pitch-900', hex: '#0a1f16', use: 'cor-base: header, heroes, pílula de hora' },
      { token: 'pitch-800', hex: '#0f2e20', use: 'capas gráficas, hover escuro' },
      { token: 'pitch-700', hex: '#16402c', use: 'ícones sobre fundo claro' },
      { token: 'pitch-600', hex: '#1f5a3d', use: 'detalhes' },
    ],
  },
  {
    title: 'Verde-limão · destaque',
    swatches: [
      { token: 'volt-200', hex: '#eaff9e', use: 'fundos de destaque suaves' },
      { token: 'volt-300', hex: '#dcff6b', use: 'hover do botão primário' },
      { token: 'volt-400', hex: '#c8f53a', use: 'CTA, item ativo, hora, pino selecionado' },
      { token: 'volt-500', hex: '#aedb14', use: 'sublinhado da aba ativa, foco' },
      { token: 'volt-600', hex: '#86ad00', use: 'detalhes sobre claro' },
    ],
  },
  {
    title: 'Neutros e estados',
    swatches: [
      { token: 'ink', hex: '#121614', use: 'texto principal' },
      { token: 'muted-foreground', hex: '#6b756e', use: 'texto secundário (meta)' },
      { token: 'line', hex: '#e2e7df', use: 'bordas e divisores' },
      { token: 'mist', hex: '#f3f5f1', use: 'fundo da página e de blocos' },
      { token: 'live', hex: '#ff3b30', use: 'selo AO VIVO' },
    ],
  },
]
</script>

<template>
  <DocsSection id="cores" title="Cores" lead="Cada token vira utilitário do Tailwind (bg-pitch-900, text-volt-400, com opacidade: bg-pitch-900/80) e variável CSS (var(--color-pitch-900)). O limão é usado sobre o verde-campo ou como fundo com texto verde-campo, nunca como texto sobre branco.">
    <div class="brzn-docs-colors">
      <div v-for="group in groups" :key="group.title" class="colors-group">
        <h3 class="eyebrow">{{ group.title }}</h3>
        <div class="colors-grid">
          <div v-for="s in group.swatches" :key="s.token" class="colors-swatch">
            <div class="colors-chip" :style="{ background: s.hex }" />
            <p class="colors-token">{{ s.token }}</p>
            <p class="colors-hex">{{ s.hex }}</p>
            <p class="colors-use">{{ s.use }}</p>
          </div>
        </div>
      </div>
      <div class="colors-pairs">
        <span class="colors-pair bg-pitch-900 text-volt-400">Limão sobre verde-campo</span>
        <span class="colors-pair bg-volt-400 text-pitch-900">Verde-campo sobre limão</span>
        <span class="colors-pair bg-white text-ink ring-1 ring-line">Tinta sobre branco</span>
        <span class="colors-pair bg-mist text-muted-foreground">Meta sobre névoa</span>
      </div>
    </div>
  </DocsSection>
</template>

<style>
.brzn-docs-colors {
  @apply space-y-8;

  .colors-grid { @apply mt-3 grid grid-cols-2 gap-3 sm:grid-cols-3 lg:grid-cols-5; }
  .colors-swatch { @apply rounded-2xl bg-white p-2 ring-1 ring-line; }
  .colors-chip { @apply h-20 rounded-xl ring-1 ring-black/5; }
  .colors-token { @apply mt-2 px-1 text-sm font-bold; }
  .colors-hex { @apply px-1 font-mono text-xs text-muted-foreground uppercase; }
  .colors-use { @apply px-1 pb-1 text-xs text-muted-foreground; }
  .colors-pairs { @apply flex flex-wrap gap-3; }
  .colors-pair { @apply rounded-xl px-4 py-3 text-sm font-bold; }
}
</style>
