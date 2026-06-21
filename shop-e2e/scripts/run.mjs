import { spawnSync } from 'node:child_process'
import fs from 'node:fs'
import path from 'node:path'
import readline from 'node:readline/promises'
import { stdin as input, stdout as output } from 'node:process'
import { fileURLToPath } from 'node:url'
import { loadCases } from '../lib/cases.mjs'
import { generateReport } from '../lib/report.mjs'

const scriptDir = path.dirname(fileURLToPath(import.meta.url))
const e2eRoot = path.resolve(scriptDir, '..')
const backendRoot = path.resolve(e2eRoot, '..')
const workspaceRoot = path.resolve(backendRoot, '..')
const frontendDir = process.env.E2E_FRONTEND_DIR || path.join(workspaceRoot, 'yudao-ui-admin-vue3')
const configPath = path.join(e2eRoot, 'playwright.config.cjs')
const cases = loadCases(e2eRoot)

const pad = (value) => String(value).padStart(2, '0')
const now = new Date()
const runId = `${now.getFullYear()}${pad(now.getMonth() + 1)}${pad(now.getDate())}-${pad(now.getHours())}${pad(
  now.getMinutes()
)}${pad(now.getSeconds())}`

const moduleMap = new Map()
for (const item of cases) {
  if (!moduleMap.has(item.module)) {
    moduleMap.set(item.module, item.moduleName)
  }
}
const moduleChoices = [
  ['all', '全部模块'],
  ...[...moduleMap.entries()]
]

const parseArgs = () => {
  const result = {
    passthrough: []
  }
  const moduleKeys = new Set(['all', ...moduleMap.keys()])
  const args = process.argv.slice(2)
  for (let index = 0; index < args.length; index += 1) {
    const arg = args[index]
    if (arg === '--module') {
      result.module = args[++index]
    } else if (arg.startsWith('--module=')) {
      result.module = arg.slice('--module='.length)
    } else if (arg === '--base-url') {
      result.baseUrl = args[++index]
    } else if (arg.startsWith('--base-url=')) {
      result.baseUrl = arg.slice('--base-url='.length)
    } else if (arg === '--api-base-url') {
      result.apiBaseUrl = args[++index]
    } else if (arg.startsWith('--api-base-url=')) {
      result.apiBaseUrl = arg.slice('--api-base-url='.length)
    } else if (arg === '--username') {
      result.username = args[++index]
    } else if (arg.startsWith('--username=')) {
      result.username = arg.slice('--username='.length)
    } else if (arg === '--password') {
      result.password = args[++index]
    } else if (arg.startsWith('--password=')) {
      result.password = arg.slice('--password='.length)
    } else if (arg === '--sensitive-password') {
      result.sensitivePassword = args[++index]
    } else if (arg.startsWith('--sensitive-password=')) {
      result.sensitivePassword = arg.slice('--sensitive-password='.length)
    } else if (arg === '--backup-password') {
      result.backupPassword = args[++index]
    } else if (arg.startsWith('--backup-password=')) {
      result.backupPassword = arg.slice('--backup-password='.length)
    } else if (arg === '--headed') {
      result.passthrough.push('--headed')
    } else if (arg.startsWith('--') && moduleKeys.has(arg.slice(2))) {
      result.module = arg.slice(2)
    } else {
      result.passthrough.push(arg)
    }
  }
  return result
}

const askIfNeeded = async (options) => {
  const interactive = process.stdin.isTTY && process.stdout.isTTY
  if (options.module && options.sensitivePassword) return options
  if (!interactive) {
    return {
      ...options,
      module: options.module || 'all',
      sensitivePassword: options.sensitivePassword || process.env.E2E_SHOP_SENSITIVE_PASSWORD || '2026'
    }
  }

  const rl = readline.createInterface({ input, output })
  try {
    if (!options.module) {
      console.log('\n请选择要执行的 Shop E2E 模块：')
      moduleChoices.forEach(([key, label], index) => {
        console.log(`${index + 1}. ${label} (${key})`)
      })
      const answer = (await rl.question('输入序号或模块 key，直接回车默认全部：')).trim()
      const number = Number(answer)
      if (!answer) {
        options.module = 'all'
      } else if (Number.isInteger(number) && number >= 1 && number <= moduleChoices.length) {
        options.module = moduleChoices[number - 1][0]
      } else {
        options.module = answer
      }
    }

    if (!options.sensitivePassword) {
      const answer = await rl.question('请输入进货/供应商访问密码，直接回车默认 2026：')
      options.sensitivePassword = answer || process.env.E2E_SHOP_SENSITIVE_PASSWORD || '2026'
    }
  } finally {
    rl.close()
  }
  return options
}

const main = async () => {
  const options = await askIfNeeded(parseArgs())
  const moduleKey = options.module || 'all'
  if (moduleKey !== 'all' && !moduleMap.has(moduleKey)) {
    throw new Error(`未知模块：${moduleKey}。可选模块：all, ${[...moduleMap.keys()].join(', ')}`)
  }

  const reportDir = path.join(e2eRoot, 'reports', runId)
  fs.mkdirSync(reportDir, { recursive: true })

  const env = {
    ...process.env,
    E2E_BASE_URL: options.baseUrl || process.env.E2E_BASE_URL || 'http://localhost:3002',
    E2E_API_BASE_URL: options.apiBaseUrl || process.env.E2E_API_BASE_URL || 'http://127.0.0.1:48080/admin-api',
    E2E_USERNAME: options.username || process.env.E2E_USERNAME || 'admin',
    E2E_PASSWORD: options.password || process.env.E2E_PASSWORD || 'admin123',
    E2E_SHOP_SENSITIVE_PASSWORD: options.sensitivePassword,
    E2E_SHOP_BACKUP_PASSWORD: options.backupPassword || process.env.E2E_SHOP_BACKUP_PASSWORD || '',
    SHOP_E2E_REPORT_DIR: reportDir
  }

  const playwrightArgs = ['exec', 'playwright', 'test', '--config', configPath, ...options.passthrough]
  if (moduleKey !== 'all') {
    playwrightArgs.push('--grep', `@module:${moduleKey}`)
  }

  console.log(`\n开始执行 Shop E2E：${moduleMap.get(moduleKey) || '全部模块'}`)
  console.log(`前端地址：${env.E2E_BASE_URL}`)
  console.log(`接口地址：${env.E2E_API_BASE_URL}`)
  console.log(`报告目录：${reportDir}\n`)

  const startedAt = new Date().toLocaleString('zh-CN', { hour12: false })
  const result = spawnSync('pnpm', playwrightArgs, {
    cwd: frontendDir,
    env,
    shell: process.platform === 'win32',
    stdio: 'inherit'
  })
  const finishedAt = new Date().toLocaleString('zh-CN', { hour12: false })
  const exitCode = result.status ?? 1

  const rawPath = path.join(reportDir, 'playwright-results.json')
  if (fs.existsSync(rawPath)) {
    generateReport({
      reportDir,
      moduleKey,
      moduleLabel: moduleMap.get(moduleKey) || '全部模块',
      startedAt,
      finishedAt,
      exitCode
    })
    console.log(`\n中文报告：${path.join(reportDir, 'index.html')}`)
  } else {
    console.log('\n未生成 Playwright 原始结果，无法生成中文报告。')
  }

  process.exit(exitCode)
}

main().catch((error) => {
  console.error(error.message || error)
  process.exit(1)
})
