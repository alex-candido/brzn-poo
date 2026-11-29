<script setup lang="ts">
import type { NavigationMenu } from '~/types/brzn'

/** Gaveta lateral (como o menu do FANZO): links principais e "Bares por esporte / competição / bairro". */
defineProps<{ navigation?: NavigationMenu | null }>()
const open = defineModel<boolean>('open', { default: false })

const route = useRoute()
watch(() => route.fullPath, () => { open.value = false })
</script>

<template>
  <Sheet v-model:open="open">
    <SheetContent side="left" class="w-80 max-w-[88vw] gap-0 overflow-y-auto border-none bg-pitch-950 p-0 text-white">
      <SheetTitle class="sr-only">Menu</SheetTitle>
      <SheetDescription class="sr-only">Navegação do BRZN</SheetDescription>
      <div class="flex h-16 items-center px-5 lg:h-20">
        <SharedBrandLogo />
      </div>
      <nav class="px-5 pb-8">
        <NuxtLink to="/" class="display block py-2 text-3xl hover:text-volt-400">Jogos</NuxtLink>
        <NuxtLink to="/venues" class="display block py-2 text-3xl hover:text-volt-400">Bares</NuxtLink>
        <NuxtLink to="/about" class="display block py-2 text-3xl hover:text-volt-400">Sobre</NuxtLink>
        <NuxtLink to="/about#para-bares" class="btn-primary mt-4 w-full">Cadastre seu bar</NuxtLink>
        <Accordion v-if="navigation" type="multiple" class="mt-8 border-t border-white/10 pt-4">
          <AccordionItem
            v-for="group in [
              { key: 'sports', title: 'Bares por esporte', links: navigation.sports },
              { key: 'competitions', title: 'Bares por competição', links: navigation.competitions },
              { key: 'neighborhoods', title: 'Bares por bairro', links: navigation.neighborhoods },
            ]"
            :key="group.key" :value="group.key" class="border-white/10"
          >
            <AccordionTrigger class="eyebrow py-3 text-volt-400 hover:no-underline">{{ group.title }}</AccordionTrigger>
            <AccordionContent>
              <ul class="space-y-1 pb-2">
                <li v-for="link in group.links" :key="link.href">
                  <NuxtLink :to="link.href" class="block rounded-lg px-2 py-1.5 text-sm text-white/80 hover:bg-white/5 hover:text-white">
                    {{ link.label }}
                  </NuxtLink>
                </li>
              </ul>
            </AccordionContent>
          </AccordionItem>
        </Accordion>
      </nav>
    </SheetContent>
  </Sheet>
</template>
