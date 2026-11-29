<script setup lang="ts">
const files = [
  { path: 'app/assets/css/main.css', what: 'tokens (@theme), nomes do shadcn e primitivas (@utility)' },
  { path: 'app/components/<pasta>/', what: 'componentes por domínio: shared, site, home, fixtures, bars, bar, about, docs' },
  { path: 'app/utils/map/', what: 'pinos (pins.ts) e estilos de mapa (styles.ts)' },
  { path: 'public/favicon.svg', what: 'ícone do app' },
  { path: 'docs/frontend/', what: 'mapeamento do FANZO, hierarquia, design system e organização dos componentes' },
]
</script>

<template>
  <DocsSection id="convencoes" title="Convenções" lead="Como os componentes são escritos, para achar qualquer peça no inspetor do navegador e reaproveitar em vez de copiar.">
    <div class="brzn-docs-conventions">
      <div class="conventions-grid">
        <div class="conventions-card">
          <p class="eyebrow">Rótulo na raiz</p>
          <p class="conventions-code">brzn-&lt;pasta&gt;-&lt;arquivo&gt;</p>
          <p class="meta text-sm">bar/SideCard.vue → <code>brzn-bar-side-card</code>. O nome da classe diz qual arquivo abrir.</p>
        </div>
        <div class="conventions-card">
          <p class="eyebrow">Elementos e estados</p>
          <p class="conventions-code">.side-card-head · .is-selected</p>
          <p class="meta text-sm">Elementos com nome composto; estados com <code>is-*</code>. Nunca o nome de um utilitário.</p>
        </div>
        <div class="conventions-card">
          <p class="eyebrow">Estilo no componente</p>
          <p class="conventions-code">&lt;style&gt; + @apply</p>
          <p class="meta text-sm">Aninhado sob o rótulo. O tema entra sozinho (plugin no nuxt.config); no template, só ajuste pontual.</p>
        </div>
      </div>
      <dl class="conventions-files">
        <div v-for="f in files" :key="f.path" class="conventions-file">
          <dt><code>{{ f.path }}</code></dt>
          <dd class="meta text-sm">{{ f.what }}</dd>
        </div>
      </dl>
    </div>
  </DocsSection>
</template>

<style>
.brzn-docs-conventions {
  @apply space-y-4;

  .conventions-grid { @apply grid gap-4 md:grid-cols-3; }
  .conventions-card { @apply space-y-2 rounded-2xl bg-white p-5 ring-1 ring-line; }
  .conventions-code { @apply font-mono text-sm font-semibold text-pitch-700; }
  .conventions-files { @apply divide-y divide-line rounded-2xl bg-white px-5 ring-1 ring-line; }
  .conventions-file { @apply grid gap-1 py-3 md:grid-cols-[18rem_1fr]; }
  code { @apply rounded bg-mist px-1.5 py-0.5 font-mono text-xs text-ink; }
}
</style>
