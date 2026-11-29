import type { Ref } from 'vue'
import { useEventListener, useResizeObserver } from '@vueuse/core'

/**
 * Trilho com rolagem horizontal (chips de filtro, abas de data, carrosséis) usável sem touch:
 *  - canPrev/canNext dizem se há conteúdo escondido de cada lado (para mostrar setas e o esmaecido);
 *  - scroll(±1) anda ~80% da largura visível;
 *  - arrastar com o mouse rola o trilho (e não dispara o clique no chip ao soltar);
 *  - a roda vertical do mouse rola na horizontal enquanto o trilho ainda tem para onde ir.
 */
export function useScrollRail(track: Ref<HTMLElement | undefined>) {
  const canPrev = ref(false)
  const canNext = ref(false)

  function update() {
    const el = track.value
    if (!el) return
    canPrev.value = el.scrollLeft > 1
    canNext.value = el.scrollLeft + el.clientWidth < el.scrollWidth - 1
  }

  function scroll(direction: number) {
    const el = track.value
    el?.scrollBy({ left: direction * el.clientWidth * 0.8, behavior: 'smooth' })
  }

  useEventListener(track, 'scroll', update, { passive: true })
  useResizeObserver(track, update)
  onMounted(() => nextTick(update))

  // roda vertical → horizontal (só quando há para onde rolar, senão a página rola normalmente)
  useEventListener(track, 'wheel', (e: WheelEvent) => {
    const el = track.value
    if (!el || Math.abs(e.deltaX) > Math.abs(e.deltaY)) return
    const atStart = el.scrollLeft <= 0 && e.deltaY < 0
    const atEnd = el.scrollLeft + el.clientWidth >= el.scrollWidth - 1 && e.deltaY > 0
    if (el.scrollWidth <= el.clientWidth || atStart || atEnd) return
    e.preventDefault()
    el.scrollLeft += e.deltaY
  }, { passive: false })

  // arrastar com o mouse
  let startX = 0
  let startScroll = 0
  let dragging = false
  let moved = false
  useEventListener(track, 'pointerdown', (e: PointerEvent) => {
    if (e.pointerType !== 'mouse' || e.button !== 0 || !track.value) return
    dragging = true
    moved = false
    startX = e.clientX
    startScroll = track.value.scrollLeft
  })
  useEventListener(window, 'pointermove', (e: PointerEvent) => {
    if (!dragging || !track.value) return
    const dx = e.clientX - startX
    if (Math.abs(dx) > 4) moved = true
    if (moved) track.value.scrollLeft = startScroll - dx
  })
  useEventListener(window, 'pointerup', () => { dragging = false })
  // depois de arrastar, o clique que vem ao soltar não pode alternar o chip
  useEventListener(track, 'click', (e: MouseEvent) => {
    if (moved) { e.stopPropagation(); e.preventDefault(); moved = false }
  }, { capture: true })

  return { canPrev, canNext, scroll }
}
