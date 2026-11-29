<script setup lang="ts">
// Bares por região (como o "Sports bars and pubs" do FANZO).
const { current } = useRegion()
useSeoMeta({
  title: () => `Bares para assistir jogos em ${current.value?.label ?? ''} · BRZN`,
  description: () => `Bares e pubs em ${current.value?.label ?? ''} que transmitem jogos, do mais perto ao mais longe.`,
})
</script>

<template>
  <div>
    <BarsPageHeader />
    <BarsSearch />
  </div>
</template>
