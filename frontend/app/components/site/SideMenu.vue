<script setup lang="ts">
import type { NavigationMenu } from '~/types/brzn'

/** Gaveta lateral (como o menu do FANZO): links principais e "Bares por esporte / competição / bairro". */
defineProps<{ navigation?: NavigationMenu | null }>()
const { current: region } = useRegion()
const open = defineModel<boolean>('open', { default: false })

const route = useRoute()
watch(() => route.fullPath, () => { open.value = false })

const mainLinks = [
  { label: 'Jogos', to: '/' },
  { label: 'Bares', to: '/venues' },
  { label: 'Sobre', to: '/about' },
]
</script>

<template>
  <Sheet v-model:open="open">
    <SheetContent side="left" class="brzn-site-side-menu">
      <SheetTitle class="sr-only">Menu</SheetTitle>
      <SheetDescription class="sr-only">Navegação do BRZN</SheetDescription>
      <div class="side-menu-head">
        <SharedBrandLogo />
      </div>
      <nav class="side-menu-nav">
        <NuxtLink v-for="link in mainLinks" :key="link.to" :to="link.to" class="side-menu-link">{{ link.label }}</NuxtLink>
        <NuxtLink to="/about#para-bares" class="btn-primary mt-4 w-full">Cadastre seu bar</NuxtLink>
        <Accordion v-if="navigation" type="multiple" class="side-menu-groups">
          <AccordionItem
            v-for="group in [
              { key: 'sports', title: 'Bares por esporte', links: navigation.sports },
              { key: 'competitions', title: 'Bares por competição', links: navigation.competitions },
              { key: 'neighborhoods', title: `Bares por bairro · ${region?.name ?? ''}`, links: navigation.neighborhoods },
            ]"
            :key="group.key" :value="group.key" class="side-menu-group"
          >
            <AccordionTrigger class="side-menu-group-title">{{ group.title }}</AccordionTrigger>
            <AccordionContent>
              <ul class="side-menu-group-list">
                <li v-for="link in group.links" :key="link.href">
                  <NuxtLink :to="link.href" class="side-menu-group-link">{{ link.label }}</NuxtLink>
                </li>
              </ul>
            </AccordionContent>
          </AccordionItem>
        </Accordion>
      </nav>
    </SheetContent>
  </Sheet>
</template>

<style>
.brzn-site-side-menu {
  @apply w-80 max-w-[88vw] gap-0 overflow-y-auto border-none bg-pitch-950 p-0 text-white;

  .side-menu-head { @apply flex h-16 items-center px-5 lg:h-20; }
  .side-menu-nav { @apply px-5 pb-8; }
  .side-menu-link { @apply display block py-2 text-3xl hover:text-volt-400; }
  .side-menu-groups { @apply mt-8 border-t border-white/10 pt-4; }
  .side-menu-group { @apply border-white/10; }
  .side-menu-group-title { @apply eyebrow py-3 text-volt-400 hover:no-underline; }
  .side-menu-group-list { @apply space-y-1 pb-2; }
  .side-menu-group-link { @apply block rounded-lg px-2 py-1.5 text-sm text-white/80 hover:bg-white/5 hover:text-white; }
}
</style>
