// 通用复制：优先用 navigator.clipboard（HTTPS/localhost 才可用），
// 在 http:// 生产环境下自动降级到 document.execCommand('copy')。
// 返回是否复制成功。
export async function copyToClipboard(text: string): Promise<boolean> {
  if (!text) return false

  // 现代 API：仅在安全上下文（HTTPS / localhost）下可用
  if (navigator.clipboard && window.isSecureContext) {
    try {
      await navigator.clipboard.writeText(text)
      return true
    } catch {
      // 落到下面的降级方案
    }
  }

  // 降级：临时 textarea + execCommand，http 下也能用
  try {
    const ta = document.createElement('textarea')
    ta.value = text
    // 移出视口，避免页面跳动/闪烁
    ta.style.position = 'fixed'
    ta.style.top = '-9999px'
    ta.style.left = '-9999px'
    ta.setAttribute('readonly', '')
    document.body.appendChild(ta)
    ta.select()
    ta.setSelectionRange(0, ta.value.length)
    const ok = document.execCommand('copy')
    document.body.removeChild(ta)
    return ok
  } catch {
    return false
  }
}
