<script setup lang="ts">
// Banner do README, sem layout: abra /docs/banner e capture 1280×640 (docs/media/banner.png).
definePageMeta({ layout: false })
useSeoMeta({ title: 'Banner · BRZN', robots: 'noindex' })
</script>

<template>
  <DocsBanner />
</template>
