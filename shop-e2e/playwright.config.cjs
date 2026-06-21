const path = require('node:path')

const reportDir = process.env.SHOP_E2E_REPORT_DIR || path.resolve(__dirname, 'report', 'manual')
const edgePath =
  process.env.E2E_BROWSER_PATH || 'C:\\Program Files (x86)\\Microsoft\\Edge\\Application\\msedge.exe'

module.exports = {
  testDir: path.join(__dirname, 'tests', 'specs'),
  timeout: 45_000,
  expect: {
    timeout: 10_000
  },
  fullyParallel: false,
  retries: 0,
  workers: 1,
  outputDir: path.join(reportDir, 'artifacts'),
  reporter: [
    [path.join(__dirname, 'lib', 'progress-reporter.cjs')],
    ['json', { outputFile: path.join(reportDir, 'playwright-results.json') }]
  ],
  use: {
    baseURL: process.env.E2E_BASE_URL || 'http://localhost:3002',
    trace: 'retain-on-failure',
    screenshot: 'only-on-failure',
    launchOptions: {
      executablePath: edgePath
    }
  },
  projects: [
    {
      name: 'desktop-edge',
      use: {
        viewport: { width: 1366, height: 768 }
      }
    }
  ]
}
