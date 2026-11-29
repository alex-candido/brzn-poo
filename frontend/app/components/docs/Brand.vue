<script setup lang="ts">
const rules = [
  { ok: true, text: 'Símbolo em uma cor só: limão sobre o escuro, verde-campo sobre o claro.' },
  { ok: true, text: 'Respiro mínimo em volta do logo: a altura do "B" do wordmark.' },
  { ok: true, text: 'Selo (as duas barras) só ao lado de títulos display grandes.' },
  { ok: false, text: 'Não aplicar degradê, sombra ou contorno no símbolo.' },
  { ok: false, text: 'Não usar o limão como texto sobre fundo branco (contraste baixo).' },
  { ok: false, text: 'Não girar, esticar nem redesenhar os anéis do símbolo.' },
]
</script>

<template>
  <DocsSection id="logo" title="Logomarca" lead="O símbolo &quot;Arquibancada&quot; é o estádio visto de cima: dois anéis de arquibancada em volta do gramado, inclinados para dar movimento. O wordmark é BRZN em Barlow Condensed ExtraBold Itálico.">
    <div class="brzn-docs-brand">
      <div class="brand-grid">
        <DocsSpecimen tone="dark" caption="Logo horizontal · sobre escuro (tone=&quot;light&quot;)"><SharedBrandLogo /></DocsSpecimen>
        <DocsSpecimen tone="mist" caption="Logo horizontal · sobre claro (tone=&quot;dark&quot;)"><SharedBrandLogo tone="dark" /></DocsSpecimen>
        <DocsSpecimen tone="volt" caption="Símbolo sobre o limão"><SharedBrandSymbol class="h-16 w-16" /></DocsSpecimen>
      </div>
      <div class="brand-grid">
        <DocsSpecimen tone="light" caption="Ícone do app e favicon (public/favicon.svg)">
          <img src="/favicon.svg" alt="Ícone do BRZN" class="h-16 w-16">
          <img src="/favicon.svg" alt="" class="h-10 w-10">
          <img src="/favicon.svg" alt="" class="h-6 w-6">
        </DocsSpecimen>
        <DocsSpecimen tone="dark" caption="Símbolo em tamanhos (currentColor)">
          <SharedBrandSymbol class="h-16 w-16 text-volt-400" />
          <SharedBrandSymbol class="h-10 w-10 text-volt-400" />
          <SharedBrandSymbol class="h-6 w-6 text-volt-400" />
        </DocsSpecimen>
        <DocsSpecimen tone="light" caption="Selo da marca ao lado de títulos display">
          <span class="section-title text-ink">Próximos jogos<SharedBrandMark /></span>
        </DocsSpecimen>
      </div>
      <ul class="brand-rules">
        <li v-for="rule in rules" :key="rule.text" class="brand-rule" :class="rule.ok ? 'is-do' : 'is-dont'">
          <span class="brand-rule-badge">{{ rule.ok ? 'Faça' : 'Evite' }}</span>{{ rule.text }}
        </li>
      </ul>
    </div>
  </DocsSection>
</template>

<style>
.brzn-docs-brand {
  @apply space-y-4;

  .brand-grid { @apply grid gap-4 md:grid-cols-3; }
  .brand-rules { @apply grid gap-2 pt-4 sm:grid-cols-2; }
  .brand-rule { @apply flex items-start gap-3 rounded-xl bg-white p-3 text-sm ring-1 ring-line; }
  .brand-rule-badge { @apply pill shrink-0; }
  .brand-rule.is-do .brand-rule-badge { @apply bg-volt-400 text-pitch-900; }
  .brand-rule.is-dont .brand-rule-badge { @apply bg-live text-white; }
}
</style>
