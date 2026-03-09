export function normalizeMojibakeText(value) {
  if (!value || typeof value !== 'string') {
    return value
  }

  try {
    const decoded = decodeURIComponent(escape(value))
    if (/[\u4e00-\u9fa5]/.test(decoded)) {
      return decoded
    }
    return value
  } catch {
    return value
  }
}
