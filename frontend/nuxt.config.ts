import { fileURLToPath } from 'node:url'
import tailwindcss from '@tailwindcss/vite'
import type { Plugin } from 'vite'

// URL interna da API (serviço "api" do docker-compose). O navegador fala só com o Nuxt, que repassa
// /api/** para o backend: front e API no mesmo domínio, sem CORS (como no BRZN, SAD §6).
const apiUrl = process.env.BRZN_API_URL ?? 'http://api:8080'

// O Tailwind 4 compila cada <style> de componente isolado: sem o tema, o @apply dos nossos tokens e
// utilitários (panel, meta, pitch-900...) falha. Este plugin injeta o @reference do main.css em todo
// <style> que usa @apply, então o componente escreve só o CSS (como no gandalf, com Tailwind 3).
const mainCss = fileURLToPath(new URL('./app/assets/css/main.css', import.meta.url))
const tailwindReference: Plugin = {
  name: 'brzn:tailwind-reference',
  enforce: 'pre',
  transform(code, id) {
    if (!/\.vue\?.*type=style/.test(id) || !code.includes('@apply') || code.includes('@reference')) return
    return { code: `@reference "${mainCss}";\n${code}`, map: null }
  },
}

export default defineNuxtConfig({
  compatibilityDate: '2026-11-01',
  devtools: { enabled: false },
  modules: ['shadcn-nuxt'],
  css: ['~/assets/css/main.css'],
  // composables da API ficam em composables/api/ (convenção do BRZN): auto-import também nessa pasta
  imports: { dirs: ['composables/api'] },
  vite: {
    plugins: [tailwindReference, tailwindcss()],
    // o MapLibre 6 carrega o próprio worker (maplibre-gl-worker.mjs) ao lado do módulo:
    // o pré-empacotamento do Vite separa os dois e o worker não carrega
    optimizeDeps: { exclude: ['maplibre-gl'] },
  },
  shadcn: { prefix: '', componentDir: './app/components/ui' },
  routeRules: {
    '/api/**': { proxy: `${apiUrl}/api/**` },
  },
  app: {
    head: {
      htmlAttrs: { lang: 'pt-BR' },
      title: 'BRZN · Onde assistir o jogo em Fortaleza',
      meta: [
        { name: 'viewport', content: 'width=device-width, initial-scale=1' },
        { name: 'description', content: 'Descubra os bares de Fortaleza que vão transmitir o jogo do seu time.' },
        { name: 'theme-color', content: '#0a1f16' },
      ],
      link: [
        { rel: 'icon', type: 'image/svg+xml', href: '/favicon.svg' },
        { rel: 'preconnect', href: 'https://fonts.googleapis.com' },
        { rel: 'preconnect', href: 'https://fonts.gstatic.com', crossorigin: '' },
        {
          rel: 'stylesheet',
          href: 'https://fonts.googleapis.com/css2?family=Barlow+Condensed:ital,wght@0,600;0,700;0,800;1,600;1,700;1,800&family=Barlow:wght@400;500;600;700&display=swap',
        },
      ],
    },
  },
})
