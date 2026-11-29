<script setup lang="ts">
import type { NavigationMenu } from '~/types/brzn'

/** Rodapé (como o do FANZO): logo e redes, colunas de links reais e a barra legal com os créditos. */
defineProps<{ navigation?: NavigationMenu | null }>()
const { current: region } = useRegion()
</script>

<template>
  <footer class="brzn-site-footer">
    <div class="footer-brand container-page">
      <SharedBrandLogo />
      <div class="footer-socials">
        <a v-for="social in (['instagram', 'x', 'youtube'] as const)" :key="social" href="#" :aria-label="social" class="footer-social">
          <SharedSocialIcon :name="social" class="icon" />
        </a>
      </div>
    </div>
    <div class="footer-links">
      <div class="footer-grid container-page">
        <template v-if="navigation">
          <div v-for="col in [
            { title: 'Esportes', links: navigation.sports },
            { title: 'Competições', links: navigation.competitions },
            { title: `Bairros · ${region?.name ?? ''}`, links: navigation.neighborhoods },
          ]" :key="col.title" class="footer-column">
            <h3 class="footer-column-title">{{ col.title }}</h3>
            <ul class="footer-column-list">
              <li v-for="link in col.links" :key="link.href"><NuxtLink :to="link.href" class="footer-link">{{ link.label }}</NuxtLink></li>
            </ul>
          </div>
        </template>
        <div class="footer-column">
          <h3 class="footer-column-title">BRZN</h3>
          <ul class="footer-column-list">
            <li><NuxtLink to="/about" class="footer-link">Sobre</NuxtLink></li>
            <li><NuxtLink to="/venues" class="footer-link">Bares</NuxtLink></li>
            <li><NuxtLink to="/" class="footer-link">Jogos</NuxtLink></li>
            <li><NuxtLink to="/docs/brand" class="footer-link">Marca e design</NuxtLink></li>
          </ul>
        </div>
        <div class="footer-column">
          <h3 class="footer-column-title">Para bares</h3>
          <ul class="footer-column-list">
            <li><NuxtLink to="/about#para-bares" class="footer-link">Cadastre seu bar</NuxtLink></li>
            <li><a href="http://localhost:8080/swagger-ui.html" class="footer-link">API</a></li>
          </ul>
        </div>
      </div>
    </div>
    <div class="footer-legal container-page">
      <span>BRZN POO · trabalho final de Programação Orientada a Objetos (SMD0017)</span>
      <span>Locais &copy; <SharedExternalLink href="https://www.openstreetmap.org/copyright" class="footer-legal-link">colaboradores do OpenStreetMap</SharedExternalLink>. Programação de jogos fictícia.</span>
    </div>
  </footer>
</template>

<style>
.brzn-site-footer {
  @apply bg-pitch-950 text-white/70;

  .footer-brand { @apply flex flex-col items-center gap-4 py-10 sm:flex-row sm:justify-center sm:gap-8; }
  .footer-socials { @apply flex items-center gap-2; }
  .footer-social { @apply btn-icon border-white/15 bg-transparent text-white hover:border-white; }
  .footer-links { @apply border-y border-white/10; }
  .footer-grid { @apply grid grid-cols-2 gap-y-8 py-10 sm:grid-cols-3 lg:grid-cols-5 lg:divide-x lg:divide-white/10; }
  .footer-column { @apply lg:px-6; }
  .footer-column-title { @apply eyebrow mb-4 text-white; }
  .footer-column-list { @apply space-y-2 text-sm; }
  .footer-link { @apply hover:text-white; }
  .footer-legal { @apply flex flex-col gap-2 py-5 text-xs sm:flex-row sm:justify-between; }
  .footer-legal-link { @apply underline hover:text-white; }
}
</style>
