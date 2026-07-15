import { onMounted, onUnmounted } from 'vue'
import { ElMessage } from 'element-plus'
import { copyToClipboard } from '../utils/clipboard'

export function useCodeCopy() {
  let observer: MutationObserver | null = null

  onMounted(() => {
    function addCopyButtons(root: HTMLElement) {
      root.querySelectorAll('.code-block:not([data-copy-ready])').forEach((el) => {
        el.setAttribute('data-copy-ready', 'true')

        const isTutorial = !!root.querySelector('.tutorial-page')
        if (isTutorial || root.querySelector('.tutorial-page')) el.classList.add('terminal')
        else if (el.closest('.tutorial-page')) el.classList.add('terminal')

        const wrap = el.closest('.code-copy-wrap') || el.parentElement
        if (!wrap) return

        const btn = document.createElement('button')
        btn.className = 'code-copy-btn'
        btn.title = '复制代码'
        btn.innerHTML = '<svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><rect x="9" y="9" width="13" height="13" rx="2" ry="2"/><path d="M5 15H4a2 2 0 0 1-2-2V4a2 2 0 0 1 2-2h9a2 2 0 0 1 2 2v1"/></svg>'

        if (!wrap.classList.contains('code-copy-wrap')) {
          wrap.classList.add('code-copy-wrap')
          ;(wrap as HTMLElement).style.position = 'relative'
        }
        wrap.appendChild(btn)

        btn.addEventListener('click', async () => {
          const codeEl = el.querySelector('code')
          const text = codeEl?.innerText || codeEl?.textContent || ''
          if (!text) { ElMessage.warning('无可复制内容'); return }
          if (await copyToClipboard(text)) ElMessage.success('代码已复制')
          else ElMessage.error('复制失败，请手动选中复制')
        })
      })
    }

    addCopyButtons(document.body)

    observer = new MutationObserver(() => addCopyButtons(document.body))
    observer.observe(document.body, { childList: true, subtree: true })
  })

  onUnmounted(() => {
    observer?.disconnect()
  })
}
