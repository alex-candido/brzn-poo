/**
 * Tailwind do BRZN POO.
 *
 * Identidade "Gramado à noite": verde-campo escuro (o gramado sob os refletores) + verde-limão
 * elétrico (a luz do estádio). Guia completo em docs/frontend/03-design-system.md.
 *
 * As cores NÃO são definidas aqui: vêm das variáveis CSS --brzn-* declaradas em
 * src/main/resources/assets/stylesheets/application.tailwind.css (:root), no formato "R G B". Assim:
 *   - existe uma única fonte de verdade para as cores (CSS), usada também pelo JS do mapa;
 *   - os modificadores de opacidade continuam funcionando (ex.: bg-pitch-900/80).
 *
 * Os componentes base (container-page, section, card, btn-*, pill-*, chip...) ficam em
 * src/main/resources/assets/stylesheets/application.tailwind.css com @apply; os templates usam essas classes em vez de repetir utilitários.
 */

/** Cor a partir de uma variável CSS "R G B", com suporte a opacidade do Tailwind. */
const token = (name) => `rgb(var(--brzn-${name}) / <alpha-value>)`;

/** @type {import('tailwindcss').Config} */
module.exports = {
  // Onde o Tailwind procura classes usadas (só as encontradas entram no CSS final)
  // (caminhos relativos à raiz do projeto, de onde o Tailwind é executado)
  content: [
    './src/main/resources/templates/**/*.pug',
    './src/main/resources/assets/bundles/**/*.js',
    // classes montadas no Java (ex.: amostras de cor do /styleguide)
    './src/main/java/**/*.java',
  ],
  theme: {
    extend: {
      colors: {
        // Verde-campo: fundos escuros (header, heroes, rodapé) e texto sobre o claro
        pitch: {
          950: token('pitch-950'),
          900: token('pitch-900'), // cor-base da marca (header, botão escuro, pílula de hora)
          800: token('pitch-800'),
          700: token('pitch-700'),
          600: token('pitch-600'),
        },
        // Verde-limão elétrico: o destaque da marca (CTA, item ativo, pino selecionado)
        volt: {
          200: token('volt-200'),
          300: token('volt-300'), // hover do botão primário
          400: token('volt-400'), // cor de destaque principal
          500: token('volt-500'), // sublinhado da aba ativa, contornos
          600: token('volt-600'),
        },
        ink: token('ink'),     // texto principal sobre fundo claro
        mist: token('mist'),   // fundo da página
        line: token('line'),   // bordas e divisores
        muted: token('muted'), // texto secundário
        live: token('live'),   // "AO VIVO"
      },
      fontFamily: {
        // Títulos: condensada, extra-negrito, itálico e caixa alta (classe .display)
        display: ['"Barlow Condensed"', 'Impact', 'sans-serif'],
        // Texto corrido e interface
        sans: ['Barlow', 'system-ui', 'sans-serif'],
      },
      boxShadow: {
        card: '0 1px 2px rgb(var(--brzn-pitch-900) / 0.06), 0 4px 16px -4px rgb(var(--brzn-pitch-900) / 0.08)',
        lift: '0 8px 28px -8px rgb(var(--brzn-pitch-900) / 0.25)',
      },
      backgroundImage: {
        // Gramado listrado: textura usada no lugar de fotos que ainda não temos (.cover)
        stripes: 'repeating-linear-gradient(90deg, rgb(255 255 255 / 0.045) 0 48px, transparent 48px 96px)',
      },
    },
  },
  plugins: [],
};
