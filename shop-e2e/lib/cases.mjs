import fs from 'node:fs'
import path from 'node:path'

export const loadCases = (e2eRoot) => {
  const caseDir = path.join(e2eRoot, 'tests', 'cases')
  const files = fs
    .readdirSync(caseDir)
    .filter((fileName) => fileName.endsWith('.json'))
    .sort((a, b) => a.localeCompare(b))

  return files.flatMap((fileName) => {
    const fullPath = path.join(caseDir, fileName)
    const content = JSON.parse(fs.readFileSync(fullPath, 'utf8'))
    if (!Array.isArray(content)) {
      throw new Error(`用例文件必须是数组：${fullPath}`)
    }
    return content
  })
}
