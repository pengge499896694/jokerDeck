import { onMounted, onUnmounted } from 'vue'

export function useScrollReveal(selector = '.section-card, .module-card, .lesson-block, .model-card, .scenario-card, .section-card-body > *') {
  let observer: IntersectionObserver | null = null

  onMounted(() => {
    const els = document.querySelectorAll(selector)
    els.forEach((el, i) => {
      const htmlEl = el as HTMLElement
      htmlEl.style.opacity = '0'
      htmlEl.style.transform = 'translateY(20px)'
      htmlEl.style.transition = `opacity 0.5s ease ${i * 0.05}s, transform 0.5s ease ${i * 0.05}s`
    })

    observer = new IntersectionObserver((entries) => {
      for (const entry of entries) {
        if (entry.isIntersecting) {
          const el = entry.target as HTMLElement
          el.style.opacity = '1'
          el.style.transform = 'translateY(0)'
          observer?.unobserve(el)
        }
      }
    }, { threshold: 0.08, rootMargin: '0px 0px -40px 0px' })

    els.forEach(el => observer?.observe(el))
  })

  onUnmounted(() => {
    observer?.disconnect()
  })
}
