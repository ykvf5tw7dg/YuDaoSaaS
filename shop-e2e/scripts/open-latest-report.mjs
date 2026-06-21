import { execFileSync } from 'node:child_process'
import fs from 'node:fs'
import path from 'node:path'
import { fileURLToPath } from 'node:url'

const scriptDir = path.dirname(fileURLToPath(import.meta.url))
const e2eRoot = path.resolve(scriptDir, '..')
const reportRoots = [path.join(e2eRoot, 'reports'), path.join(e2eRoot, 'report')]

const addReportCandidate = (candidates, indexPath) => {
  if (!fs.existsSync(indexPath)) {
    return
  }
  candidates.push({
    path: indexPath,
    mtimeMs: fs.statSync(indexPath).mtimeMs
  })
}

const findLatestReport = () => {
  const candidates = []
  for (const reportRoot of reportRoots) {
    if (!fs.existsSync(reportRoot)) {
      continue
    }
    for (const firstLevelDir of fs.readdirSync(reportRoot, { withFileTypes: true })) {
      if (!firstLevelDir.isDirectory()) {
        continue
      }
      const firstLevelPath = path.join(reportRoot, firstLevelDir.name)
      addReportCandidate(candidates, path.join(firstLevelPath, 'index.html'))

      for (const runDir of fs.readdirSync(firstLevelPath, { withFileTypes: true })) {
        if (!runDir.isDirectory()) {
          continue
        }
        addReportCandidate(candidates, path.join(firstLevelPath, runDir.name, 'index.html'))
      }
    }
  }

  candidates.sort((a, b) => b.mtimeMs - a.mtimeMs)
  return candidates[0]?.path || null
}

const latestReport = findLatestReport()
if (!latestReport) {
  console.error('还没有找到 E2E 中文报告，请先执行 run-shop-e2e.ps1 或 run-shop-e2e.cmd。')
  process.exit(1)
}

console.log(`打开最新报告：${latestReport}`)
if (process.platform === 'win32') {
  execFileSync('cmd', ['/c', 'start', '', latestReport])
} else if (process.platform === 'darwin') {
  execFileSync('open', [latestReport])
} else {
  execFileSync('xdg-open', [latestReport])
}
