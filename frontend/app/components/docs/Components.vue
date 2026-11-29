<script setup lang="ts">
import { Accessibility, CalendarX, ChevronLeft, ChevronRight, Monitor, Navigation, PawPrint, Snowflake, SquareParking, Trees, Utensils, Volume2, Wifi } from '@lucide/vue'

const amenities = [
  { icon: Monitor, label: 'Telão' }, { icon: Volume2, label: 'Som do jogo' }, { icon: Trees, label: 'Área externa' },
  { icon: Wifi, label: 'Wi-Fi' }, { icon: Utensils, label: 'Serve comida' }, { icon: PawPrint, label: 'Pet friendly' },
  { icon: Snowflake, label: 'Ar-condicionado' }, { icon: Accessibility, label: 'Acessível' }, { icon: SquareParking, label: 'Estacionamento' },
]
const days = ['Destaques', 'Hoje', 'Amanhã', 'Ter 01/12', 'Qua 02/12']
</script>

<template>
  <DocsSection id="componentes" title="Componentes" lead="Primitivas do main.css (btn-*, pill-*, chip, date-tab, crest) e componentes compartilhados (components/shared). Tudo aqui é o código real que as páginas usam.">
    <div class="brzn-docs-components">
      <div class="components-grid">
        <DocsSpecimen caption="Botões · btn-primary, btn-dark, btn-outline, btn-sm, btn-icon">
          <button type="button" class="btn-primary">Ver bares <ChevronRight class="icon" /></button>
          <button type="button" class="btn-dark">Cadastre seu bar</button>
          <button type="button" class="btn-outline"><Navigation class="icon" /> Como chegar</button>
          <button type="button" class="btn-primary btn-sm">Pequeno</button>
          <button type="button" class="btn-icon" aria-label="Anterior"><ChevronLeft class="icon" /></button>
        </DocsSpecimen>
        <DocsSpecimen tone="dark" caption="Sobre o escuro · btn-ghost-dark">
          <button type="button" class="btn-primary">Bares perto de mim</button>
          <button type="button" class="btn-ghost-dark">Como funciona</button>
        </DocsSpecimen>
        <DocsSpecimen caption="Hora, ao vivo e tags · SharedTimePill, SharedLiveBadge, tag">
          <SharedTimePill>16:00</SharedTimePill>
          <SharedLiveBadge />
          <span class="tag">Telão</span>
          <span class="tag">Som do jogo</span>
          <span class="badge-type">Pub</span>
        </DocsSpecimen>
        <DocsSpecimen caption="Chips de filtro · chip, chip-active">
          <span class="chip">Área externa</span>
          <span class="chip chip-active">Telão</span>
          <span class="chip">Wi-Fi</span>
        </DocsSpecimen>
        <DocsSpecimen caption="Abas de data · date-tab, date-tab-active">
          <span v-for="(d, i) in days" :key="d" class="date-tab" :class="{ 'date-tab-active': i === 0 }">{{ d }}</span>
        </DocsSpecimen>
        <DocsSpecimen caption="Times · SharedCrest (monograma enquanto não há escudo)">
          <SharedCrest short="FOR" />
          <span class="display text-2xl text-volt-500">x</span>
          <SharedCrest short="CEA" />
          <SharedCrest short="FLA" large />
        </DocsSpecimen>
      </div>
      <DocsSpecimen caption="Comodidades · SharedIconBadge + ícones Lucide">
        <div class="components-amenities">
          <span v-for="a in amenities" :key="a.label" class="components-amenity"><SharedIconBadge :icon="a.icon" />{{ a.label }}</span>
        </div>
      </DocsSpecimen>
      <DocsSpecimen tone="mist" caption="Estado vazio · SharedEmptyState">
        <SharedEmptyState :icon="CalendarX" text="Nenhum jogo neste dia." class="w-full max-w-md" />
      </DocsSpecimen>
    </div>
  </DocsSection>
</template>

<style>
.brzn-docs-components {
  @apply space-y-4;

  .components-grid { @apply grid gap-4 md:grid-cols-2; }
  .components-amenities { @apply grid w-full grid-cols-2 gap-4 sm:grid-cols-3; }
  .components-amenity { @apply flex items-center gap-2.5 text-sm font-medium; }
}
</style>
